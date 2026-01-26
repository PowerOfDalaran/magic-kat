package com.example.magic_kat.logic.gametypes.scratchcard

import androidx.annotation.DrawableRes
import com.example.magic_kat.R

enum class Symbol(val reward: Int, @DrawableRes val iconRes: Int) {
    CHERRY(1, R.drawable.cherry_icon),
    LEMON(2, R.drawable.lemon_icon),
    STAR(5, R.drawable.orange_icon),
    DIAMOND(10, R.drawable.gold_icon),
    SKULL(0, R.drawable.chip_icon),
    UNKNOWN(-1, R.drawable.wallet_icon)
}