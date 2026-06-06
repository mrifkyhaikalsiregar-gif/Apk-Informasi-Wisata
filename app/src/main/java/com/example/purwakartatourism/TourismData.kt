package com.example.purwakartatourism

object TourismData {
    val listData: ArrayList<Tourism>
        get() {
            val list = arrayListOf<Tourism>()

            list.add(Tourism(
                "Taman Air Mancur Sri Baduga",
                "Air mancur terbesar di Asia Tenggara dengan pertunjukan cahaya warna-warni yang menari mengikuti irama musik di Situ Buleud.",
                R.drawable.sri_baduga,
                "Jl. Siliwangi No.73, Nagri Kidul, Purwakarta",
                "https://maps.app.goo.gl/3Q3lGLMPaS4RjniJpI4UH84"
            ))

            list.add(Tourism(
                "Waduk Jatiluhur",
                "Bendungan terbesar di Indonesia yang menawarkan wisata perahu, memancing, dan kuliner ikan bakar di pinggir danau.",
                R.drawable.jatiluhur,
                "Kecamatan Jatiluhur, Kabupaten Purwakarta",
                "https://maps.app.goo.gl/04P7OikGaS4RThj5m23fr70"
            ))

            list.add(Tourism(
                "Gunung Parang (Via Ferrata)",
                "Tebing andesit tertinggi di Indonesia yang menawarkan sensasi memanjat tangga besi di ketinggian hingga 900 mdpl.",
                R.drawable.gunung_parang,
                "Desa Sukamulya, Kecamatan Tegalwaru",
                "https://maps.app.goo.gl/l____4-naS4RWbals9Sbg-I"
            ))

            list.add(Tourism(
                "Hidden Valley Hills",
                "Resort di atas bukit dengan arsitektur pilar ala Eropa dan pemandangan pegunungan serta matahari terbenam yang indah.",
                R.drawable.hidden_valley,
                "Desa Ciwareng, Kecamatan Babakancikao",
                "https://maps.app.goo.gl/j9H6XoV6p3zP6"
            ))

            list.add(Tourism(
                "Giri Tirta Kahuripan",
                "Resort di ketinggian 500 mdpl yang terkenal dengan 'Sky Pool' atau kolam renang tak bertepi yang menghadap ke lembah.",
                R.drawable.giri_tirta,
                "Desa Wanayasa, Kecamatan Wanayasa",
                "https://maps.app.goo.gl/m7XoV6p3zP7"
            ))

            list.add(Tourism(
                "Waduk Cirata",
                "Bendungan yang juga berfungsi sebagai PLTA, populer sebagai tempat menikmati kuliner nasi liwet di atas rakit (floating resto).",
                R.drawable.cirata,
                "Kecamatan Maniis, Purwakarta",
                "https://maps.app.goo.gl/n7XoV6p3zP8"
            ))

            list.add(Tourism(
                "Hutan Pinus Panyawangan",
                "Hutan pinus yang asri di lereng gunung, cocok untuk camping, hiking, dan berfoto di atas jembatan gantung.",
                R.drawable.pinus_panyawangan,
                "Desa Pasirwangi, Kecamatan Ujungjaya",
                "https://maps.app.goo.gl/o7XoV6p3zP9"
            ))

            list.add(Tourism(
                "Batu Apung Alam Hijau",
                "Kolam renang air mata air alami dengan pemandangan lembah hijau yang asri dan sejuk di kawasan Wanayasa.",
                R.drawable.batu_apung,
                "Desa Wanasari, Kecamatan Wanayasa",
                "https://maps.app.goo.gl/ChIJd8-prZIbaS4RxSDgf85haXg"
            ))

            list.add(Tourism(
                "Sentra Keramik Plered",
                "Pusat kerajinan tanah liat legendaris yang mendunia, menawarkan wisata edukasi pembuatan gerabah dan guci.",
                R.drawable.keramik_plered,
                "Desa Anjun, Kecamatan Plered",
                "https://maps.app.goo.gl/V6TzN8UFaS4R1z5oi4DOkgg"
            ))

            list.add(Tourism(
                "Cikao Park",
                "Taman rekreasi keluarga lengkap dengan waterpark, kebun binatang mini, taman burung, dan rumah lampion.",
                R.drawable.cikao_park,
                "Jl. Raya Sukatani, Desa Cisalada",
                "https://maps.app.goo.gl/q7XoV6p3zP11"
            ))

            return list
        }
}