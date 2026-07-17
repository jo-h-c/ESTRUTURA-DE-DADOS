package atividade2.q3;

public class Main {
    public static void main(String[] args) {
        int i;

        RegraNegocioFuncionario regraf = new RegraNegocioFuncionario();
        RegraNegocioEmpresa regrae = new RegraNegocioEmpresa();
        
        Empresa empresa1 = new Empresa("dcnsdcdcsdc", "98474228472", "foxynew");
        Empresa empresa2 = new Empresa("ddcsvgfgghnghc", "3546765472", "catnew");
        
        regrae.cadastrarEmpresa(empresa1);
        regrae.cadastrarEmpresa(empresa2);

        Funcionario funcionario1 = new Funcionario("njkjvfdvndfk", "cndjfvdfskd", "8739238e9923", "adão");
        Funcionario funcionario2 = new Funcionario("jfdveuvndij", "134343544354", "8723493492", "eva");
        
        regraf.cadastrarFuncionario(funcionario1);
        regraf.cadastrarFuncionario(funcionario2);

        System.out.println("Lista de empresas: ");
        for(Empresa e : regrae.mostrarEmpresa()){
            System.out.println(e.getNome());
        }

        System.out.println("Lista de funcionarios:");
        for(Funcionario f : regraf.mostrarFuncionario()){
            System.out.println(f.getNome());
        }
    }
}
