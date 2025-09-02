package com.example.av1_hashestatico;

import java.util.Collections;
import java.util.List;

class Bucket {
    private final BucketEntry[] entradas;
    private int colisoes;
    private int overflows;

    public Bucket(int capacidade, int tamanhoArray) {
        this.entradas = new BucketEntry[tamanhoArray];
        for (int i = 0; i < tamanhoArray; i++) {
            entradas[i] = new BucketEntry(capacidade);
        }
        this.colisoes = 0;
        this.overflows = 0;
    }

    public void adicionar(int chaveHash, Pagina pagina) {
        int indice = Math.abs(chaveHash) % entradas.length;
        BucketEntry entry = entradas[indice];

        if (!entry.isEmpty() && !entry.getAllPaginas().contains(pagina)) {
            this.colisoes++;
        }

        boolean houveOverflow = entry.adicionar(pagina);
        if (houveOverflow) {
            this.overflows++;
        }
    }

    public List<Pagina> buscar(int chaveHash) {
        int indice = Math.abs(chaveHash) % entradas.length;
        if (indice < entradas.length) {
            return entradas[indice].getAllPaginas();
        }
        return Collections.emptyList();
    }

    public int getColisoes() {
        return colisoes;
    }

    public int getOverflows() {
        return overflows;
    }
}