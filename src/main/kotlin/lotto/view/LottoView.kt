package lotto.view

import camp.nextstep.edu.missionutils.Console.readLine
import lotto.domain.Lotto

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
}