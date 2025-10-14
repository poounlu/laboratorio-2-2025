package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class AlquimistaExperto implements EstrategiaDeMejora{
    public AlquimistaExperto() {
    }

    public void mejorar(Artefacto artefacto){
        if(artefacto.getTipo().equals("Poción")){
            int poder_actual = artefacto.getNivelDePoder();
            artefacto.setNivelDePoder(poder_actual+20);
            poder_actual = artefacto.getNivelDePoder();
            if(poder_actual > 100){
                artefacto.setNivelDePoder(100);
            }
        }
    }
}

