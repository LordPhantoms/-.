package com.example.model

import com.example.R

object FactlandCategories {
    const val ANCIENT_IRAN = "ancient_iran"
    const val SPACE_ASTRONOMY = "space_astronomy"
    const val HUMAN_BODY = "human_body"
    const val STRANGE_CREATURES = "strange_creatures"
    const val IRANIAN_ENGINEERING = "iranian_engineering"
    const val ARCHAEOLOGY_MYSTERIES = "archaeology_mysteries"
    const val NATURE_WONDERS = "nature_wonders"
    const val WORLD_HISTORY = "world_history"
    const val WEIRD_PHYSICS = "weird_physics"
    const val MYSTERIOUS_PLACES = "mysterious_places"
    const val INVENTIONS_DISCOVERIES = "inventions_discoveries"
    const val IRANIAN_CULTURE = "iranian_culture"

    val all: List<CategoryInfo> = listOf(
        CategoryInfo(
            id = ANCIENT_IRAN,
            titleFa = "اسرار ایران باستان",
            subtitleFa = "هخامنشیان، تخت جمشید، اشکانیان و ساسانیان",
            bannerKey = "persia",
            isIranFocused = true,
        ),
        CategoryInfo(
            id = SPACE_ASTRONOMY,
            titleFa = "فضا و نجوم",
            subtitleFa = "سیارات، ستاره‌ها، سیاه‌چاله‌ها و کیهان",
            bannerKey = "cosmos",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = HUMAN_BODY,
            titleFa = "بدن انسان",
            subtitleFa = "مغز، قلب، حافظه، خواب و حواس",
            bannerKey = "science",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = STRANGE_CREATURES,
            titleFa = "موجودات عجیب",
            subtitleFa = "جانوران نادر، اعماق دریا و رفتارهای شگفت‌انگیز",
            bannerKey = "nature",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = IRANIAN_ENGINEERING,
            titleFa = "مهندسی و اختراعات ایرانی",
            subtitleFa = "قنات، بادگیر، سازه‌های آبی و دانشمندان ایرانی",
            bannerKey = "persia",
            isIranFocused = true,
        ),
        CategoryInfo(
            id = ARCHAEOLOGY_MYSTERIES,
            titleFa = "رازهای باستان‌شناسی",
            subtitleFa = "شهرهای باستانی، کتیبه‌ها و کاوش‌های تاریخی",
            bannerKey = "persia",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = NATURE_WONDERS,
            titleFa = "شگفتی‌های طبیعت",
            subtitleFa = "غارها، آبشارها، کویرها و پدیده‌های زمین",
            bannerKey = "nature",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = WORLD_HISTORY,
            titleFa = "تاریخ جهان",
            subtitleFa = "تمدن‌ها، امپراتوری‌ها و رویدادهای سرنوشت‌ساز",
            bannerKey = "persia",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = WEIRD_PHYSICS,
            titleFa = "علم و فیزیک عجیب",
            subtitleFa = "نور، زمان، کوانتوم و آزمایش‌های علمی",
            bannerKey = "science",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = MYSTERIOUS_PLACES,
            titleFa = "مکان‌های مرموز جهان",
            subtitleFa = "شهرهای متروکه، سازه‌های خاص و پدیده‌های جغرافیایی",
            bannerKey = "nature",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = INVENTIONS_DISCOVERIES,
            titleFa = "اختراعات و اکتشافات",
            subtitleFa = "مخترعان، فناوری‌های تاریخی و کشفیات بزرگ",
            bannerKey = "science",
            isIranFocused = false,
        ),
        CategoryInfo(
            id = IRANIAN_CULTURE,
            titleFa = "فرهنگ و شگفتی‌های ایرانی",
            subtitleFa = "نوروز، زبان فارسی، معماری، موسیقی و میراث",
            bannerKey = "persia",
            isIranFocused = true,
        ),
    )

    fun findById(id: String): CategoryInfo? = all.firstOrNull { it.id == id }

    fun bannerDrawableForKey(key: String): Int = when (key) {
        "persia" -> R.drawable.img_persia_heritage
        "cosmos" -> R.drawable.img_cosmos_banner
        "nature" -> R.drawable.img_nature_earth
        "science" -> R.drawable.img_science_mind
        else -> R.drawable.img_persia_heritage
    }
}
