package com.quranapp.android.sajdah

data class SajdahVerseItem(
    val no: Int,
    val surahNama: String,
    val surahNomor: Int,
    val ayatNomor: Int,
    val juz: Int,
    val teksArab: String,
    val teksLatin: String,
    val terjemahan: String
)

object SajdahVersesData {
    val doaSujudTilawahArab = "سَجَدَ وَجْهِيَ لِلَّذِيْ خَلَقَهُ وَصَوَّرَهُ وَشَقَّ سَمْعَهُ وَبَصَرَهُ بِحَوْلِهِ وَقُوَّتِهِ فَتَبَارَكَ اللّٰهُ اَحْسَنُ الْخَالِقِيْنَ"
    val doaSujudTilawahLatin = "Sajada wajhiya lilladzii khalaqahuu wa shawwarahuu wa syaqqa sam'ahuu wa basharahuu bihaulii wa quwwatihii fatabaarakallaahu ahsanul-khaaliqiin."
    val doaSujudTilawahArti = "Bersujud wajahku kepada Dzat yang menciptakannya, membentuk rupanya, dan membuka pendengaran serta penglihatannya dengan daya dan kekuatan-Nya. Maka Maha Berkah Allah, sebaik-baik Pencipta."

    val listSajdah = listOf(
        SajdahVerseItem(
            no = 1,
            surahNama = "Al-A'raf",
            surahNomor = 7,
            ayatNomor = 206,
            juz = 9,
            teksArab = "اِنَّ الَّذِيْنَ عِنْدَ رَبِّكَ لَا يَسْتَكْبِرُوْنَ عَنْ عِبَادَتِهٖ وَيُسَبِّحُوْنَهٗ وَلَهٗ يَسْجُدُوْنَ ۩",
            teksLatin = "Innalladzîna 'inda rabbika lâ yastakbirûna 'an 'ibâdatihî wa yusabbihûnahû wa lahû yasjudûn.",
            terjemahan = "Sesungguhnya orang-orang yang ada di sisi Tuhanmu tidak merasa enggan menyembah-Nya, mereka menyucikan-Nya dan hanya kepada-Nya mereka bersujud."
        ),
        SajdahVerseItem(
            no = 2,
            surahNama = "Ar-Ra'd",
            surahNomor = 13,
            ayatNomor = 15,
            juz = 13,
            teksArab = "وَلِلّٰهِ يَسْجُدُ مَنْ فِى السَّمٰوٰتِ وَالْاَرْضِ طَوْعًا وَّكَرْهًا وَّظِلٰلُهُمْ بِالْغُدُوِّ وَالْاٰصَالِ ۩",
            teksLatin = "Wa lillâhi yasjudu man fis-samâwâti wal-ardhi thaw'aw wa karhaw wa zhilâluhum bil-ghuduwwi wal-âshâl.",
            terjemahan = "Dan semua yang ada di langit dan di bumi bersujud kepada Allah, baik dengan kemauan sendiri maupun terpaksa, dan (bersujud pula) bayang-bayang mereka pada waktu pagi dan petang."
        ),
        SajdahVerseItem(
            no = 3,
            surahNama = "An-Nahl",
            surahNomor = 16,
            ayatNomor = 50,
            juz = 14,
            teksArab = "يَخَافُوْنَ رَبَّهُمْ مِّنْ فَوْقِهِمْ وَيَفْعَلُوْنَ مَا يُؤْمَرُوْنَ ۩",
            teksLatin = "Yakhâfûna rabbahum min fawqihim wa yaf'alûna mâ yu'marûn.",
            terjemahan = "Mereka takut kepada Tuhan yang berkuasa di atas mereka dan melaksanakan apa yang diperintahkan (kepada mereka)."
        ),
        SajdahVerseItem(
            no = 4,
            surahNama = "Al-Isra'",
            surahNomor = 17,
            ayatNomor = 109,
            juz = 15,
            teksArab = "وَيَخِرُّوْنَ لِلْاَذْقَانِ يَبْكُوْنَ وَيَزِيْدُهُمْ خُشُوْعًا ۩",
            teksLatin = "Wa yakhirrûna lil-adzqâni yabkûna wa yazîduhum khusyû'â.",
            terjemahan = "Dan mereka menyungkurkan wajah sambil menangis dan mereka bertambah khusyuk."
        ),
        SajdahVerseItem(
            no = 5,
            surahNama = "Maryam",
            surahNomor = 19,
            ayatNomor = 58,
            juz = 16,
            teksArab = "اِذَا تُتْلٰى عَلَيْهِمْ اٰيٰتُ الرَّحْمٰنِ خَرُّوْا سُجَّدًا وَّبُكِيًّا ۩",
            teksLatin = "Idzâ tutlâ 'alaihim âyâtur-rahmâni kharrû sujjadaw wa bukiyyâ.",
            terjemahan = "Apabila dibacakan ayat-ayat Allah Yang Maha Pengasih kepada mereka, maka mereka tunduk sujud dan menangis."
        ),
        SajdahVerseItem(
            no = 6,
            surahNama = "Al-Hajj",
            surahNomor = 22,
            ayatNomor = 18,
            juz = 17,
            teksArab = "اَلَمْ تَرَ اَنَّ اللّٰهَ يَسْجُدُ لَهٗ مَنْ فِى السَّمٰوٰتِ وَمَنْ فِى الْاَرْضِ وَالشَّمْسُ وَالْقَمَرُ وَالنُّجُوْمُ وَالْجِبَالُ وَالشَّجَرُ وَالدَّوَاۤبُّ وَكَثِيْرٌ مِّنَ النَّاسِۗ ۩",
            teksLatin = "A lam tara annallâha yasjudu lahû man fis-samâwâti wa man fil-ardhi wasy-syamsu wal-qamaru wan-nujûmu wal-jibâlu wasy-syajaru wad-dawâbbu wa katsîrum minan-nâs.",
            terjemahan = "Tidakkah engkau tahu bahwa siapa yang ada di langit dan siapa yang ada di bumi bersujud kepada Allah, juga matahari, bulan, bintang, gunung-gunung, pohon-pohon, hewan-hewan melata dan banyak di antara manusia."
        ),
        SajdahVerseItem(
            no = 7,
            surahNama = "Al-Hajj",
            surahNomor = 22,
            ayatNomor = 77,
            juz = 17,
            teksArab = "يٰٓاَيُّهَا الَّذِيْنَ اٰمَنُوا ارْكَعُوْا وَاسْجُدُوْا وَاعْبُدُوْا رَبَّكُمْ وَافْعَلُوا الْخَيْرَ لَعَلَّكُمْ تُفْلِحُوْنَ ۩",
            teksLatin = "Yâ ayyuhalladzîna âmanurka'û wasjudû wa'budû rabbakum waf'alul-khaira la'allakum tuflihûn.",
            terjemahan = "Wahai orang-orang yang beriman! Rukuklah, sujudlah, dan sembahlah Tuhanmu; dan berbuatlah kebaikan, agar kamu beruntung."
        ),
        SajdahVerseItem(
            no = 8,
            surahNama = "Al-Furqan",
            surahNomor = 25,
            ayatNomor = 60,
            juz = 19,
            teksArab = "وَاِذَا قِيْلَ لَهُمُ اسْجُدُوْا لِلرَّحْمٰنِ قَالُوْا وَمَا الرَّحْمٰنُ اَنَسْجُدُ لِمَا تَأْمُرُنَا وَزَادَهُمْ نُفُوْرًا ۩",
            teksLatin = "Wa idzâ qîla lahumusjudû lir-rahmâni qâlû wa mar-rahmân, a nasjudu limâ ta'murunâ wa zâdahum nufûrâ.",
            terjemahan = "Dan apabila dikatakan kepada mereka, 'Sujudlah kamu kepada Yang Maha Pengasih,' mereka menjawab, 'Siapakah Yang Maha Pengasih itu? Apakah kami harus sujud kepada apa yang engkau perintahkan kepada kami?' dan hal itu menambah mereka jauh (dari iman)."
        ),
        SajdahVerseItem(
            no = 9,
            surahNama = "An-Naml",
            surahNomor = 27,
            ayatNomor = 26,
            juz = 19,
            teksArab = "اَللّٰهُ لَآ اِلٰهَ اِلَّا هُوَ رَبُّ الْعَرْشِ الْعَظِيْمِ ۩",
            teksLatin = "Allâhu lâ ilâha illâ huwa rabbul-'arsyil-'azhîm.",
            terjemahan = "Allah, tidak ada tuhan selain Dia, Tuhan yang mempunyai 'Arsy yang agung."
        ),
        SajdahVerseItem(
            no = 10,
            surahNama = "As-Sajdah",
            surahNomor = 32,
            ayatNomor = 15,
            juz = 21,
            teksArab = "اِنَّمَا يُؤْمِنُ بِاٰيٰتِنَا الَّذِيْنَ اِذَا ذُكِّرُوْا بِهَا خَرُّوْا سُجَّدًا وَّسَبَّحُوْا بِحَمْدِ رَبِّهِمْ وَهُمْ لَا يَسْتَكْبِرُوْنَ ۩",
            teksLatin = "Innamâ yu'minu bi'âyâtinalladzîna idzâ dzukkirû bihâ kharrû sujjadaw wa sabbahû bihamdi rabbihim wa hum lâ yastakbirûn.",
            terjemahan = "Orang-orang yang beriman dengan ayat-ayat Kami, hanyalah orang-orang yang apabila diperingatkan dengannya (ayat-ayat Kami), mereka menyungkur sujud dan bertasbih serta memuji Tuhannya, dan mereka tidak menyombongkan diri."
        ),
        SajdahVerseItem(
            no = 11,
            surahNama = "Sad",
            surahNomor = 38,
            ayatNomor = 24,
            juz = 23,
            teksArab = "وَظَنَّ دَاوٗدُ اَنَّمَا فَتَنّٰهُ فَاسْتَغْفَرَ رَبَّهٗ وَخَرَّ رَاكِعًا وَّاَنَابَ ۩",
            teksLatin = "Wa zhanna dâwûdu annamâ fatannâhu fastaghfara rabbahû wa kharra râki'aw wa anâb.",
            terjemahan = "Dan Dawud menduga bahwa Kami mengujinya; maka dia memohon ampunan kepada Tuhannya lalu menyungkur sujud dan bertobat."
        ),
        SajdahVerseItem(
            no = 12,
            surahNama = "Fussilat",
            surahNomor = 41,
            ayatNomor = 38,
            juz = 24,
            teksArab = "فَاِنِ اسْتَكْبَرُوْا فَالَّذِيْنَ عِنْدَ رَبِّكَ يُسَبِّحُوْنَ لَهٗ بِالَّيْلِ وَالنَّهَارِ وَهُمْ لَا يَسْـَٔمُوْنَ ۩",
            teksLatin = "Fa inistakbarû falladzîna 'inda rabbika yusabbihûna lahû bil-laili wan-nahâri wa hum lâ yas'amûn.",
            terjemahan = "Jika mereka menyombongkan diri, maka mereka (malaikat) yang di sisi Tuhanmu bertasbih kepada-Nya pada malam dan siang hari, sedang mereka tidak pernah merasa jenuh."
        ),
        SajdahVerseItem(
            no = 13,
            surahNama = "An-Najm",
            surahNomor = 53,
            ayatNomor = 62,
            juz = 27,
            teksArab = "فَاسْجُدُوْا لِلّٰهِ وَاعْبُدُوْا ۩",
            teksLatin = "Fasjudû lillâhi wa'budû.",
            terjemahan = "Maka bersujudlah kepada Allah dan sembahlah (Dia)."
        ),
        SajdahVerseItem(
            no = 14,
            surahNama = "Al-Insyiqaq",
            surahNomor = 84,
            ayatNomor = 21,
            juz = 30,
            teksArab = "وَاِذَا قُرِئَ عَلَيْهِمُ الْقُرْاٰنُ لَا يَسْجُدُوْنَ ۩",
            teksLatin = "Wa idzâ quri'a 'alaihimul-qur'ânu lâ yasjudûn.",
            terjemahan = "Dan apabila Al-Qur'an dibacakan kepada mereka, mereka tidak (mau) bersujud."
        ),
        SajdahVerseItem(
            no = 15,
            surahNama = "Al-'Alaq",
            surahNomor = 96,
            ayatNomor = 19,
            juz = 30,
            teksArab = "كَلَّاۗ لَا تُطِعْهُ وَاسْجُدْ وَاقْتَرِبْ ۩",
            teksLatin = "Kallâ, lâ tuthi'hu wasjud waqtarib.",
            terjemahan = "Sekali-kali tidak! Janganlah kamu patuh kepadanya; dan sujudlah serta dekatkanlah (dirimu kepada Allah)."
        ),
    )
}
