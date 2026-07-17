package atividade2.q3;

import java.util.ArrayList;

public class RegraNegocioEmpresa {
    private ArrayList<Empresa> listaE = new ArrayList<>(); 
    public void cadastrarEmpresa(Empresa empresas){ 
        listaE.add(empresas); 
    }
     public ArrayList<Empresa> mostrarEmpresa(){ 
        return listaE; 
    }
}
