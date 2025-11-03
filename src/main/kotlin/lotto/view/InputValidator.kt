package lotto.view

class InputValidator {

    fun parseNumberInput(input: String): Int {
        if (input.isEmpty()) throw IllegalArgumentException("[ERROR] 값을 입력해 주세요.")
        return input.toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.")
    }

    fun parseNumbersInput(input: String): List<Int> {
        if (input.isEmpty()) throw IllegalArgumentException("[ERROR] 값을 입력해 주세요.")
        return input.split(",")
            .map { it.trim().toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.") }
    }
}