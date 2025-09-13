package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.Card
import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.assertions.assertSoftly
import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withData
import io.kotest.matchers.collections.shouldNotBeEmpty
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.types.shouldBeSameInstanceAs
import kotlin.math.pow

class FlushIdentificationTest : FunSpec({

    context("every hand is a flush") {
        withData(
            nameFn = { "all ${it[0].suit.name}" },
            createHandOfAll(Card.Suit.HEARTS),
            createHandOfAll(Card.Suit.CLUBS),
            createHandOfAll(Card.Suit.DIAMONDS),
            createHandOfAll(Card.Suit.SPADES)
        ) {
            val hand = PokerHand(it)
            val actualHandRanking = Flush().test(hand)
            assertSoftly {
                actualHandRanking shouldNotBe null
                actualHandRanking!!.hand shouldBeSameInstanceAs hand
                actualHandRanking.hand.cards shouldBeSameInstanceAs it
                actualHandRanking.hand.cards.shouldNotBeEmpty()
                actualHandRanking.rank shouldBe (
                        11 * 13.0.pow(4).toInt() +
                                9 * 13.0.pow(3).toInt() +
                                5 * 13.0.pow(2).toInt() +
                                3 * 13.0.pow(1).toInt() +
                                0 * 13.0.pow(0).toInt())
                actualHandRanking.description shouldBe "king-high flush"
            }
        }
    }

})

private fun createHandOfAll(suit: Card.Suit): List<Card> {
    return listOf(
        Card(Card.Rank.TWO, suit),
        Card(Card.Rank.FIVE, suit),
        Card(Card.Rank.SEVEN, suit),
        Card(Card.Rank.JACK, suit),
        Card(Card.Rank.KING, suit),
    )
}
