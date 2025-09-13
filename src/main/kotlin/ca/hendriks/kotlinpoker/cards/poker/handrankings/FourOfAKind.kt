package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import ca.hendriks.kotlinpoker.cards.poker.handrankings.HandRankingCategory.FOUR_OF_A_KIND

class FourOfAKind : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        val ranksByTotal = hand.mapRanksByTotals()
        val fourOfAKindRank = ranksByTotal.findFirstRankHavingTotal(4)

        return if (fourOfAKindRank != null) {
            val kicker = ranksByTotal.findFirstRankHavingTotal(1)!!
            HandRanking(
                hand = hand,
                category = FOUR_OF_A_KIND,
                description = "four of a kind, ${fourOfAKindRank.plural}",
                rank = computeHandRankValue(kicker, fourOfAKindRank)
            )
        } else {
            null
        }
    }

}
