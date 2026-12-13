package com.example.genshinwish.data


import com.example.genshinwish.R

object DataSource {
    // 1 молитва (160 примогемов), 10 молитв (1600 примогемов)
    public val quantityOptions: List<Pair<Int, Int>> = listOf(
        Pair(R.string.wish_1, 1),
        Pair(R.string.wish_10, 10)
    )

    val flavors = listOf(R.string.flavor1, R.string.flavor2, R.string.flavor3)
}