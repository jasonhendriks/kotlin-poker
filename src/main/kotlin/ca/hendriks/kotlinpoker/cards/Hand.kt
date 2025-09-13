package ca.hendriks.kotlinpoker.cards

open class Hand(val cards: Collection<Card>) {

    init {
        require(cards.distinct().size == cards.size) { "A hand cannot contain duplicate cards." }
    }

}
