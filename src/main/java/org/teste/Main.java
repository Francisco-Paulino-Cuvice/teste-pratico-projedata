package org.teste;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;
import java.time.Period;
import java.util.Comparator;


public class Main {
    public static void main(String[] args) {

        ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();

        // Inserir todos os funcionarios da tabela
        Funcionario funcionario = new Funcionario("Maria", LocalDate.of(2000, 10, 18), BigDecimal.valueOf(2009.44), "Operador");

        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("João", LocalDate.of(1990, 5, 12), BigDecimal.valueOf(2284.38), "Operador");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Caio", LocalDate.of(1961, 5, 2), BigDecimal.valueOf(9836.14), "Coordenador");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Miguel", LocalDate.of(1988, 10, 14), BigDecimal.valueOf(19119.88), "Diretor");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Alice", LocalDate.of(1995, 1, 5), BigDecimal.valueOf(2234.68), "Recepcionista");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Heitor", LocalDate.of(1999, 11, 19), BigDecimal.valueOf(1582.72), "Operador");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Arthur", LocalDate.of(1993, 3, 31), BigDecimal.valueOf(4071.84), "Contador");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Laura", LocalDate.of(1994, 7, 8), BigDecimal.valueOf(3017.45), "Gerente");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), BigDecimal.valueOf(1606.85), "Eletricista");
        listaFuncionarios.add(funcionario);
        funcionario = new Funcionario("Helena", LocalDate.of(1996, 9, 2), BigDecimal.valueOf(2799.93), "Gerente");
        listaFuncionarios.add(funcionario);

        System.out.println("Lista de todos os funcionarios:");
        System.out.println(listaFuncionarios);

        // Remover o Joao
        listaFuncionarios.removeIf(f -> f.getNome().equals("João"));

        System.out.println("\nFuncionario Joao removido:");
        System.out.println(listaFuncionarios);

        // Aumento de 10% nos salarios
        for(Funcionario f : listaFuncionarios){
            f.setSalario(f.getSalario().multiply(BigDecimal.valueOf(1.10)));
        }
        System.out.println("\nAumento de 10% nos salarios");
        System.out.println(listaFuncionarios);

        // Agrupar funcionarios num MAP e imprimir
        System.out.println("\nFuncionarios agrupados por funcao:");
        Map<String, List<Funcionario>> funcionariosPorFuncao =
                listaFuncionarios.stream()
                        .collect(Collectors.groupingBy(Funcionario::getFuncao));

        for (Map.Entry<String, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println("Função: " + entry.getKey());

            for (Funcionario f : entry.getValue()) {
                System.out.println("  " + f);
            }
        }

        // Imprimir funcionarios que fazem aniversário mês 10 e 12

        System.out.println("\nFuncionarios que fazem aniversario mes 10 e 12:");
        for(Funcionario f : listaFuncionarios){
            int mes = f.getDataNascimento().getMonthValue();

            if(mes == 10 || mes == 12){
                System.out.println(f);
            }
        }

        // Imprimir funcionario com maior idade
        System.out.println("\nFuncionario mais velho:");

        Funcionario maisVelho = listaFuncionarios.getFirst();
        for (Funcionario f : listaFuncionarios) {
            if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = f;
            }
        }
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();

        System.out.println("Nome: " + maisVelho.getNome());
        System.out.println("Idade: " + idade);

        // imprimir lista de funcionarios em ordem alfabetica
        System.out.println("\nLista de funcionarios em ordem alfabetica:");

        listaFuncionarios.sort(Comparator.comparing(Funcionario::getNome));
        System.out.println(listaFuncionarios);

        // Imprimir total dos salarios
        System.out.println("\nSoma dos salarios dos funcionarios:");
        BigDecimal somaSalarios = BigDecimal.ZERO;

        for (Funcionario f : listaFuncionarios){
            somaSalarios = somaSalarios.add(f.getSalario());
        }
        System.out.println(somaSalarios);

        // imprimir quantos salarios minimos cada funcionario ganha (R$ 1212)
        System.out.println("\nQuantos salarios minimos cada funcionario ganha:");
        BigDecimal salMin = BigDecimal.valueOf(1212);
        for (Funcionario f : listaFuncionarios){
            BigDecimal qntSalMin = f.getSalario().divide(salMin, 2, RoundingMode.HALF_UP);
            System.out.println("Nome: " + f.getNome() + " | Quantidade de salarios minimos que ganha: " + qntSalMin);
        }

    }
}