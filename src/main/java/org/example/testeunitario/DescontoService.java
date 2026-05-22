package org.example.testeunitario;

public class DescontoService {

    public double aplicarDesconto(double valor){
        if(valor > 500){
            return valor * 0.9;
        }

        return valor;
    }
}
