package com.example.av1_hashestatico;

import java.util.ArrayList;
import java.util.List;

class Bucket {
    private List<String> registros;   // registros armazenados nesse bucket
    private int capacidade;           // FR (máximo de registros por bucket)
    private Bucket overflow;          // ponteiro para bucket de overflow

    public Bucket(int capacidade) {
        this.capacidade = capacidade;
        this.registros = new ArrayList<>();
        this.overflow = null;
    }

    // Insere um registro neste bucket (ou em overflow se precisar)
    public void adicionar(String registro) {
        if (registros.size() < capacidade) {
            registros.add(registro);
        } else {
            if (overflow == null) {
                overflow = new Bucket(capacidade);
            }
            overflow.adicionar(registro);
        }
    }

    // Busca recursiva pelo registro (percorre encadeamento)
    public boolean buscar(String chave) {
        if (registros.contains(chave)) {
            return true;
        }
        if (overflow != null) {
            return overflow.buscar(chave);
        }
        return false;
    }

    public int contarOverflows() {
        return overflow == null ? 0 : 1 + overflow.contarOverflows();
    }

    public List<String> getRegistros() {
        return registros;
    }

    public Bucket getOverflow() {
        return overflow;
    }
}
