package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.assertions.assertSoftly
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.shouldBe

class TwoPairRankingTest : BehaviorSpec({

    /**
     * Each full house is ranked first by the rank of its triplet,
     * and then by the rank of its pair.
     */
    Given("a set of poker hands that are all flushes") {
        val handA = PokerHand.fromShorthand("10♦ 10♠ 2♠ 2♣ K♣")
        val handB = PokerHand.fromShorthand("5♣ 5♠ 4♦ 4♥ 10♥")
        val handC = PokerHand.fromShorthand("5♣ 5♠ 3♣ 3♦ Q♠")
        val handD = PokerHand.fromShorthand("5♣ 5♠ 3♣ 3♦ J♠")

        When("the hands are evaluated") {
            val rankingA = TwoPair().test(handA)
            val rankingB = TwoPair().test(handB)
            val rankingC = TwoPair().test(handC)
            val rankingD = TwoPair().test(handD)

            Then("all hands should be valued in an expected order") {
                assertSoftly {
                    rankingA!!.rank shouldBeGreaterThan (rankingB!!.rank)
                    rankingB.rank shouldBeGreaterThan (rankingC!!.rank)
                    rankingC.rank shouldBeGreaterThan (rankingD!!.rank)
                }
            }
        }
    }

})
