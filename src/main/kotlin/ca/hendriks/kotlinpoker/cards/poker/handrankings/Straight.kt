package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class Straight : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        return if (hand.cardsAreInSequence()) {
            val highestRank = hand.highestRank()
            HandRanking(
                hand = hand,
                category = HandRankingCategory.STRAIGHT,
                description = "${highestRank.single}-high straight",
                rank = computeHandRankValue(highestRank)
            )
        } else {
            null
        }
    }

}
