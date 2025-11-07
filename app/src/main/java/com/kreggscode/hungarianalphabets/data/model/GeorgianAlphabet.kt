package com.kreggscode.hungarianalphabets.data.model

data class GeorgianLetter(
    val character: String,
    val name: String,
    val pronunciation: String,
    val englishEquivalent: String,
    val example: String,
    val exampleTranslation: String,
    val strokeOrder: List<String> = emptyList()
)

object GeorgianAlphabetData {
    val mkhedruli = listOf(
        GeorgianLetter("ა", "ani", "a", "a", "არი (ari)", "eagle"),
        GeorgianLetter("ბ", "bani", "b", "b", "ბატი (bati)", "duck"),
        GeorgianLetter("გ", "gani", "g", "g", "გომი (gomi)", "boat"),
        GeorgianLetter("დ", "doni", "d", "d", "დედა (deda)", "mother"),
        GeorgianLetter("ე", "eni", "e", "e", "ენა (ena)", "language"),
        GeorgianLetter("ვ", "vini", "v", "v", "ვაშლი (vashli)", "apple"),
        GeorgianLetter("ზ", "zeni", "z", "z", "ზარი (zari)", "bell"),
        GeorgianLetter("თ", "tani", "t'", "th", "თავი (tavi)", "head"),
        GeorgianLetter("ი", "ini", "i", "i", "ირემი (iremi)", "deer"),
        GeorgianLetter("კ", "k'ani", "k'", "k", "კატა (k'at'a)", "cat"),
        GeorgianLetter("ლ", "lasi", "l", "l", "ლომი (lomi)", "lion"),
        GeorgianLetter("მ", "mani", "m", "m", "მზე (mze)", "sun"),
        GeorgianLetter("ნ", "nari", "n", "n", "ნავი (navi)", "boat"),
        GeorgianLetter("ო", "oni", "o", "o", "ოჯახი (ojakhi)", "family"),
        GeorgianLetter("პ", "p'ari", "p'", "p", "პური (p'uri)", "bread"),
        GeorgianLetter("ჟ", "zhani", "zh", "zh", "ჟირაფი (zhirapi)", "giraffe"),
        GeorgianLetter("რ", "rae", "r", "r", "როგორ (rogor)", "how"),
        GeorgianLetter("ს", "sani", "s", "s", "სახლი (sakhli)", "house"),
        GeorgianLetter("ტ", "t'ari", "t'", "t", "ტომი (t'omi)", "tribe"),
        GeorgianLetter("უ", "uni", "u", "u", "უნივერსიტეტი (universit'et'i)", "university"),
        GeorgianLetter("ფ", "pari", "p", "ph", "ფული (puli)", "money"),
        GeorgianLetter("ქ", "khani", "k", "kh", "ქალი (kali)", "woman"),
        GeorgianLetter("ღ", "ghani", "gh", "gh", "ღამე (ghame)", "night"),
        GeorgianLetter("ყ", "q'ari", "q'", "q", "ყველა (q'vela)", "everyone"),
        GeorgianLetter("შ", "shini", "sh", "sh", "შავი (shavi)", "black"),
        GeorgianLetter("ჩ", "chini", "ch", "ch", "ჩაი (chai)", "tea"),
        GeorgianLetter("ც", "tsani", "ts", "ts", "ცა (tsa)", "sky"),
        GeorgianLetter("ძ", "dzili", "dz", "dz", "ძაღლი (dzaghli)", "dog"),
        GeorgianLetter("წ", "ts'ili", "ts'", "ts", "წიგნი (ts'igni)", "book"),
        GeorgianLetter("ჭ", "ch'ari", "ch'", "ch", "ჭიქა (ch'ika)", "cup"),
        GeorgianLetter("ხ", "khani", "kh", "kh", "ხე (khe)", "tree"),
        GeorgianLetter("ჯ", "jani", "j", "j", "ჯიში (jishi)", "breed"),
        GeorgianLetter("ჰ", "hae", "h", "h", "ჰაერი (haeri)", "air")
    )
}

data class CultureTopic(
    val id: String,
    val title: String,
    val description: String,
    val content: String
)

object GeorgianCultureData {
    val topics = listOf(
        CultureTopic(
            id = "history",
            title = "Georgian History",
            description = "Ancient civilization with 3000+ years of history",
            content = """
                Georgia has one of the oldest civilizations in the world, with a history spanning over 3,000 years.
                
                Key Historical Periods:
                • Kingdom of Colchis (13th-1st century BC)
                • Kingdom of Iberia (4th century BC - 6th century AD)
                • Golden Age under Queen Tamar (12th-13th century)
                • Soviet Era (1921-1991)
                • Modern Independence (1991-present)
                
                Georgia adopted Christianity in 337 AD, making it one of the first Christian nations.
            """.trimIndent()
        ),
        CultureTopic(
            id = "cuisine",
            title = "Georgian Cuisine",
            description = "UNESCO Intangible Cultural Heritage",
            content = """
                Georgian cuisine is recognized by UNESCO as an Intangible Cultural Heritage.
                
                Famous Dishes:
                • Khachapuri - Cheese-filled bread (national dish)
                • Khinkali - Soup dumplings
                • Mtsvadi - Georgian BBQ
                • Lobio - Bean stew
                • Churchkhela - Walnut candy
                
                Georgian wine-making tradition dates back 8,000 years, making it the oldest in the world!
            """.trimIndent()
        ),
        CultureTopic(
            id = "traditions",
            title = "Georgian Traditions",
            description = "Rich cultural heritage and customs",
            content = """
                Georgian culture is known for its warm hospitality and ancient traditions.
                
                Key Traditions:
                • Supra - Traditional feast with toastmaster (Tamada)
                • Polyphonic singing (UNESCO Heritage)
                • Traditional dance (Kartuli, Khorumi)
                • Wine-making in Qvevri (clay vessels)
                • Chokha - Traditional clothing
                
                The Georgian toast tradition is an art form, with elaborate toasts to family, friends, and ancestors.
            """.trimIndent()
        ),
        CultureTopic(
            id = "grammar",
            title = "Georgian Grammar",
            description = "Unique linguistic structure",
            content = """
                Georgian is a Kartvelian language with unique grammatical features.
                
                Key Features:
                • No grammatical gender
                • 7 cases (nominative, ergative, dative, genitive, instrumental, adverbial, vocative)
                • Agglutinative structure
                • Complex verb system
                • Subject-Object-Verb word order
                
                Georgian has its own unique alphabet and is not related to any other major language family.
            """.trimIndent()
        )
    )
}
