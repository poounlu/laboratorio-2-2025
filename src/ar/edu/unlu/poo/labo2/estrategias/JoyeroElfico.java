package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class JoyeroElfico implements EstrategiaDeMejora {
    public void mejorar(Artefacto artefacto){
        if (artefacto.getTipo().equalsIgnoreCase("Amuleto") && artefacto.getNivelDePoder() < 50){
            artefacto.setPoder((int) (artefacto.getNivelDePoder() * 2));
        } else if (artefacto.getTipo().equalsIgnoreCase("Amuleto") && artefacto.getNivelDePoder() >= 50) {
            artefacto.setPoder((int) (artefacto.getNivelDePoder() * 1.25));
        }
    }
}
