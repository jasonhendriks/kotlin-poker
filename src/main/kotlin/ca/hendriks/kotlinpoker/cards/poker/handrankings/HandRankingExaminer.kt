package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand

interface HandRankingExaminer {
    fun test(hand: PokerHand): HandRanking?
}
