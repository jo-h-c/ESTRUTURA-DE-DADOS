package atividade2.q3;

import java.util.ArrayList;

public class RegraNegocioFuncionario {
    private ArrayList<Funcionario> listaF = new ArrayList<>(); 
 
    public void cadastrarFuncionario(Funcionario funcionarios) { 
        listaF.add(funcionarios); 
    } 
 
    public ArrayList<Funcionario> mostrarFuncionario(){ 
        return listaF; 
    } 
}
