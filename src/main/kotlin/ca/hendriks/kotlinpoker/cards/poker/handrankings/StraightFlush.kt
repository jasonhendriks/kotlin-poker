package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class StraightFlush : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        return if (isStraightFlush(hand)) {
            createHandRanking(hand)
        } else {
            null
        }
    }

    private fun isStraightFlush(hand: PokerHand): Boolean {
        val sameSuit = hand.cards
                .map { it.suit }
                .distinct().size == 1
        val sequentialRank = hand.cardsAreInSequence()
        return sameSuit && sequentialRank
    }

    private fun createHandRanking(hand: PokerHand): HandRanking {
        val highestCardRank = hand.highestRank()
        return HandRanking(
            hand = hand,
            category = HandRankingCategory.STRAIGHT_FLUSH,
            description = "${highestCardRank.single}-high straight flush",
            rank = computeHandRankValue(highestCardRank)
        )
    }

}
