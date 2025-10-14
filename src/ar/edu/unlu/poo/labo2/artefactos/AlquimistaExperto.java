package ar.edu.unlu.poo.labo2.artefactos;

import ar.edu.unlu.poo.labo2.estrategias.EstrategiaDeMejora;

public class AlquimistaExperto implements EstrategiaDeMejora {

    public void mejorar(Artefacto artefacto) {
        if (artefacto.getTipo().equalsIgnoreCase("Poción")) {
            if (artefacto.getNivelDePoder() <= 80){
                artefacto.setPoder((int) (artefacto.getNivelDePoder() + 20));
            }
            else{
                int acumulador = (int) artefacto.getNivelDePoder();
                int resta = 100 - acumulador;
                artefacto.setPoder((int) (artefacto.getNivelDePoder() + resta));
            }
        }
    }
}
