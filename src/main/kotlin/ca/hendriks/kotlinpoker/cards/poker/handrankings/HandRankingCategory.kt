package ca.hendriks.kotlinpoker.cards.poker.handrankings

enum class HandRankingCategory(val predicate: HandRankingExaminer) {
    STRAIGHT_FLUSH(StraightFlush()),
    FOUR_OF_A_KIND(FourOfAKind()),
    FULL_HOUSE(FullHouse()),
    FLUSH(Flush()),
    STRAIGHT(Straight()),
    THREE_OF_A_KIND(ThreeOfAKind()),
    TWO_PAIR(TwoPair()),
    ONE_PAIR(OnePair()),
    HIGH_CARD(HighCard())
}
