package lotto.controller

import lotto.domain.Lotto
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

    private fun createLottoNumbers(): List<Lotto> {
        while (true) {
            try {
                lottoView.printGuidanceMessage(GuidanceMessage.LottoAmount)
                val input = lottoView.getLottoInput()
                val amount = InputValidator.parseAmountInput(input)
                return lottoService.buyLotto(amount)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun createWinningNumbers(): Lotto {
        while (true) {
            try {
                lottoView.printGuidanceMessage(GuidanceMessage.WinningLottoNumbers)
                val input = lottoView.getLottoInput()
                val winningLotto = InputValidator.parseNumbersInput(input)
                return Lotto(winningLotto)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun bonusNumberInput(): Int {
        while (true) {
            try {
                lottoView.printGuidanceMessage(GuidanceMessage.BonusLottoNumber)
                val bonusNumber = lottoView.getLottoInput()
                return InputValidator.parseNumberInput(bonusNumber)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}