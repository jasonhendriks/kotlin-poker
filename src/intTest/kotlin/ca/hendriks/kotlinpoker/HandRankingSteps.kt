package ca.hendriks.kotlinpoker

import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import ca.hendriks.kotlinpoker.cards.poker.handrankings.HandRanking
import ca.hendriks.kotlinpoker.cards.poker.handrankings.HandRankings
import io.cucumber.java8.En
import org.junit.jupiter.api.Assertions.assertEquals

class HandRankingSteps : En {

    private lateinit var hand: PokerHand
    private lateinit var bestRanking: HandRanking

    init {

        Given(
            "a hand with cards {string}"
        ) { string: String ->
            hand = PokerHand.fromShorthand(string)
        }
        When(
            "the hand is evaluated"
        ) {
            val allHandRankings = HandRankings.findAll(hand)
            bestRanking = allHandRankings.findHighest()
            println("Discovered hand-rankings: ${allHandRankings.rankings}")
        }
        Then(
            "the hand-ranking with the highest value should be {string}"
        ) { expected: String ->
            assertEquals(expected, bestRanking.description)
        }

    }
}
