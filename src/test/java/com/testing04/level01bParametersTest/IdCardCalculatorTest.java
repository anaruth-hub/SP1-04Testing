package com.testing04.level01bParametersTest;


import com.testing04.level01bParameters.IdCardCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class IdCardCalculatorTest {

private final IdCardCalculator calculator = new IdCardCalculator();

@ParameterizedTest
    @CsvSource({
            "0, T", "1, R", "2, W", "3, A", "4, G", "5, M", "6, Y", "7, F", "8, P", "9, D"

    })

    void calculationLetter_shouldReturnExpectedLetter(int idCardNumber, char expectedLetter) {
    assertThat(calculator.calculationLetter(idCardNumber)).isEqualTo(expectedLetter);

    }

    @Test
    void calculationLetter_shouldThrowExceptionForInvalidNumbers() {
    assertThatThrownBy(() -> calculator.calculationLetter(-1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid Id card number");

    assertThatThrownBy(() -> calculator.calculationLetter(100_000_000))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid Id Card number");
    }
}
