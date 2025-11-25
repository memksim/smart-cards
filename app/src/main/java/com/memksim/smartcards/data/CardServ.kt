package com.memksim.smartcards.data

data class CardServ(
    val id: String,
    val front: String,
    val back: String
)
//формат карточки приходящий из сервера, нужно поменять по факту.