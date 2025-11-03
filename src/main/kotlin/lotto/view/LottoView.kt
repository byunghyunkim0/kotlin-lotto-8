package lotto.view

import camp.nextstep.edu.missionutils.Console.readLine

class LottoView {

    fun getLottoInput(): String {
        return readLine().trim()
    }

    fun printGuidanceMessage(guidanceMessage: GuidanceMessage) {
        println(guidanceMessage.message)
    }
}