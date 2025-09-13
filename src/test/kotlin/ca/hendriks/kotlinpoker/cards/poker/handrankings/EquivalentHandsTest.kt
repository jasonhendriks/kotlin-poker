package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withData
import io.kotest.matchers.shouldBe

class EquivalentHandsTest : FunSpec({

    context("each pair of hands should have equivalent rankin") {
        withData(
            nameFn = { it.name },
            AlgoWithTwoHands("Pair", ::OnePair, "8♠ 8♦ 10♥ 6♣ 5♠", "8♥ 8♣ 10♣ 6♠ 5♣"),
            AlgoWithTwoHands("Two Pair", ::TwoPair, "K♦ K♠ 7♦ 7♥ 8♥", "K♣ K♠ 7♣ 7♥ 8♣"),
            AlgoWithTwoHands("Three of a Kind", ::ThreeOfAKind, "9♠ 9♥ 9♦ 10♦ 8♥", "9♣ 9♠ 9♥ 10♦ 8♦"),
            AlgoWithTwoHands("Straight", ::Straight, "9♣ 8♣ 7♣ 6♦ 5♦", "9♠ 8♠ 7♠ 6♥ 5♥"),
            AlgoWithTwoHands("Flush", ::Flush, "10♦ 8♦ 7♦ 6♦ 5♦", "10♠ 8♠ 7♠ 6♠ 5♠"),
            AlgoWithTwoHands("Full house", ::FullHouse, "K♣ K♠ K♦ J♣ J♠", "K♣ K♥ K♦ J♣ J♥"),
            AlgoWithTwoHands("Four of a Kind", ::FourOfAKind, "4♣ 4♠ 4♦ 4♥ 9♣", "4♣ 4♠ 4♦ 4♥ 9♦"),
            AlgoWithTwoHands("Straight Flush", ::StraightFlush, "7♦ 6♦ 5♦ 4♦ 3♦", "7♠ 6♠ 5♠ 4♠ 3♠")
        ) { (_, algorithmSupplier, hand1, hand2) ->
            val handRankingAlgorithm = algorithmSupplier()
            val test1 = handRankingAlgorithm.test(PokerHand.fromShorthand(hand1))!!
            val test2 = handRankingAlgorithm.test(PokerHand.fromShorthand(hand2))!!
            test1.rank shouldBe (test2.rank)
        }
    }
})

private data class AlgoWithTwoHands(
    val name: String,
    val constructor: () -> HandRankingExaminer,
    val hand1: String,
    val hand2: String)
