package atividadeRevisão.q4;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("121332423", "joao", "1314r34", "234567876543");
        Empresa empresa1 = new Empresa("13454678", "coca cola", "23456789");

        RegraNegocioFuncionario funcionariosEmpresa1 = new RegraNegocioFuncionario();

        funcionariosEmpresa1.cadastrarFuncionario(funcionario1);
        
        RegraNegocioEmpresa listaEmpresas = new RegraNegocioEmpresa();

        listaEmpresas.cadastrarEmpresa(empresa1);

        System.out.println(funcionariosEmpresa1.listarFuncionario()[0].getNome());
        System.out.println(listaEmpresas.listarEmpresa()[0].getNome());
    }
}
