import com.StreamApi.EmpresaService;
import com.StreamApi.Empresa;
import com.StreamApi.Funcionario;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        com.StreamApi.Funcionario f1 = new Funcionario("Carlos", 1980, 2800, "CLT");
        com.StreamApi.Funcionario f2 = new com.StreamApi.Funcionario("Ana", 1999, 3500, "CLT");
        com.StreamApi.Funcionario f3 = new com.StreamApi.Funcionario("Bruno", 2002, 2500, "CLT");
        com.StreamApi.Funcionario f4 = new com.StreamApi.Funcionario("Mariana", 1978, 2900, "PJ");
        com.StreamApi.Funcionario f5 = new com.StreamApi.Funcionario("Lucas", 2003, 2200, "CLT");
        com.StreamApi.Funcionario f6 = new com.StreamApi.Funcionario("Fernanda", 1983, 3100, "CLT");

        Empresa empresa1 = new Empresa("TechOne", Arrays.asList(f1, f2, f3));
        Empresa empresa2 = new Empresa("DevCorp", Arrays.asList(f4, f5, f6));

        List<Empresa> empresas = Arrays.asList(empresa1, empresa2);

        // 🔥 EXERCÍCIO 1
        System.out.println("=== Funcionários entre 1975-1985 e salário <= 3000 ===");
        EmpresaService.filtrarFuncionarios(empresas)
                .forEach(System.out::println);

        // 🔥 EXERCÍCIO 2
        System.out.println("\n=== Soma dos números pares ===");
        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        System.out.println(EmpresaService.somaPares(numeros));

        // 🔥 EXERCÍCIO 3
        System.out.println("\n=== Top salários CLT menores de 25 ===");
        EmpresaService.top30SalariosCLT(empresas)
                .forEach(System.out::println);
    }
}
