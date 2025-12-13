package com.testing04.level01bParameters;

public class IdCardCalculator {

    private static final  String LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

    public char calculationLetter(int idCardNumber) {
        validateIdCardNumber(idCardNumber);
        int index = idCardNumber % 23;
        return LETTERS.charAt(index);
    }

    private void validateIdCardNumber(int idCardNumber) {
        if (idCardNumber < 0 || idCardNumber > 99_999_999) {
            throw new IllegalArgumentException("Invalid Id Card number: " + idCardNumber);
        }
    }
}
