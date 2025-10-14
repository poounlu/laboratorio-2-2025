package ar.edu.unlu.poo.labo2.estrategias;

import ar.edu.unlu.poo.labo2.artefactos.Artefacto;

//Implementa una clase EscribaArcano que aplique EstrategiaDeMejora. Su lógica de mejorar es arriesgada:
// si el artefacto es de tipo "Pergamino" y su poder es menor a 30, incrementa su poder en 25.
// Si su poder es 30 o más, el encantamiento es inestable y pierde 10 puntos de poder.
public class EscribaArcano implements EstrategiaDeMejora {
    public void mejorar(Artefacto artefacto) {
        if(artefacto.getTipo().equals("Pergamino")){
            int poderActual = artefacto.getNivelDePoder();
            if (poderActual < 30){
                artefacto.setPoder(poderActual+25);
            }   else {artefacto.setPoder(poderActual -10);}
        }
    }
}
