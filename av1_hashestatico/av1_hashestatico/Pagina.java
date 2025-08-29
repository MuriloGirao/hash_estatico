package com.example.av1_hashestatico;
import java.util.ArrayList;
import java.util.List;

class Pagina {
    private int id;
    private List<String> registros; // ou pode ser objeto "Tupla"

    public Pagina(int id) {
        this.id = id;
        this.registros = new ArrayList<>();
    }

    public void adicionarRegistro(String registro) {
        registros.add(registro);
    }

    public List<String> getRegistros() {
        return registros;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Página " + id + ": " + registros;
    }
}

