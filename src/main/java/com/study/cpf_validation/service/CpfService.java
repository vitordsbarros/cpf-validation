package com.study.cpf_validation.service;

import com.study.cpf_validation.model.Cpf;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CpfService {
    private final Cpf cpf;

    public boolean validate(String cpf) {
        return this.cpf.isValid(cpf);
    }
}