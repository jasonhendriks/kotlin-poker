package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.poker.PokerHand
import io.kotest.assertions.assertSoftly
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.shouldBe

class FullHouseRankingTest : BehaviorSpec({

    /**
     * Each full house is ranked first by the rank of its triplet,
     * and then by the rank of its pair.
     */
    Given("a set of poker hands that are all full houses") {
        val handA = PokerHand.fromShorthand("8♠ 8♦ 8♥ 7♦ 7♣")
        val handB = PokerHand.fromShorthand("4♦ 4♠ 4♣ 9♦ 9♣")
        val handC = PokerHand.fromShorthand("4♦ 4♠ 4♣ 5♣ 5♦")

        When("the hands are evaluated") {
            val rankingA = FullHouse().test(handA)
            val rankingB = FullHouse().test(handB)
            val rankingC = FullHouse().test(handC)

            Then("all hands should be valued in an expected order") {
                assertSoftly {
                    rankingA!!.rank shouldBeGreaterThan (rankingB!!.rank)
                    rankingB.rank shouldBeGreaterThan (rankingC!!.rank)
                }
            }
        }
    }

})
