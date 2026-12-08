package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.buatDatabase
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.Pengaturan
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// Objek yang dibuat dari luar shared: database, notifikasi, dan kunci Gemini
fun modulPlatform(
    driverFactory: DriverFactory,
    pemberitahu: Pemberitahu,
    kunciGemini: String
) = module {
    single { buatDatabase(driverFactory) }
    single { get<LaporKampusDb>().drafQueries }
    single<Pemberitahu> { pemberitahu }
    // tanpa kunci, layar Asisten tetap jalan dengan versi palsu
    single<AsistenLaporan> {
        if (kunciGemini.isBlank()) AsistenPalsu()
        else AsistenGemini(get(), kunciGemini)
    }
}

val dataModule = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan(get()) }
    single { SumberLaporanOffline(get(), get()) }
    single { Pengaturan(get()) }
}

val uiModule = module {
    // getOrNull: saat test, draf (database) boleh tidak ada
    viewModel { FormLaporanViewModel(get(), getOrNull()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { DaftarViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get(), get()) }
}