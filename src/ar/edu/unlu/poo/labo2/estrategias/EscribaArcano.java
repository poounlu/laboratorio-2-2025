package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class EscribaArcano implements EstrategiaDeMejora{
    public EscribaArcano(){

    }
    public void mejorar(Artefacto artefacto) {
        if(artefacto.getTipo().equals("Pergamino")){
            if(artefacto.getPoder() < 30){
                artefacto.setPoder(artefacto.getPoder() +25);
            }
            if(artefacto.getPoder() >= 50){
                artefacto.setPoder(artefacto.getPoder() - 10);
            }
        }
    }
}
