package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class OnePair : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking? {
        val pairRank = hand.mapRanksByTotals().pair()
        return if (pairRank != null) {
            val kickers = hand.findKickersExcluding(pairRank).map { it.rank }
            HandRanking(
                hand = hand,
                category = HandRankingCategory.ONE_PAIR,
                description = "pair of ${pairRank.plural}",
                rank = computeHandRankValue(kickers[2], kickers[1], kickers[0], pairRank)
            )
        } else {
            null
        }
    }

}
