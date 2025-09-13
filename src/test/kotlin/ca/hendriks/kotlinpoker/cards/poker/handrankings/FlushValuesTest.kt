package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.assertions.assertSoftly
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.shouldBe

class FlushValuesTest : BehaviorSpec({

    /**
     * Each flush is ranked first by the rank of its highest-ranking card,
     * then by the rank of its second highest-ranking card,
     * then by the rank of its third highest-ranking card,
     * then by the rank of its fourth highest-ranking card,
     * and finally by the rank of its lowest-ranking card.
     */
    Given("a set of poker hands that are all flushes") {
        val handA = PokerHand.fromShorthand("K♦ J♦ 9♦ 6♦ 4♦")
        val handB = PokerHand.fromShorthand("Q♣ J♣ 7♣ 6♣ 5♣")
        val handC = PokerHand.fromShorthand("J♥ 10♥ 9♥ 4♥ 2♥")
        val handD = PokerHand.fromShorthand("J♠ 10♠ 8♠ 6♠ 3♠")
        val handE = PokerHand.fromShorthand("J♥ 10♥ 8♥ 4♥ 3♥")
        val handF = PokerHand.fromShorthand("J♣ 10♣ 8♣ 4♣ 2♣")

        When("the hands are evaluated") {
            val flushA = Flush().test(handA)
            val flushB = Flush().test(handB)
            val flushC = Flush().test(handC)
            val flushD = Flush().test(handD)
            val flushE = Flush().test(handE)
            val flushF = Flush().test(handF)

            Then("all hands should be valued in an expected order") {
                assertSoftly {
                    flushA!!.rank shouldBeGreaterThan (flushB!!.rank)
                    flushB.rank shouldBeGreaterThan (flushC!!.rank)
                    flushC.rank shouldBeGreaterThan (flushD!!.rank)
                    flushD.rank shouldBeGreaterThan (flushE!!.rank)
                    flushE.rank shouldBeGreaterThan (flushF!!.rank)
                }
            }
        }
    }

})
