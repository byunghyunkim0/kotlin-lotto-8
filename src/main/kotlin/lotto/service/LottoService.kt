package lotto.service

import camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange
import lotto.domain.Lotto
import lotto.domain.LottoResult
import lotto.domain.WinningLotto

class LottoService {

    fun buyLotto(amount: Int): List<Lotto> {
        val count = amount / 1000
        return List(count) { Lotto(pickUniqueNumbersInRange(1, 45, 6)) }
    }

    fun calLottoNumbers(lotto: List<Lotto>, winningLotto: WinningLotto): LottoResult {
        val resultMap = lotto
            .map { winningLotto.calRank(it) }
            .groupingBy { it }
            .eachCount()
        return LottoResult(resultMap, lotto.size)
    }
}