package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.assertions.assertSoftly
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.shouldBe

class OnePairRankingTest : BehaviorSpec({

    /**
     * Each full house is ranked first by the rank of its triplet,
     * and then by the rank of its pair.
     */
    Given("a set of poker hands that are all flushes") {
        val handA = PokerHand.fromShorthand("9♣ 9♦ Q♠ J♥ 5♥")
        val handB = PokerHand.fromShorthand("6♦ 6♥ K♠ 7♥ 4♣")
        val handC = PokerHand.fromShorthand("6♦ 6♥ Q♥ J♠ 2♣")
        val handD = PokerHand.fromShorthand("3♦ 3♥ 2♠ 4♣ 5♦")
        val handE = PokerHand.fromShorthand("A♦ K♥ Q♦ 2♥ 2♠")

        When("the hands are evaluated") {
            val flushA = OnePair().test(handA)
            val flushB = OnePair().test(handB)
            val flushC = OnePair().test(handC)
            val flushD = OnePair().test(handD)
            val flushE = OnePair().test(handE)

            Then("all hands should be valued in an expected order") {
                assertSoftly {
                    flushA!!.rank shouldBeGreaterThan (flushB!!.rank)
                    flushB.rank shouldBeGreaterThan (flushC!!.rank)
                    flushC.rank shouldBeGreaterThan (flushD!!.rank)
                    flushD.rank shouldBeGreaterThan (flushE!!.rank)
                }
            }
        }
    }

})
