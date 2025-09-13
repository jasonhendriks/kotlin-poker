package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.Card
import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.core.spec.style.BehaviorSpec
import kotlin.test.assertTrue

class StraightFlushTest : BehaviorSpec({

    Given("a hand of all hearts with a sequence of ranks") {
        val hand = PokerHand(
            listOf(
                Card(Card.Rank.TEN, Card.Suit.HEARTS),
                Card(Card.Rank.JACK, Card.Suit.HEARTS),
                Card(Card.Rank.QUEEN, Card.Suit.HEARTS),
                Card(Card.Rank.KING, Card.Suit.HEARTS),
                Card(Card.Rank.ACE, Card.Suit.HEARTS)
            )
        )

        When("the hand is evaluated") {
            val straightFlush = StraightFlush()
            val result = straightFlush.test(hand)

            Then("The hand should be identified as a valid straight flush") {
                assertTrue { result != null }
            }
        }

    }

    Given("a hand of mixed suits with a sequence of ranks") {
        val hand = PokerHand(
            listOf(
                Card(Card.Rank.TEN, Card.Suit.HEARTS),
                Card(Card.Rank.JACK, Card.Suit.HEARTS),
                Card(Card.Rank.QUEEN, Card.Suit.HEARTS),
                Card(Card.Rank.KING, Card.Suit.HEARTS),
                Card(Card.Rank.ACE, Card.Suit.CLUBS)
            )
        )

        When("the hand is evaluated") {
            val straightFlush = StraightFlush()
            val result = straightFlush.test(hand)

            Then("The hand should not be identified as a valid straight flush") {
                assertTrue { result == null }
            }
        }

    }

    Given("a hand of one suite with non-sequential ranks") {
        val hand = PokerHand(
            listOf(
                Card(Card.Rank.TEN, Card.Suit.HEARTS),
                Card(Card.Rank.JACK, Card.Suit.HEARTS),
                Card(Card.Rank.QUEEN, Card.Suit.HEARTS),
                Card(Card.Rank.KING, Card.Suit.HEARTS),
                Card(Card.Rank.TWO, Card.Suit.HEARTS)
            )
        )

        When("the hand is evaluated") {
            val straightFlush = StraightFlush()
            val result = straightFlush.test(hand)

            Then("The hand should not be identified as a valid straight flush") {
                assertTrue { result == null }
            }
        }

    }

})
