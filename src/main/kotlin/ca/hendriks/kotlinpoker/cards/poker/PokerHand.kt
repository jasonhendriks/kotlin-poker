package ca.hendriks.kotlinpoker.cards.poker

import ca.hendriks.kotlinpoker.cards.Card
import ca.hendriks.kotlinpoker.cards.Hand
import ca.hendriks.kotlinpoker.cards.RankTotals

class PokerHand(cards: Collection<Card>) : Hand(cards) {
    init {
        require(cards.size == 5) { "A poker hand must contain exactly 5 cards." }
    }

    companion object

    fun highestRank() = cards.maxOf { it.rank }
    fun mapRanksByTotals() = RankTotals(cards)
    fun cardsAreInSequence() : Boolean { return cards.map { it.value }
                .sorted()
                .zipWithNext()
                .all { (a,b) -> b == a + 1 }
    }

    fun findKickersExcluding(rankToExclude: Card.Rank): List<Card> {
        return cards
            .filter { it.rank != rankToExclude }
            .sortedByDescending { it.value }
    }

}
