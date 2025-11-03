package lotto.controller

import lotto.service.LottoService
import lotto.view.GuidanceMessage
import lotto.view.InputValidator
import lotto.view.LottoView

class LottoController(
    private val lottoView: LottoView,
    private val lottoService: LottoService
) {
    fun run() {

    }

    private fun amountInput(): Int {
        while (true) {
            try {
                lottoView.printGuidanceMessage(GuidanceMessage.LottoAmount)
                val amount = lottoView.getLottoInput()
                return InputValidator.parseAmountInput(amount)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}