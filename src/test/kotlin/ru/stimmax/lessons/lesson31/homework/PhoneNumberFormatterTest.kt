package ru.stimmax.lessons.lesson31.homework

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.params.provider.ValueSource
import java.util.stream.Stream

class PhoneNumberFormatterTest {
    private val formatter = PhoneNumberFormatter()

    companion object {
        @JvmStatic
        fun provideValidPhoneNumbers(): Stream<Arguments> = Stream.of(
            Arguments.of("8 (922) 941-11-11", "+7 (922) 941-11-11"),
            Arguments.of("79229411111", "+7 (922) 941-11-11"),
            Arguments.of("+7 922 941 11 11", "+7 (922) 941-11-11"),
            Arguments.of("9229411111", "+7 (922) 941-11-11"),
            Arguments.of("abc +7 922 941 11 11", "+7 (922) 941-11-11"),
            Arguments.of("8-922-941-11-11", "+7 (922) 941-11-11"),
            Arguments.of("7(922)9411111", "+7 (922) 941-11-11"),
            Arguments.of("(922) 941-11-11", "+7 (922) 941-11-11"),
            Arguments.of("922 941 11 11", "+7 (922) 941-11-11"),
            Arguments.of("+7-922-941-11-11", "+7 (922) 941-11-11")
        )

        @JvmStatic
        fun provideInvalidPhoneNumbers(): Stream<Arguments> = Stream.of(
            Arguments.of("12345"),
            Arguments.of(""),
            Arguments.of("922941111"),
            Arguments.of("792294111111"),
            Arguments.of("892294111111"),
            Arguments.of("123456789012"),
            Arguments.of("19229411111"),
            Arguments.of("09229411111"),
            Arguments.of("+1 (922) 941-11-11"),
            Arguments.of("+44 922 941 11 11"),
            Arguments.of("9 (922) 941-11-11"),
            Arguments.of("not a phone number"),
            Arguments.of("abc"),
            Arguments.of("##########")
        )

        @JvmStatic
        fun provideEdgeCases(): Stream<Arguments> = Stream.of(
            Arguments.of("+8 922 941 11 11", "+7 (922) 941-11-11"),
            Arguments.of("89229411111", "+7 (922) 941-11-11")
        )
    }

    @ParameterizedTest
    @MethodSource("provideValidPhoneNumbers")
    fun formatValidPhoneNumbers(input: String, expected: String) {
        val result = formatter.formatPhoneNumber(input)
        assertEquals(expected, result)
    }

    @ParameterizedTest
    @MethodSource("provideInvalidPhoneNumbers")
    fun throwIllegalArgumentExceptionForInvalidPhoneNumbers(input: String) {
        assertThrows(IllegalArgumentException::class.java) {
            formatter.formatPhoneNumber(input)
        }
    }

    @ParameterizedTest
    @MethodSource("provideEdgeCases")
    fun formatEdgeCases(input: String, expected: String) {
        val result = formatter.formatPhoneNumber(input)
        assertEquals(expected, result)
    }

    @ParameterizedTest
    @ValueSource(strings = ["9229411111", "79229411111", "89229411111"])
    fun notThrowExceptionForValidNumberLengths(input: String) {
        assertDoesNotThrow {
            formatter.formatPhoneNumber(input)
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["123", "1234567890123", "123456789"])
    fun throwExceptionForWrongLengths(input: String) {
        assertThrows(IllegalArgumentException::class.java) {
            formatter.formatPhoneNumber(input)
        }
    }

    @ParameterizedTest
    @CsvSource(
        "'8 (922) 941-11-11', '+7 (922) 941-11-11'",
        "'79229411111', '+7 (922) 941-11-11'",
        "'+7 922 941 11 11', '+7 (922) 941-11-11'",
        "'9229411111', '+7 (922) 941-11-11'",
        "'abc +7 922 941 11 11', '+7 (922) 941-11-11'",
        "'8-922-941-11-11', '+7 (922) 941-11-11'",
        "'7(922)9411111', '+7 (922) 941-11-11'"
    )
    fun csvSourceTestForValidNumbers(input: String, expected: String) {
        val result = formatter.formatPhoneNumber(input)
        assertEquals(expected, result)
    }
}