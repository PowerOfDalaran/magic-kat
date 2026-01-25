package com.example.magic_kat.logic.gametypes.scratchcard

enum class Symbol(val reward: Int) {
    CHERRY(1),
    LEMON(2),
    STAR(5),
    DIAMOND(10),
    SKULL(0),
    UNKNOWN(-1)
}