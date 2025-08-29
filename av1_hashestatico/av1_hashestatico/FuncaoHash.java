package com.example.av1_hashestatico;

class FuncaoHash {
    private int tamanho;

    public FuncaoHash(int tamanho) {
        this.tamanho = tamanho;
    }

    public int aplicar(String chave) {
        return Math.abs(chave.hashCode()) % tamanho;
    }
}
