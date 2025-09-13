package ca.hendriks.kotlinpoker.cards

class RankTotals(cards: Collection<Card>) {

    private val totals: Map<Card.Rank, Int>

    init {
        totals = cards.groupingBy { it.rank }.eachCount()
    }

    fun findRanksHavingTotal(count: Int): List<Card.Rank> {
        return totals.filter { it.value == count }.keys.sortedDescending()
    }

    fun findFirstRankHavingTotal(count: Int): Card.Rank? {
        return findRanksHavingTotal(count).firstOrNull()
    }

    fun pair() = findFirstRankHavingTotal(2)
    fun findATriplet() = findFirstRankHavingTotal(3)

}
