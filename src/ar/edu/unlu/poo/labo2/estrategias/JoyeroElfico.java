package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class JoyeroElfico implements EstrategiaDeMejora {
    public JoyeroElfico() {
    }

    public void mejorar(Artefacto artefacto){
    if(artefacto.getTipo().equals("Amuleto")){
        int poder_actual = artefacto.getNivelDePoder();
        if(poder_actual < 50){
            artefacto.setNivelDePoder(poder_actual*2);
        }
        else {
            artefacto.setNivelDePoder((int) (poder_actual*1.25));
        }

    }
}
}