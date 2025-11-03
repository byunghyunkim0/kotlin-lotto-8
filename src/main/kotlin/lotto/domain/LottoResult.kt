package lotto.domain

class LottoResult(
    private val ranks: Map<LottoRank, Int>
) {

    fun getCount(rank: LottoRank): Int {
        return ranks[rank] ?: 0
    }
}