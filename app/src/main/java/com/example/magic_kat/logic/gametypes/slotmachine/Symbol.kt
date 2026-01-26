package com.example.magic_kat.logic.gametypes.slotmachine

import androidx.annotation.DrawableRes
import com.example.magic_kat.R

enum class Symbol(@DrawableRes val iconRes: Int) {
    CHERRY(R.drawable.cherry_icon),
    LEMON(R.drawable.lemon_icon),
    ORANGE(R.drawable.orange_icon),
    BAR(R.drawable.gold_icon),
    SEVEN(R.drawable.seven_icon)
}