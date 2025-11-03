package lotto.service

import camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange
import lotto.domain.Lotto

class LottoService {

    fun buyLotto(amount: Int): List<Lotto> {
        val count = amount / 1000
        return List(count) { Lotto(pickUniqueNumbersInRange(1, 45, 6)) }
    }
}