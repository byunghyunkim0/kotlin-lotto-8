package lotto.domain

class WinningLotto(
    private val winningNumbers: List<Int>,
    private val bonusNumber: Int
) {
    init {
        require(winningNumbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(winningNumbers.distinct().size == 6) { "[ERROR] 로또 번호는 6개의 중복되지 않는 숫자여야 합니다." }
        winningNumbers.forEach { require(it in 1..45) { "[ERROR] 로또 번호는 1~45 사이의 숫자여야 합니다." } }
        require(!winningNumbers.contains(bonusNumber)) { "[ERROR] 로또 보너스 번호는 로또 번호와 중복되지 않는 숫자여야 합니다." }
        require(bonusNumber in 1..45) { "[ERROR] 로또 보너스 번호는 1~45 사이의 숫자여야 합니다." }
    }

    fun calRank(lotto: Lotto): LottoRank {
        val matchCount = lotto.getNumbers().count { winningNumbers.contains(it) }
        val matchBonus = lotto.getNumbers().contains(bonusNumber)

        return LottoRank.of(matchCount, matchBonus)
    }
}