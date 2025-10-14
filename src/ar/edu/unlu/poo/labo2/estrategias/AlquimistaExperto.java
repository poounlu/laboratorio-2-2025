package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class AlquimistaExperto implements EstrategiaDeMejora{
    @Override
    public void mejorar(Artefacto artefacto){
        if(artefacto.getTipo().equals("Poción")){
            int nuevoPoder = artefacto.getPoder();
            if(artefacto.getPoder() <= 80){
                nuevoPoder += 20;
            }
            else{
                int dif = 100 - nuevoPoder;
                nuevoPoder += dif;
            }
            artefacto.setPoder(nuevoPoder);
        }
    }
}
