package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class ThreeOfAKind : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        val threeOfAKind = hand.mapRanksByTotals().findATriplet()
        return if(threeOfAKind != null) {
            val kickers = hand.findKickersExcluding(threeOfAKind).map { it.rank }
            return HandRanking(
                hand = hand,
                category = HandRankingCategory.THREE_OF_A_KIND,
                description = "trip ${threeOfAKind.plural}",
                rank = computeHandRankValue(kickers[1], kickers[0], threeOfAKind)
            )
        } else {
            null
        }
    }

}
