package com.example.av1_hashestatico;

import java.util.ArrayList;
import java.util.List;

class BucketEntry {
    private final int capacidade;
    private final List<Pagina> paginas;
    private BucketEntry nextOverflow;

    public BucketEntry(int capacidade) {
        this.capacidade = capacidade;
        this.paginas = new ArrayList<>();
        this.nextOverflow = null;
    }


    public boolean adicionar(Pagina pagina) {
        if (paginas.contains(pagina)) {
            return false;
        }

        if (paginas.size() < capacidade) {
            paginas.add(pagina);
            return false;
        } else {
            if (nextOverflow == null) {
                nextOverflow = new BucketEntry(capacidade);
                nextOverflow.adicionar(pagina);
                return true;
            } else {
                return nextOverflow.adicionar(pagina);
            }
        }
    }

    public List<Pagina> getAllPaginas() {
        List<Pagina> todasAsPaginas = new ArrayList<>(this.paginas);
        if (nextOverflow != null) {
            todasAsPaginas.addAll(nextOverflow.getAllPaginas());
        }
        return todasAsPaginas;
    }

    public List<Pagina> getPaginas() {
        return paginas;
    }

    public boolean isEmpty() {
        return paginas.isEmpty();
    }
}