package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class TwoPair : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        val mapRanksByTotals = hand.mapRanksByTotals()
        val pairs = mapRanksByTotals.findRanksHavingTotal(2)
        return if(pairs.size == 2) {
            val kicker = mapRanksByTotals.findFirstRankHavingTotal(1)
            HandRanking(
                hand = hand,
                category = HandRankingCategory.TWO_PAIR,
                description = "two pair, ${pairs[0].plural} over ${pairs[1].plural}",
                rank = computeHandRankValue(kicker!!, pairs[1], pairs[0])
            )
        } else {
            null
        }
    }

}
