package com.example.av1_hashestatico;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CarregadorDados {

    // Lê todas as palavras do arquivo
    public static List<String> carregarPalavras(String caminhoArquivo) throws IOException {
        return Files.readAllLines(Paths.get(caminhoArquivo));
    }

    // Divide em páginas conforme tamanho informado
    public static List<Pagina> dividirEmPaginas(List<String> palavras, int tamanhoPagina) {
        List<Pagina> paginas = new ArrayList<>();
        int idPagina = 0;

        for (int i = 0; i < palavras.size(); i += tamanhoPagina) {
            Pagina p = new Pagina(idPagina++);
            int limite = Math.min(i + tamanhoPagina, palavras.size());
            for (int j = i; j < limite; j++) {
                p.adicionarRegistro(palavras.get(j));
            }
            paginas.add(p);
        }

        return paginas;
    }
}

