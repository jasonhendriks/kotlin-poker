package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.computeHandRankValue
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class HighCard : HandRankingExaminer {

    override fun test(hand: PokerHand): HandRanking {
        val highestRank = hand.highestRank()
        return HandRanking(
            hand = hand,
            category = HandRankingCategory.HIGH_CARD,
            description = "high card, ${highestRank.single}",
            rank = computeHandRankValue(highestRank)
        )
    }

}
