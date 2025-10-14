package ar.edu.unlu.poo.labo2.artefactos;

import ar.edu.unlu.poo.labo2.estrategias.EstrategiaDeMejora;

public class EscribaArcano implements EstrategiaDeMejora {

    public void mejorar(Artefacto artefacto){
        if (artefacto.getTipo().equalsIgnoreCase("Pergamino") && artefacto.getNivelDePoder() < 30){
            artefacto.setPoder((int) (artefacto.getNivelDePoder() + 25));

        } else if (artefacto.getTipo().equalsIgnoreCase("Pergamino") && artefacto.getNivelDePoder() >= 30) {
            artefacto.setPoder((int) (artefacto.getNivelDePoder() - 10));
        }
    }
}
