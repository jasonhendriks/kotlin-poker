package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand

class HandRankings(input: Collection<HandRanking>) {

    val rankings: Collection<HandRanking>

    init {
        rankings = input
            .sortedWith(
                compareBy<HandRanking> { it.category.ordinal }
                .thenByDescending { it.rank }
            )
    }

    companion object {

        fun findAll(hand: PokerHand): HandRankings {
            val evaluated = HandRankingCategory.entries
                    .mapNotNull { it.predicate.test(hand) }
                    .toSet()
            return HandRankings(evaluated)
        }

        fun findBest(hand: PokerHand): HandRanking {
            return findAll(hand).findHighest()
        }

    }

    fun findHighest(): HandRanking {
        return rankings.first()
    }

}
