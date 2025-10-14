package ar.edu.unlu.poo.labo2.artefactos;

import ar.edu.unlu.poo.labo2.estrategias.EstrategiaDeMejora;

import java.util.*;
//Refactorizar CatalogoArtefactos (El Cliente):
//
//Modifica la clase CatalogoArtefactos para que reciba en su constructor un objeto de tipo EstrategiaDeMejora.

//Almacena esta estrategia en un campo privado. El catálogo ya no debe crear, conocer ni depender de ninguna clase de mejora concreta.
//Añade un nuevo método público al catálogo: void aplicarMejoras().

// Este método debe recorrer todos los artefactos del catálogo y aplicarles la estrategia de mejora que recibió en el constructor.
public class CatalogoArtefactos {
    Set<Artefacto> conjuntoDeArtefactos = new HashSet<>();
    private EstrategiaDeMejora miEstrategia;

    public CatalogoArtefactos(EstrategiaDeMejora miEstrategia) {
        this.miEstrategia = miEstrategia;
    }

    public void agregarArtefacto(Artefacto unArtefactoNuevo) {
        conjuntoDeArtefactos.add(unArtefactoNuevo);
    }

    public Set<Artefacto> obtenerArtefactosUnicos() {
        return conjuntoDeArtefactos;
    }

    public List<Artefacto> buscarArtefactosPorTipo(String unTipo) {
        List<Artefacto> listaPorTipo =  new ArrayList<>();
        for (Artefacto artefacto : conjuntoDeArtefactos) {
            if (artefacto.getTipo().equals(unTipo)) {
                listaPorTipo.add(artefacto);
            }
        }
        listaPorTipo.sort((arti1, arti2) -> Integer.compare(arti2.getNivelDePoder(), arti1.getNivelDePoder()));
        return listaPorTipo;
    }

    public Map<String, Integer> contarArtefactosPorTipo() {
        Map<String, Integer> cantidadArtefactosPorTipo = new HashMap<>();
        for (Artefacto artefacto : conjuntoDeArtefactos) {
            cantidadArtefactosPorTipo.merge(artefacto.getTipo(), 1, Integer::sum);
        }
        return cantidadArtefactosPorTipo;
    }

    public Artefacto obtenerArtefactoMasPoderoso() {
        if (conjuntoDeArtefactos == null || conjuntoDeArtefactos.isEmpty()) {
            return null;
        }
        return Collections.max(conjuntoDeArtefactos, Comparator.comparing(Artefacto::getNivelDePoder));
    }
    public void aplicarMejoras(){
        for (Artefacto a :conjuntoDeArtefactos){
            miEstrategia.mejorar(a);
        }
    };

}