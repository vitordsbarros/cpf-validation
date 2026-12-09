package com.study.cpf_validation.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@AllArgsConstructor
public class Cpf {
    public boolean isValid(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return false;
        }

        for(int i = 0; i < cpf.length(); i++) {
            if(cpf.charAt(i) < '0' || cpf.charAt(i) > '9') {
                return false;
            }
        }

        boolean allDigitEqual = true;

        for(int i = 1; i < cpf.length(); i++) {
            if(cpf.charAt(i) != cpf.charAt(0)) {
                allDigitEqual = false;
                break;
            }
        }

        if(allDigitEqual) {
            return false;
        }

        int firstDigit = calculateDigit(cpf, 9);
        int secondDigit = calculateDigit(cpf, 10);

        return firstDigit == cpf.charAt(9) - '0'
                && secondDigit == cpf.charAt(10) - '0';
    }

    private int calculateDigit(String cpf, int length) {
        int sum = 0;
        int weight = length + 1;

        for(int i = 0; i < length; i++) {

            int digit = cpf.charAt(i) - '0';

            sum += digit * weight;
            weight--;
        }

        int remainder = sum % 11;

        if (remainder < 2) {
            return 0;
        }

        return 11 - remainder;
    }
}
