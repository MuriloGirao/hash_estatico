package com.example.av1_hashestatico;

import java.util.*;

class Bucket {
    private List<Pagina>[] entradas; // Array de listas de páginas
    private int capacidade; // FR (máximo de páginas por bucket)
    private int colisoes;
    private int overflows;
    private int tamanhoArray; // Tamanho do array de entradas

    @SuppressWarnings("unchecked")
    public Bucket(int capacidade, int tamanhoArray) {
        this.capacidade = capacidade;
        this.tamanhoArray = tamanhoArray;
        this.entradas = new List[tamanhoArray]; // Inicializa o array
        for (int i = 0; i < tamanhoArray; i++) {
            entradas[i] = new ArrayList<>(); // Inicializa cada lista
        }
        this.colisoes = 0;
        this.overflows = 0;
    }

    public void adicionar(int chaveHash, Pagina pagina) {
        // Mapeia a chave hash para um índice do array
        int indice = Math.abs(chaveHash) % tamanhoArray;
        List<Pagina> lista = entradas[indice];

        if (!lista.contains(pagina)) {
            if (lista.size() < capacidade) {
                lista.add(pagina);
            } else {
                // Overflow: excede a capacidade do bucket
                overflows++;
                lista.add(pagina); // Ainda guarda, mas conta overflow
            }
        } else {
            // Colisão: página já existe na lista
            colisoes++;
        }
    }

    public List<Pagina> buscar(int chaveHash) {
        // Mapeia a chave hash para um índice do array
        int indice = Math.abs(chaveHash) % tamanhoArray;
        return entradas[indice];
    }

    public int getColisoes() {
        return colisoes;
    }

    public int getOverflows() {
        return overflows;
    }
}