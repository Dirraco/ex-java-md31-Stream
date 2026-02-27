package com.StreamApi;

import java.time.Year;

public class Funcionario {

    private String nome;
    private int anoNascimento;
    private double salario;
    private String tipoContrato; // CLT ou PJ

    public Funcionario(String nome, int anoNascimento, double salario, String tipoContrato) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.salario = salario;
        this.tipoContrato = tipoContrato;
    }

    public int getAnoNascimento() { return anoNascimento; }
    public double getSalario() { return salario; }
    public String getTipoContrato() { return tipoContrato; }

    public int getIdade() {
        return Year.now().getValue() - anoNascimento;
    }

    @Override
    public String toString() {
        return nome + " | Idade: " + getIdade() + " | R$ " + salario + " | " + tipoContrato;
    }
}