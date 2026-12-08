package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.Pengaturan
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.ui.DaftarScreen
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarAsisten
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ui.LayarProfil
import id.ac.itera.laporkampus.platform.Pemberitahu
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.ai.SaranLaporan
import id.ac.itera.laporkampus.ui.AsistenViewModel

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null,
        StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null,
        StatusLaporan.Selesai("Keran diganti"))
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

val api = LaporanApi(buatClient())
val sumber = SumberLaporanJaringan(api)

@Composable
fun App(
    driverFactory: DriverFactory,
    pemberitahu: Pemberitahu,
    kunciGemini: String = ""
) {
    val db = remember { buatDatabase(driverFactory) }
    val asisten: AsistenLaporan = remember {
        if (kunciGemini.isBlank()) AsistenPalsu()
        else AsistenGemini(buatClient(), kunciGemini)
    }
    val pengaturan = remember { Pengaturan(db) }
    val gelap by pengaturan.temaGelap.collectAsState(false)
    MaterialTheme(
        colorScheme = if (gelap) darkColorScheme() else lightColorScheme()
    ) {
        LaporKampusApp(db, pengaturan, pemberitahu, asisten)
    }
}

fun buatDatabase(driverFactory: DriverFactory): LaporKampusDb {
    val db = LaporKampusDb(driverFactory.createDriver())
    val q = db.laporanQueries

    q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
    q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

    return db
}

@Composable
fun LaporKampusApp(
    db: LaporKampusDb,
    pengaturan: Pengaturan,
    pemberitahu: Pemberitahu,
    asisten: AsistenLaporan
) {
    val nav = rememberNavController()
    var saranDipakai by remember { mutableStateOf<Pair<String, SaranLaporan>?>(null) }
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination
                        ?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, RuteBeranda, Modifier.padding(padding)) {
            composable<RuteBeranda> {
                DaftarScreen(
                    vm = viewModel {
                        DaftarViewModel(SumberLaporanOffline(db, api))
                    },
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel {
                    DetailViewModel(id, SumberLaporanOffline(db, api), pemberitahu)
                }
                val laporan by vm.laporan.collectAsState()
                LayarDetail(laporan, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                val vm = viewModel {
                    FormLaporanViewModel(sumber, db.drafQueries)
                }
                LaunchedEffect(saranDipakai) {
                    saranDipakai?.let { (deskripsi, saran) ->
                        vm.pakaiSaran(deskripsi, saran)
                        saranDipakai = null
                    }
                }
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = vm
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    vm = viewModel { AsistenViewModel(asisten) },
                    pakai = { deskripsi, saran ->
                        saranDipakai = deskripsi to saran
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> { LayarProfil(pengaturan) }
        }
    }
}