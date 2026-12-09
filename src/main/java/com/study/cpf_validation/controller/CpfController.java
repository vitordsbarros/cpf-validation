package com.study.cpf_validation.controller;

import com.study.cpf_validation.service.CpfService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cpf")
@RequiredArgsConstructor
public class CpfController {
    private final CpfService cpfService;

    @GetMapping("/validate")
    public String validate(@RequestParam String cpf) {
        boolean valido = cpfService.validate(cpf);

        if (valido) {
            return "CPF válido!";
        }

        return "CPF inválido";
    }
}

