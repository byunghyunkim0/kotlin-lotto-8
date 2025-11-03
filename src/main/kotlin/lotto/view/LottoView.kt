package lotto.view

import camp.nextstep.edu.missionutils.Console.readLine
import lotto.domain.Lotto
import lotto.domain.LottoRank
import lotto.domain.LottoResult

class LottoView {

    fun getLottoInput(): String {
        return readLine().trim()
    }

    fun printGuidanceMessage(guidanceMessage: GuidanceMessage) {
        println(guidanceMessage.message)
    }

    fun printMyLottoNumbers(lottoNumbers: List<Lotto>) {
        println("${lottoNumbers.size}개를 구매했습니다.")
        lottoNumbers.forEach { println(it.toString()) }
    }

    fun printMyWinningLotto(lottoResult: LottoResult) {
        printGuidanceMessage(GuidanceMessage.Statistic)
        LottoRank.entries.forEach {
            val count = lottoResult.getCount(it)
            println(it.description(count))
        }
    }

    fun printMyRateReturn(lottoResult: LottoResult) {
        println("총 수익률은 ${lottoResult.rateReturn()}%입니다.")
    }
}