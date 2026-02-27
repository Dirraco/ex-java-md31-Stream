package com.StreamApi;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class EmpresaService {

    // EXERCÍCIO 1
    public static List<Funcionario> filtrarFuncionarios(List<Empresa> empresas) {

        return empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(f -> f.getAnoNascimento() >= 1975 && f.getAnoNascimento() <= 1985)
                .filter(f -> f.getSalario() <= 3000)
                .collect(Collectors.toList());
    }

    // EXERCÍCIO 2
    public static int somaPares(List<Integer> numeros) {

        return numeros.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    // EXERCÍCIO 3
    public static List<Double> top30SalariosCLT(List<Empresa> empresas) {

        return empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(f -> f.getTipoContrato().equalsIgnoreCase("CLT"))
                .filter(f -> f.getIdade() < 25)
                .map(Funcionario::getSalario)
                .sorted(Comparator.reverseOrder())
                .limit(30)
                .collect(Collectors.toList());
    }
}