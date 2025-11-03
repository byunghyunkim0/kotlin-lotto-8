package lotto.domain

class LottoResult(
    private val ranks: Map<LottoRank, Int>
) {

    fun getCount(rank: LottoRank): Int {
        return ranks[rank] ?: 0
    }

    fun totalPrize(): Long {
        return ranks.entries.sumOf { (rank, count) -> rank.prize * count }
    }

    fun rateReturn(amount: Int): Double {
        return (totalPrize().toDouble() / amount) * 100
    }
}