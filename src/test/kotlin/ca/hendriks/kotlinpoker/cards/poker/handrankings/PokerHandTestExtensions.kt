package ca.hendriks.kotlinpoker.cards.poker.handrankings

import ca.hendriks.kotlinpoker.cards.Card
import ca.hendriks.kotlinpoker.cards.poker.PokerHand

fun PokerHand.Companion.fromShorthand(shorthand: String): PokerHand {
    val cards = shorthand
            .split(" ")
            .map { Card.fromShorthand(it) }
    return PokerHand(cards)
}
