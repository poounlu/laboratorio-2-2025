package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class AlquimistaExperto implements EstrategiaDeMejora{
    public AlquimistaExperto() {
    }
    public void mejorar(Artefacto artefacto) {
        if(artefacto.getTipo().equals("Pociòn")){
            artefacto.setPoder(artefacto.getPoder() +20);
            if(artefacto.getPoder() > 100){
                artefacto.setPoder(100);
            }
        }
    }
}
