package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

public class JoyeroElfico implements EstrategiaDeMejora{
    @Override
    public void mejorar(Artefacto artefacto){
        if(artefacto.getTipo().equals("Amuleto")){
            int nuevoPoder = artefacto.getPoder();
            if(artefacto.getPoder() < 50){
                nuevoPoder = nuevoPoder * 2;
            }
            else if(artefacto.getPoder() >= 50){
                nuevoPoder = (int) (nuevoPoder * 1.25);

            }
            artefacto.setPoder(nuevoPoder);
        }
    }
}
