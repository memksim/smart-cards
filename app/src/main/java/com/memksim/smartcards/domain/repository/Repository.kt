package com.memksim.smartcards.domain.repository

import com.memksim.smartcards.domain.entity.Card

interface Repository {

    suspend fun getCards(): List<Card>

    suspend fun saveCard(card: Card)

    suspend fun deleteCard(id: String)
}