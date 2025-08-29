package com.example.av1_hashestatico;

import java.util.*;

class Bucket {
    private Map<Integer, List<Pagina>> entradas;
    private int capacidade; // FR (máximo de páginas por bucket)
    private int colisoes;
    private int overflows;

    public Bucket(int capacidade) {
        this.capacidade = capacidade;
        this.entradas = new HashMap<>();
    }

    public void adicionar(int chaveHash, Pagina pagina) {
        List<Pagina> lista = entradas.computeIfAbsent(chaveHash, k -> new ArrayList<>());

        if (!lista.contains(pagina)) {
            if (lista.size() < capacidade) {
                lista.add(pagina);
            } else {
                // overflow
                overflows++;
                lista.add(pagina); // ainda guarda, mas conta overflow
            }
        } else {
            // colisão se chave já mapeava para outra página
            colisoes++;
        }
    }

    public List<Pagina> buscar(int chaveHash) {
        return entradas.get(chaveHash);
    }

    public int getColisoes() {
        return colisoes;
    }

    public int getOverflows() {
        return overflows;
    }
}
