package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.Card
import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import ca.hendriks.kotlinpoker.cards.poker.handrankings.HandRankingCategory.FLUSH
import kotlin.math.pow

private val MAX_CARD_VALUE = Card.Rank.entries.size.toDouble()

class Flush : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        val flush = hand.cards.map { it.suit }.distinct().size == 1
        return if (flush) {
            HandRanking(
                hand = hand,
                category = FLUSH,
                description = "${hand.highestRank().single}-high flush",
                rank = computeValue(hand)
            )
        } else {
            null
        }
    }

    private fun computeValue(hand: PokerHand): Int {
        return hand.cards.map { it.value }
                .sortedDescending()
                .mapIndexed { index, rank ->
                    rank * MAX_CARD_VALUE
                            .pow(4 - index.toDouble())
                            .toInt()
                }
                .sum()
    }

}
