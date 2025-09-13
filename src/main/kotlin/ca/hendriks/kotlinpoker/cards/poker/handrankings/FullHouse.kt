package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class FullHouse : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        val ranksByTotals = hand.mapRanksByTotals()
        val threeOfAKindRank = ranksByTotals.findATriplet()
        val pairRank = ranksByTotals.pair()

        return if (threeOfAKindRank != null && pairRank != null) {
            HandRanking(
                hand = hand,
                category = HandRankingCategory.FULL_HOUSE,
                description = "full house, ${threeOfAKindRank.plural} over ${pairRank.plural}",
                rank = computeHandRankValue(pairRank, threeOfAKindRank)
            )
        } else {
            null
        }
    }

}
