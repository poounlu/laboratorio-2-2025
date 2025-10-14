package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo1.artefactos.Artefacto;

public class EscribaArcano implements EstrategiaDeMejora {
    public EscribaArcano() {
    }

    public void mejorar(Artefacto artefacto){
        if(artefacto.getTipo().equals("Pergamino")){
            int poder_actual = artefacto.getNivelDePoder();
            if(poder_actual < 30){
                artefacto.setNivelDePoder(poder_actual+25);
            }
            else {
                artefacto.setNivelDePoder((int) (poder_actual-10));
            }

        }
    }
}
