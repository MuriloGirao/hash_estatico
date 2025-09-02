package com.example.av1_hashestatico;

class FuncaoHash {
    private int tamanho;

    public FuncaoHash(int tamanho) {
        this.tamanho = tamanho;
    }

    private int meuHashCode(String chave) {
        int primo = 31;
        int h = 0;

        for (int i = 0; i < chave.length(); i++) {
            char c = chave.charAt(i);
            int ascii = (int) c;
            h = primo * h + ascii;
        }

        return h;
    }

    public int aplicar(String chave) {
        return Math.abs(meuHashCode(chave)) % tamanho;
    }
}