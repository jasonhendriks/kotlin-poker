package ca.hendriks.kotlinpoker.cards

private val MAX_CARD_VALUE = Card.Rank.entries.size

private val FOURTH_WEIGHT = MAX_CARD_VALUE * MAX_CARD_VALUE * MAX_CARD_VALUE
private val THIRD_WEIGHT = MAX_CARD_VALUE * MAX_CARD_VALUE
private val SECOND_WEIGHT = MAX_CARD_VALUE

fun computeHandRankValue(
    first: Card.Rank = Card.Rank.TWO,
    second: Card.Rank = Card.Rank.TWO,
    third: Card.Rank = Card.Rank.TWO,
    fourth: Card.Rank = Card.Rank.TWO)
        =
    first.ordinal +
    second.ordinal * SECOND_WEIGHT +
    third.ordinal * THIRD_WEIGHT +
    fourth.ordinal * FOURTH_WEIGHT
