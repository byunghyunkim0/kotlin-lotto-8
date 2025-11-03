package lotto.domain

enum class LottoRank(
    val matchCount: Int,
    val prize: Long,
    val bonus: Boolean = false
) {
    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000),
    FOURTH(4, 50_000),
    FIFTH(3, 5_000),
    DEFAULT(0, 0);

    companion object {
        fun of(match: Int, matchBonus: Boolean): LottoRank {
            return when (match) {
                6 -> FIRST
                5 if matchBonus -> SECOND
                5 -> THIRD
                4 -> FOURTH
                3 -> FIFTH
                else -> DEFAULT
            }
        }
    }
}