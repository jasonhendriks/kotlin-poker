package ca.hendriks.kotlinpoker.cards

data class Card(val rank: Rank, val suit: Suit) {

    val value : Int = rank.ordinal

    companion object {

        fun fromShorthand(shorthand: String): Card {
            val rank = when (shorthand.substring(0, shorthand.length - 1).uppercase()) {
                "2" -> Rank.TWO
                "3" -> Rank.THREE
                "4" -> Rank.FOUR
                "5" -> Rank.FIVE
                "6" -> Rank.SIX
                "7" -> Rank.SEVEN
                "8" -> Rank.EIGHT
                "9" -> Rank.NINE
                "T", "10" -> Rank.TEN
                "J" -> Rank.JACK
                "Q" -> Rank.QUEEN
                "K" -> Rank.KING
                "A" -> Rank.ACE
                else -> throw IllegalArgumentException("Invalid rank in shorthand: $shorthand")
            }
            val suit = when (shorthand.last().uppercase()) {
                "H", "♥" -> Suit.HEARTS
                "D", "♦" -> Suit.DIAMONDS
                "C", "♣" -> Suit.CLUBS
                "S", "♠" -> Suit.SPADES
                else -> throw IllegalArgumentException("Invalid suit in shorthand: $shorthand")
            }
            return Card(rank, suit)
        }
    }

    enum class Suit {
        HEARTS, DIAMONDS, CLUBS, SPADES
    }

    enum class Rank(val single: String, val plural: String) {
        TWO("two", "twos"),
        THREE("three", "threes"),
        FOUR("four", "Fours"),
        FIVE("five", "fives"),
        SIX("six", "sixes"),
        SEVEN("seven", "sevens"),
        EIGHT("eight", "eights"),
        NINE("nine", "nines"),
        TEN("ten", "tens"),
        JACK("jack", "jacks"),
        QUEEN("queen", "queens"),
        KING("king", "kings"),
        ACE("ace", "aces")
    }

    override fun toString() = toShorthand()

    fun toShorthand(): String {
        val rankShorthand = when (rank) {
            Rank.TWO -> "2"
            Rank.THREE -> "3"
            Rank.FOUR -> "4"
            Rank.FIVE -> "5"
            Rank.SIX -> "6"
            Rank.SEVEN -> "7"
            Rank.EIGHT -> "8"
            Rank.NINE -> "9"
            Rank.TEN -> "T"
            Rank.JACK -> "J"
            Rank.QUEEN -> "Q"
            Rank.KING -> "K"
            Rank.ACE -> "A"
        }
        val suitShorthand = when (suit) {
            Suit.HEARTS -> "♥"
            Suit.DIAMONDS -> "♦"
            Suit.CLUBS -> "♣"
            Suit.SPADES -> "♠"
        }
        return rankShorthand + suitShorthand
    }

}
