package com.quranapp.android.dailyverse

data class DailyVerseItem(
    val surahNama: String,
    val surahNomor: Int,
    val ayatNomor: Int,
    val teksArab: String,
    val teksLatin: String,
    val terjemahan: String,
    val tema: String
) {
    val reference: String get() = "QS. $surahNama: $ayatNomor"
}

object DailyVerseData {
    val listVerses = listOf(
        DailyVerseItem(
            surahNama = "Al-Fatihah",
            surahNomor = 1,
            ayatNomor = 5,
            teksArab = "اِيَّاكَ نَعْبُدُ وَاِيَّاكَ نَسْتَعِيْنُ",
            teksLatin = "Iyyâka na'budu wa iyyâka nasta'în",
            terjemahan = "Hanya kepada Engkaulah kami menyembah dan hanya kepada Engkaulah kami memohon pertolongan.",
            tema = "Tauhid & Doa"
        ),
        DailyVerseItem(
            surahNama = "Al-Baqarah",
            surahNomor = 2,
            ayatNomor = 152,
            teksArab = "فَاذْكُرُوْنِيْٓ اَذْكُرْكُمْ وَاشْكُرُوْا لِيْ وَلَا تَكْفُرُوْنِ",
            teksLatin = "Fadzkurûnî adzkurkum wasykurû lî wa lâ takfurûn",
            terjemahan = "Maka ingatlah kepada-Ku, niscaya Aku ingat kepadamu. Bersyukurlah kepada-Ku, dan janganlah kamu ingkar kepada-Ku.",
            tema = "Dzikir & Syukur"
        ),
        DailyVerseItem(
            surahNama = "Al-Baqarah",
            surahNomor = 2,
            ayatNomor = 186,
            teksArab = "وَاِذَا سَاَلَكَ عِبَادِيْ عَنِّيْ فَاِنِّيْ قَرِيْبٌ",
            teksLatin = "Wa idzâ sa'alaka 'ibâdî 'annî fa'innî qarîb",
            terjemahan = "Dan apabila hamba-hamba-Ku bertanya kepadamu tentang Aku, maka sesungguhnya Aku dekat.",
            tema = "Kedekatan Allah"
        ),
        DailyVerseItem(
            surahNama = "Al-Baqarah",
            surahNomor = 2,
            ayatNomor = 45,
            teksArab = "وَاسْتَعِيْنُوْا بِالصَّبْرِ وَالصَّلٰوةِ",
            teksLatin = "Wasta'înû bish-shabri wash-shalâh",
            terjemahan = "Dan mohonlah pertolongan (kepada Allah) dengan sabar dan sholat.",
            tema = "Sabar & Sholat"
        ),
        DailyVerseItem(
            surahNama = "Al-Baqarah",
            surahNomor = 2,
            ayatNomor = 286,
            teksArab = "لَا يُكَلِّفُ اللّٰهُ نَفْسًا اِلَّا وُسْعَهَا",
            teksLatin = "Lâ yukallifullâhu nafsan illâ wus'ahâ",
            terjemahan = "Allah tidak membebani seseorang melainkan sesuai dengan kesanggupannya.",
            tema = "Ketetapan & Ketenangan"
        ),
        DailyVerseItem(
            surahNama = "Ali 'Imran",
            surahNomor = 3,
            ayatNomor = 139,
            teksArab = "وَلَا تَهِنُوْا وَلَا تَحْزَنُوْا وَاَنْتُمُ الْاَعْلَوْنَ اِنْ كُنْتُمْ مُّؤْمِنِيْنَ",
            teksLatin = "Wa lâ tahinû wa lâ tahzanû wa antumul-a'lawna in kuntum mu'minîn",
            terjemahan = "Dan janganlah kamu (merasa) lemah, dan jangan (pula) bersedih hati, sebab kamu paling tinggi (derajatnya), jika kamu orang beriman.",
            tema = "Optimisme & Iman"
        ),
        DailyVerseItem(
            surahNama = "Ali 'Imran",
            surahNomor = 3,
            ayatNomor = 173,
            teksArab = "حَسْبُنَا اللّٰهُ وَنِعْمَ الْوَكِيْلُ",
            teksLatin = "Hasbunallâhu wa ni'mal-wakîl",
            terjemahan = "Cukuplah Allah menjadi Penolong kami dan Allah adalah sebaik-baik Pelindung.",
            tema = "Tawakkal Mutlak"
        ),
        DailyVerseItem(
            surahNama = "An-Nisa'",
            surahNomor = 4,
            ayatNomor = 86,
            teksArab = "وَاِذَا حُيِّيْتُمْ بِتَحِيَّةٍ فَحَيُّوْا بِاَحْسَنَ مِنْهَآ اَوْ رُدُّوْهَا",
            teksLatin = "Wa idzâ huyyîtum bitahiyyatin fahayyû bi'ahsana minhâ aw ruddûhâ",
            terjemahan = "Dan apabila kamu dihormati dengan suatu penghormatan, balaslah dengan yang lebih baik atau balaslah dengan yang sepadan.",
            tema = "Adab & Kasih Sayang"
        ),
        DailyVerseItem(
            surahNama = "Al-Ma'idah",
            surahNomor = 5,
            ayatNomor = 2,
            teksArab = "وَتَعَاوَنُوْا عَلَى الْبِرِّ وَالتَّقْوٰى وَلَا تَعَاوَنُوْا عَلَى الْاِثْمِ وَالْعُدْوَانِ",
            teksLatin = "Wa ta'âwanû 'alal-birri wat-taqwâ wa lâ ta'âwanû 'alal-itsmi wal-'udwân",
            terjemahan = "Dan tolong-menolonglah kamu dalam (mengerjakan) kebajikan dan takwa, dan jangan tolong-menolong dalam berbuat dosa dan permusuhan.",
            tema = "Kebaikan Bersama"
        ),
        DailyVerseItem(
            surahNama = "Al-An'am",
            surahNomor = 6,
            ayatNomor = 162,
            teksArab = "قُلْ اِنَّ صَلَاتِيْ وَنُسُكِيْ وَمَحْيَايَ وَمَمَاتِيْ لِلّٰهِ رَبِّ الْعٰلَمِيْنَ",
            teksLatin = "Qul inna shalâtî wa nusukî wa mahyâya wa mamâtî lillâhi rabbil-'âlamîn",
            terjemahan = "Katakanlah: Sesungguhnya sholatku, ibadahku, hidupku dan matiku hanyalah untuk Allah, Tuhan seluruh alam.",
            tema = "Keikhlasan Hidup"
        ),
        DailyVerseItem(
            surahNama = "Al-A'raf",
            surahNomor = 7,
            ayatNomor = 199,
            teksArab = "خُذِ الْعَفْوَ وَأْمُرْ بِالْعُرْفِ وَاَعْرِضْ عَنِ الْجٰهِلِيْنَ",
            teksLatin = "Khudzil-'afwa wa'mur bil-'urfi wa a'ridh 'anil-jâhilîn",
            terjemahan = "Jadilah pemaaf dan suruhlah orang mengerjakan yang ma'ruf, serta jangan pedulikan orang-orang yang bodoh.",
            tema = "Pemaaf & Kebijaksanaan"
        ),
        DailyVerseItem(
            surahNama = "Yunus",
            surahNomor = 10,
            ayatNomor = 57,
            teksArab = "يٰٓاَيُّهَا النَّاسُ قَدْ جَاۤءَتْكُمْ مَّوْعِظَةٌ مِّنْ رَّبِّكُمْ وَشِفَاۤءٌ لِّمَا فِى الصُّدُوْرِ",
            teksLatin = "Yâ ayyuhan-nâsu qad jâ'atkum maw'izhatum mir rabbikum wa syifâ'ul limâ fish-shudûr",
            terjemahan = "Wahai manusia! Sungguh, telah datang kepadamu pelajaran (Al-Qur'an) dari Tuhanmu, penyembuh bagi penyakit yang ada dalam dada.",
            tema = "Al-Qur'an Penawar"
        ),
        DailyVerseItem(
            surahNama = "Yusuf",
            surahNomor = 12,
            ayatNomor = 87,
            teksArab = "وَلَا تَا۟يْـَٔسُوْا مِنْ رَّوْحِ اللّٰهِ",
            teksLatin = "Wa lâ tai'asû mir rawhillâh",
            terjemahan = "Dan jangan kamu berputus asa dari rahmat Allah.",
            tema = "Harapan Rahmat"
        ),
        DailyVerseItem(
            surahNama = "Ar-Ra'd",
            surahNomor = 13,
            ayatNomor = 28,
            teksArab = "اَلَا بِذِكْرِ اللّٰهِ تَطْمَىِٕنُّ الْقُلُوْبُ",
            teksLatin = "Alâ bidzikrillâhi tathma'innul-qulûb",
            terjemahan = "Ingatlah, hanya dengan mengingat Allah hati menjadi tenteram.",
            tema = "Ketenangan Hati"
        ),
        DailyVerseItem(
            surahNama = "Ibrahim",
            surahNomor = 14,
            ayatNomor = 7,
            teksArab = "لَىِٕنْ شَكَرْتُمْ لَاَزِيْدَنَّكُمْ",
            teksLatin = "La'in syakartum la'azîdannakum",
            terjemahan = "Sesungguhnya jika kamu bersyukur, niscaya Aku akan menambah (nikmat) kepadamu.",
            tema = "Keluasan Syukur"
        ),
        DailyVerseItem(
            surahNama = "An-Nahl",
            surahNomor = 16,
            ayatNomor = 125,
            teksArab = "اُدْعُ اِلٰى سَبِيْلِ رَبِّكَ بِالْحِكْمَةِ وَالْمَوْعِظَةِ الْحَسَنَةِ",
            teksLatin = "Ud'u ilâ sabîli rabbika bil-hikmati wal-maw'izhatil-hasanah",
            terjemahan = "Serulah (manusia) kepada jalan Tuhanmu dengan hikmah dan pengajaran yang baik.",
            tema = "Hikmah & Kebaikan"
        ),
        DailyVerseItem(
            surahNama = "Al-Isra'",
            surahNomor = 17,
            ayatNomor = 23,
            teksArab = "وَبِالْوَالِدَيْنِ اِحْسَانًا",
            teksLatin = "Wa bil-wâlidayni ihsânâ",
            terjemahan = "Dan hendaklah berbuat baik kepada ibu bapak.",
            tema = "Bakti Orang Tua"
        ),
        DailyVerseItem(
            surahNama = "Al-Kahf",
            surahNomor = 18,
            ayatNomor = 10,
            teksArab = "رَبَّنَآ اٰتِنَا مِنْ لَّدُنْكَ رَحْمَةً وَّهَيِّئْ لَنَا مِنْ اَمْرِنَا رَشَدًا",
            teksLatin = "Rabbanâ âtinâ mil ladunka rahmatan wa hayyi' lanâ min amrinâ rasyadâ",
            terjemahan = "Ya Tuhan kami, berikanlah rahmat kepada kami dari sisi-Mu dan sempurnakanlah petunjuk yang lurus bagi kami dalam urusan kami.",
            tema = "Petunjuk Hidup"
        ),
        DailyVerseItem(
            surahNama = "Maryam",
            surahNomor = 19,
            ayatNomor = 96,
            teksArab = "اِنَّ الَّذِيْنَ اٰمَنُوْا وَعَمِلُوا الصّٰلِحٰتِ سَيَجْعَلُ لَهُمُ الرَّحْمٰنُ وُدًّا",
            teksLatin = "Innalladzîna âmanû wa 'amilush-shâlihâti sayaj'alu lahumur-rahmânu wuddâ",
            terjemahan = "Sungguh, orang-orang yang beriman dan beramal saleh, kelak Allah Yang Maha Pengasih akan menanamkan rasa kasih sayang (dalam hati mereka).",
            tema = "Kasih Sayang Ilahi"
        ),
        DailyVerseItem(
            surahNama = "Thaha",
            surahNomor = 20,
            ayatNomor = 114,
            teksArab = "وَقُلْ رَّبِّ زِدْنِيْ عِلْمًا",
            teksLatin = "Wa qur rabbi zidnî 'ilmâ",
            terjemahan = "Dan katakanlah, 'Ya Tuhanku, tambahkanlah ilmu kepadaku.'",
            tema = "Menuntut Ilmu"
        ),
        DailyVerseItem(
            surahNama = "Al-Anbiya'",
            surahNomor = 21,
            ayatNomor = 87,
            teksArab = "لَّآ اِلٰهَ اِلَّآ اَنْتَ سُبْحٰنَكَ اِنِّيْ كُنْتُ مِنَ الظّٰلِمِيْنَ",
            teksLatin = "Lâ ilâha illâ anta sub-hânaka innî kuntu minazh-zhâlimîn",
            terjemahan = "Tidak ada Tuhan selain Engkau, Mahasuci Engkau, sungguh aku termasuk orang-orang yang zalim.",
            tema = "Doa Yunus / Keselamatan"
        ),
        DailyVerseItem(
            surahNama = "Al-Hajj",
            surahNomor = 22,
            ayatNomor = 77,
            teksArab = "وَافْعَلُوا الْخَيْرَ لَعَلَّكُمْ تُفْلِحُوْنَ",
            teksLatin = "Waf'alul-khayra la'allakum tuflihûn",
            terjemahan = "Dan berbuatlah kebajikan, agar kamu memperoleh kemenangan.",
            tema = "Berbuat Kebajikan"
        ),
        DailyVerseItem(
            surahNama = "Al-Mu'minun",
            surahNomor = 23,
            ayatNomor = 118,
            teksArab = "وَقُلْ رَّبِّ اغْفِرْ وَارْحَمْ وَاَنْتَ خَيْرُ الرَّاحِمِيْنَ",
            teksLatin = "Wa qur rabbighfir warham wa anta khairur-râhimîn",
            terjemahan = "Dan katakanlah, 'Ya Tuhanku, berilah ampunan dan berilah rahmat, Engkaulah sebaik-baik pemberi rahmat.'",
            tema = "Doa Ampunan"
        ),
        DailyVerseItem(
            surahNama = "An-Nur",
            surahNomor = 24,
            ayatNomor = 35,
            teksArab = "اَللّٰهُ نُوْرُ السَّمٰوٰتِ وَالْاَرْضِ",
            teksLatin = "Allâhu nûrus-samâwâti wal-ardh",
            terjemahan = "Allah (pemberi) cahaya (kepada) langit dan bumi.",
            tema = "Cahaya Ilahi"
        ),
        DailyVerseItem(
            surahNama = "Al-Furqan",
            surahNomor = 25,
            ayatNomor = 74,
            teksArab = "رَبَّنَا هَبْ لَنَا مِنْ اَزْوَاجِنَا وَذُرِّيّٰتِنَا قُرَّةَ اَعْيُنٍ",
            teksLatin = "Rabbanâ hab lanâ min azwâjinâ wa dzurriyyâtinâ qurrata a'yun",
            terjemahan = "Ya Tuhan kami, anugerahkanlah kepada kami pasangan kami dan keturunan kami sebagai penyejuk hati (kami).",
            tema = "Keluarga Sakinah"
        ),
        DailyVerseItem(
            surahNama = "Asy-Syu'ara'",
            surahNomor = 26,
            ayatNomor = 80,
            teksArab = "وَاِذَا مَرِضْتُ فَهُوَ يَشْفِيْنِ",
            teksLatin = "Wa idzâ maridhtu fahuwa yasyfîn",
            terjemahan = "Dan apabila aku sakit, Dialah yang menyembuhkan aku.",
            tema = "Kesembuhan & Tawakkal"
        ),
        DailyVerseItem(
            surahNama = "An-Naml",
            surahNomor = 27,
            ayatNomor = 19,
            teksArab = "رَبِّ اَوْزِعْنِيْٓ اَنْ اَشْكُرَ نِعْمَتَكَ الَّتِيْٓ اَنْعَمْتَ عَلَيَّ",
            teksLatin = "Rabbi awzi'nî an asykura ni'matakal-latî an'amta 'alayya",
            terjemahan = "Ya Tuhanku, berilah aku ilham untuk tetap mensyukuri nikmat-Mu yang telah Engkau anugerahkan kepadaku.",
            tema = "Syukur Nikmat"
        ),
        DailyVerseItem(
            surahNama = "Al-Qashash",
            surahNomor = 28,
            ayatNomor = 77,
            teksArab = "وَاَحْسِنْ كَمَآ اَحْسَنَ اللّٰهُ اِلَيْكَ",
            teksLatin = "Wa ahsin kamâ ahsanallâhu ilayk",
            terjemahan = "Dan berbuat baiklah (kepada orang lain) sebagaimana Allah telah berbuat baik kepadamu.",
            tema = "Kebaikan & Ihsan"
        ),
        DailyVerseItem(
            surahNama = "Al-'Ankabut",
            surahNomor = 29,
            ayatNomor = 69,
            teksArab = "وَالَّذِيْنَ جَاهَدُوْا فِيْنَا لَنَهْدِيَنَّهُمْ سُبُلَنَا",
            teksLatin = "Walladzîna jâhadû fînâ lanahdiyannahum subulanâ",
            terjemahan = "Dan orang-orang yang berjihad untuk (mencari keridhaan) Kami, benar-benar akan Kami tunjukkan kepada mereka jalan-jalan Kami.",
            tema = "Kesungguhan Iman"
        ),
        DailyVerseItem(
            surahNama = "Ar-Rum",
            surahNomor = 30,
            ayatNomor = 21,
            teksArab = "وَجَعَلَ بَيْنَكُمْ مَّوَدَّةً وَّرَحْمَةً",
            teksLatin = "Wa ja'ala baynakum mawaddataw wa rahmah",
            terjemahan = "Dan Dia menjadikan di antaramu rasa kasih dan sayang.",
            tema = "Cinta & Rahmat"
        ),
        DailyVerseItem(
            surahNama = "Luqman",
            surahNomor = 31,
            ayatNomor = 17,
            teksArab = "وَاصْبِرْ عَلٰى مَآ اَصَابَكَ",
            teksLatin = "Washbir 'alâ mâ ashâbak",
            terjemahan = "Dan bersabarlah terhadap apa yang menimpamu.",
            tema = "Ketabahan Hati"
        ),
        DailyVerseItem(
            surahNama = "As-Sajdah",
            surahNomor = 32,
            ayatNomor = 16,
            teksArab = "يَدْعُوْنَ رَبَّهُمْ خَوْفًا وَّطَمَعًا",
            teksLatin = "Yad'ûna rabbahum khawfaw wa thama'â",
            terjemahan = "Mereka berdoa kepada Tuhannya dengan rasa takut dan harap.",
            tema = "Kekhusyukan Doa"
        ),
        DailyVerseItem(
            surahNama = "Al-Ahzab",
            surahNomor = 33,
            ayatNomor = 3,
            teksArab = "وَتَوَكَّلْ عَلَى اللّٰهِ وَكَفٰى بِاللّٰهِ وَكِيْلًا",
            teksLatin = "Wa tawakkal 'alallâhi wa kafâ billâhi wakîlâ",
            terjemahan = "Dan bertawakallah kepada Allah. Dan cukuplah Allah menjadi Pelindung.",
            tema = "Tawakkal"
        ),
        DailyVerseItem(
            surahNama = "Fathir",
            surahNomor = 35,
            ayatNomor = 2,
            teksArab = "مَا يَفْتَحِ اللّٰهُ لِلنَّاسِ مِنْ رَّحْمَةٍ فَلَا مُمْسِكَ لَهَا",
            teksLatin = "Mâ yaftahillâhu lin-nâsi mir rahmatin falâ mumsika lahâ",
            terjemahan = "Apa saja rahmat yang dianugerahkan Allah kepada manusia, tidak ada yang dapat menahannya.",
            tema = "Kelimpahan Rahmat"
        ),
        DailyVerseItem(
            surahNama = "Yasin",
            surahNomor = 36,
            ayatNomor = 58,
            teksArab = "سَلٰمٌ قَوْلًا مِّنْ رَّبٍّ رَّحِيْمٍ",
            teksLatin = "Salâmun qawlam mir rabbir rahîm",
            terjemahan = "(Kepada mereka dikatakan), 'Salam,' sebagai ucapan selamat dari Tuhan Yang Maha Penyayang.",
            tema = "Kedamaian Surga"
        ),
        DailyVerseItem(
            surahNama = "Az-Zumar",
            surahNomor = 39,
            ayatNomor = 53,
            teksArab = "لَا تَقْنَطُوْا مِنْ رَّحْمَةِ اللّٰهِ",
            teksLatin = "Lâ taqnathû mir rahmatillâh",
            terjemahan = "Janganlah kamu berputus asa dari rahmat Allah.",
            tema = "Ampunan Luas"
        ),
        DailyVerseItem(
            surahNama = "Ghafir",
            surahNomor = 40,
            ayatNomor = 60,
            teksArab = "وَقَالَ رَبُّكُمُ ادْعُوْنِيْٓ اَسْتَجِبْ لَكُمْ",
            teksLatin = "Wa qâla rabbukumud'ûnî astajib lakum",
            terjemahan = "Dan Tuhanmu berfirman, 'Berdoalah kepada-Ku, niscaya akan Aku perkenankan bagimu.'",
            tema = "Janji Pengabulan Doa"
        ),
        DailyVerseItem(
            surahNama = "Fushshilat",
            surahNomor = 41,
            ayatNomor = 34,
            teksArab = "اِدْفَعْ بِالَّتِيْ هِيَ اَحْسَنُ",
            teksLatin = "Idfa' billatî hiya ahsan",
            terjemahan = "Tolaklah (kejahatan itu) dengan cara yang lebih baik.",
            tema = "Kebaikan Membalas Keburukan"
        ),
        DailyVerseItem(
            surahNama = "Asy-Syura",
            surahNomor = 42,
            ayatNomor = 19,
            teksArab = "اَللّٰهُ لَطِيْفٌۢ بِعِبَادِهٖ يَرْزُقُ مَنْ يَّشَاۤءُ",
            teksLatin = "Allâhu lathîfum bi'ibâdihî yarzuqu may yasyâ'",
            terjemahan = "Allah Mahalembut terhadap hamba-hamba-Nya; Dia memberi rezeki kepada siapa yang Dia kehendaki.",
            tema = "Kelembutan & Rezeki"
        ),
        DailyVerseItem(
            surahNama = "Al-Fath",
            surahNomor = 48,
            ayatNomor = 4,
            teksArab = "هُوَ الَّذِيْٓ اَنْزَلَ السَّكِيْنَةَ فِيْ قُلُوْبِ الْمُؤْمِنِيْنَ",
            teksLatin = "Huwal-ladzî anzalas-sakînata fî qulûbil-mu'minîn",
            terjemahan = "Dialah yang telah menurunkan ketenangan ke dalam hati orang-orang mukmin.",
            tema = "Ketenangan Jiwa"
        ),
        DailyVerseItem(
            surahNama = "Al-Hujurat",
            surahNomor = 49,
            ayatNomor = 10,
            teksArab = "اِنَّمَا الْمُؤْمِنُوْنَ اِخْوَةٌ فَاَصْلِحُوْا بَيْنَ اَخَوَيْكُمْ",
            teksLatin = "Innamal-mu'minûna ikhwatun fa ashlihû bayna akhawaykum",
            terjemahan = "Sesungguhnya orang-orang mukmin itu bersaudara, karena itu damaikanlah antara kedua saudaramu.",
            tema = "Persaudaraan Islam"
        ),
        DailyVerseItem(
            surahNama = "Qaf",
            surahNomor = 50,
            ayatNomor = 16,
            teksArab = "وَنَحْنُ اَقْرَبُ اِلَيْهِ مِنْ حَبْلِ الْوَرِيْدِ",
            teksLatin = "Wa nahnu aqrabu ilayhi min hablil-warîd",
            terjemahan = "Dan Kami lebih dekat kepadanya daripada urat lehernya.",
            tema = "Kedekatan Mahakuasa"
        ),
        DailyVerseItem(
            surahNama = "Ar-Rahman",
            surahNomor = 55,
            ayatNomor = 13,
            teksArab = "فَبِاَيِّ اٰلَاۤءِ رَبِّكُمَا تُكَذِّبٰنِ",
            teksLatin = "Fabi'ayyi âlâ'i rabbikumâ tukadz-dzibân",
            terjemahan = "Maka nikmat Tuhanmu yang manakah yang kamu dustakan?",
            tema = "Kesadaran Nikmat"
        ),
        DailyVerseItem(
            surahNama = "Al-Hadid",
            surahNomor = 57,
            ayatNomor = 4,
            teksArab = "وَهُوَ مَعَكُمْ اَيْنَ مَا كُنْتُمْ",
            teksLatin = "Wa huwa ma'akum ayna mâ kuntum",
            terjemahan = "Dan Dia bersama kamu di mana saja kamu berada.",
            tema = "Penyertaan Allah"
        ),
        DailyVerseItem(
            surahNama = "Al-Hasyr",
            surahNomor = 59,
            ayatNomor = 18,
            teksArab = "يٰٓاَيُّهَا الَّذِيْنَ اٰمَنُوا اتَّقُوا اللّٰهَ وَلْتَنْظُرْ نَفْسٌ مَّا قَدَّمَتْ لِغَدٍ",
            teksLatin = "Yâ ayyuhal-ladzîna âmanut-taqullâha waltanzhur nafsum mâ qaddamat lighad",
            terjemahan = "Wahai orang-orang yang beriman! Bertakwalah kepada Allah dan hendaklah setiap orang memperhatikan apa yang telah diperbuatnya untuk hari esok.",
            tema = "Introspeksi Diri"
        ),
        DailyVerseItem(
            surahNama = "At-Taghabun",
            surahNomor = 64,
            ayatNomor = 13,
            teksArab = "اَللّٰهُ لَآ اِلٰهَ اِلَّا هُوَ وَعَلَى اللّٰهِ فَلْيَتَوَكَّلِ الْمُؤْمِنُوْنَ",
            teksLatin = "Allâhu lâ ilâha illâ huw, wa 'alallâhi falyatawakkalil-mu'minûn",
            terjemahan = "Allah, tidak ada tuhan selain Dia. Dan hendaklah orang-orang mukmin bertawakal kepada Allah.",
            tema = "Tawakkal Mukmin"
        ),
        DailyVerseItem(
            surahNama = "At-Talaq",
            surahNomor = 65,
            ayatNomor = 3,
            teksArab = "وَمَنْ يَّتَوَكَّلْ عَلَى اللّٰهِ فَهُوَ حَسْبُهٗ",
            teksLatin = "Wa may yatawakkal 'alallâhi fahuwa hasbuh",
            terjemahan = "Dan barangsiapa bertawakal kepada Allah, niscaya Allah akan mencukupkan (keperluan)nya.",
            tema = "Kecukupan Tawakkal"
        ),
        DailyVerseItem(
            surahNama = "Al-Mulk",
            surahNomor = 67,
            ayatNomor = 14,
            teksArab = "اَلَا يَعْلَمُ مَنْ خَلَقَ وَهُوَ اللَّطِيْفُ الْخَبِيْرُ",
            teksLatin = "Alâ ya'lamu man khalaq, wa huwal-lathîful-khabîr",
            terjemahan = "Apakah (pantas) Allah yang menciptakan itu tidak mengetahui? Dan Dia Mahahalus, Maha Mengetahui.",
            tema = "Kekuasaan & Pengetahuan"
        ),
        DailyVerseItem(
            surahNama = "Al-Insan",
            surahNomor = 76,
            ayatNomor = 9,
            teksArab = "اِنَّمَا نُطْعِمُكُمْ لِوَجْهِ اللّٰهِ لَا نُرِيْدُ مِنْكُمْ جَزَاۤءً وَّلَا شُكُوْرًا",
            teksLatin = "Innamâ nuth'imukum liwajhillâhi lâ nurîdu minkum jazâ'aw wa lâ syukûrâ",
            terjemahan = "Sesungguhnya kami memberi makanan kepadamu hanyalah karena mengharapkan keridhaan Allah, kami tidak mengharap balasan dan terima kasih darimu.",
            tema = "Ikhlas Memberi"
        ),
        DailyVerseItem(
            surahNama = "Al-Balad",
            surahNomor = 90,
            ayatNomor = 17,
            teksArab = "وَتَوَاصَوْا بِالصَّبْرِ وَتَوَاصَوْا بِالْمَرْحَمَةِ",
            teksLatin = "Wa tawâshaw bish-shabri wa tawâshaw bil-marhamah",
            terjemahan = "Dan saling berpesan untuk bersabar dan saling berpesan untuk berkasih sayang.",
            tema = "Sabar & Kasih Sayang"
        ),
        DailyVerseItem(
            surahNama = "Asy-Syams",
            surahNomor = 91,
            ayatNomor = 9,
            teksArab = "قَدْ اَفْلَحَ مَنْ زَكّٰىهَا",
            teksLatin = "Qad aflaha man zakkâhâ",
            terjemahan = "Sungguh beruntung orang yang menyucikan (jiwa itu).",
            tema = "Penyucian Jiwa"
        ),
        DailyVerseItem(
            surahNama = "Adh-Dhuha",
            surahNomor = 93,
            ayatNomor = 5,
            teksArab = "وَلَسَوْفَ يُعْطِيْكَ رَبُّكَ فَتَرْضٰى",
            teksLatin = "Wa lasawfa yu'thîka rabbuka fatardhâ",
            terjemahan = "Dan sungguh, kelak Tuhanmu pasti memberikan karunia-Nya kepadamu, sehingga engkau menjadi puas.",
            tema = "Kabar Gembira"
        ),
        DailyVerseItem(
            surahNama = "Al-Insyirah",
            surahNomor = 94,
            ayatNomor = 5,
            teksArab = "فَاِنَّ مَعَ الْعُسْرِ يُسْرًا",
            teksLatin = "Fa inna ma'al-'usri yusrâ",
            terjemahan = "Maka sesungguhnya beserta kesulitan itu ada kemudahan.",
            tema = "Kemudahan & Harapan"
        ),
        DailyVerseItem(
            surahNama = "Al-Insyirah",
            surahNomor = 94,
            ayatNomor = 6,
            teksArab = "اِنَّ مَعَ الْعُسْرِ يُسْرًا",
            teksLatin = "Inna ma'al-'usri yusrâ",
            terjemahan = "Sesungguhnya beserta kesulitan itu ada kemudahan.",
            tema = "Kepastian Kemudahan"
        ),
        DailyVerseItem(
            surahNama = "At-Tin",
            surahNomor = 95,
            ayatNomor = 4,
            teksArab = "لَقَدْ خَلَقْنَا الْاِنْسَانَ فِيْٓ اَحْسَنِ تَقْوِيْمٍ",
            teksLatin = "Laqad khalaqnal-insâna fî ahsani taqwîm",
            terjemahan = "Sungguh, Kami telah menciptakan manusia dalam bentuk yang sebaik-baiknya.",
            tema = "Kesempurnaan Ciptaan"
        ),
        DailyVerseItem(
            surahNama = "Al-'Alaq",
            surahNomor = 96,
            ayatNomor = 1,
            teksArab = "اِقْرَأْ بِاسْمِ رَبِّكَ الَّذِيْ خَلَقَ",
            teksLatin = "Iqra' bismi rabbikal-ladzî khalaq",
            terjemahan = "Bacalah dengan (menyebut) nama Tuhanmu yang menciptakan.",
            tema = "Seruan Literasi & Iman"
        ),
        DailyVerseItem(
            surahNama = "Al-Qadr",
            surahNomor = 97,
            ayatNomor = 3,
            teksArab = "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ اَلْفِ شَهْرٍ",
            teksLatin = "Laylatul-qadri khayrum min alfi syahr",
            terjemahan = "Malam kemuliaan itu lebih baik daripada seribu bulan.",
            tema = "Kemuliaan Lailatul Qadr"
        ),
        DailyVerseItem(
            surahNama = "Al-'Ashr",
            surahNomor = 103,
            ayatNomor = 3,
            teksArab = "اِلَّا الَّذِيْنَ اٰمَنُوْا وَعَمِلُوا الصّٰلِحٰتِ وَتَوَاصَوْا بِالْحَقِّ وَتَوَاصَوْا بِالصَّبْرِ",
            teksLatin = "Illalladzîna âmanû wa 'amilush-shâlihâti wa tawâshaw bil-haqqi wa tawâshaw bish-shabr",
            terjemahan = "Kecuali orang-orang yang beriman dan mengerjakan kebajikan serta saling menasihati untuk kebenaran dan saling menasihati untuk kesabaran.",
            tema = "Kunci Keberuntungan Waktu"
        ),
        DailyVerseItem(
            surahNama = "Al-Kautsar",
            surahNomor = 108,
            ayatNomor = 2,
            teksArab = "فَصَلِّ لِرَبِّكَ وَانْحَرْ",
            teksLatin = "Fashalli lirabbika wanhar",
            terjemahan = "Maka laksanakanlah sholat karena Tuhanmu, dan berkurbanlah.",
            tema = "Ibadah & Pengorbanan"
        ),
        DailyVerseItem(
            surahNama = "Al-Ikhlas",
            surahNomor = 112,
            ayatNomor = 1,
            teksArab = "قُلْ هُوَ اللّٰهُ اَحَدٌ",
            teksLatin = "Qul huwallâhu ahad",
            terjemahan = "Katakanlah (Muhammad), 'Dialah Allah, Yang Maha Esa.'",
            tema = "Kemurnian Tauhid"
        ),
    )

    fun getDailyVerse(calendar: java.util.Calendar = java.util.Calendar.getInstance()): DailyVerseItem {
        val year = calendar.get(java.util.Calendar.YEAR)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        val hour = calendar.get(java.util.Calendar.HOUR_OF_DAY)

        // Berganti setiap 8 jam: (00:00-08:00, 08:00-16:00, 16:00-24:00)
        val dayNumber = year * 366 + month * 31 + day
        val period = hour / 8 // 0, 1, 2
        val index = ((dayNumber * 3 + period) % listVerses.size).let { if (it < 0) it + listVerses.size else it }
        return listVerses[index]
    }

    fun getDailyVersePeriodLabel(calendar: java.util.Calendar = java.util.Calendar.getInstance()): String {
        val hour = calendar.get(java.util.Calendar.HOUR_OF_DAY)
        val period = hour / 8
        return when (period) {
            0 -> "Pagi Dini (00:00 - 08:00)"
            1 -> "Siang Hari (08:00 - 16:00)"
            else -> "Malam Hari (16:00 - 24:00)"
        }
    }
}

