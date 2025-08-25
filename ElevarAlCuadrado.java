package ElevarAlCuadrado;

import java.util.ArrayList;
import java.util.List;

public class ElevarAlCuadrado {

    public List<Integer> process(List<Integer> lista){
        List<Integer> resultado = new ArrayList<>();
        for (int numero : lista){
            if (numero%2 ==0){
                resultado.add(numero*numero);
            }
        }
        return resultado;

    }
}
