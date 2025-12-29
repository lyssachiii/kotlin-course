package ru.stimmax.lessons.lesson31.homework

class PhoneNumberFormatter {
    fun formatPhoneNumber(input: String): String {
        var digitsOnly = input.replace("\\D".toRegex(), "")

        when (digitsOnly.length) {
            10 -> {}
            11 -> {
                val firstDigit = digitsOnly[0]
                if (firstDigit != '7' && firstDigit != '8') {
                    throw IllegalArgumentException("Номер должен начинаться с 7 или 8, если содержит 11 цифр")
                }
                digitsOnly = digitsOnly.substring(1)
            }
            else -> {
                throw IllegalArgumentException("Номер должен содержать 10 или 11 цифр")
            }
        }

        val areaCode = digitsOnly.substring(0, 3)
        val firstPart = digitsOnly.substring(3, 6)
        val secondPart = digitsOnly.substring(6, 8)
        val thirdPart = digitsOnly.substring(8)

        return "+7 ($areaCode) $firstPart-$secondPart-$thirdPart"
    }
}