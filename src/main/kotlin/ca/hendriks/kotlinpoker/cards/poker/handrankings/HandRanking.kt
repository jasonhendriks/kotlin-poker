package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class HandRanking(
    val hand: PokerHand,
    val category: HandRankingCategory,
    val description: String,
    val rank: Int
)
