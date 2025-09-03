package com.example.av1_hashestatico;

import java.util.List;

class IndiceHashEstatico {
    private FuncaoHash hash;
    private Bucket[] diretorio;  // tabela hash: cada posição aponta para um bucket
    private int capacidadeBucket;
    private int acessosDisco; // estatística

    private int colisoes;
    private int overflows;

    public IndiceHashEstatico(int qtdBuckets, int capacidadeBucket, List<Pagina> paginas) {
        this.hash = new FuncaoHash(qtdBuckets);
        this.diretorio = new Bucket[qtdBuckets];
        this.capacidadeBucket = capacidadeBucket;

        for (int i = 0; i < qtdBuckets; i++) {
            diretorio[i] = new Bucket(capacidadeBucket);
        }

        construirIndice(paginas);
    }

    private void construirIndice(List<Pagina> paginas) {
        for (Pagina pagina : paginas) {
            for (String registro : pagina.getRegistros()) {
                int h = hash.aplicar(registro);
                Bucket b = diretorio[h];

                int tamanhoAntes = b.getRegistros().size() + contarEncadeados(b) * capacidadeBucket;
                b.adicionar(registro);
                int tamanhoDepois = b.getRegistros().size() + contarEncadeados(b) * capacidadeBucket;

                if (tamanhoDepois == tamanhoAntes) {
                    // registro já existia -> colisão
                    colisoes++;
                } else if (tamanhoDepois > capacidadeBucket && b.getOverflow() != null) {
                    // houve overflow
                    overflows++;
                }
            }
        }
    }

    private int contarEncadeados(Bucket b) {
        int count = 0;
        Bucket atual = b.getOverflow();
        while (atual != null) {
            count++;
            atual = atual.getOverflow();
        }
        return count;
    }

    // Busca com índice
    public String buscarComIndice(String chave) {
        acessosDisco = 0;
        int h = hash.aplicar(chave);
        Bucket b = diretorio[h];

        // percorre buckets encadeados
        while (b != null) {
            acessosDisco++;
            if (b.buscar(chave)) {
                return "Encontrado em bucket " + h + "\nAcessos a disco: " + acessosDisco;
            }
            b = b.getOverflow();
        }

        return "Não encontrado!\nAcessos a disco: " + acessosDisco;
    }

    // Table Scan (varre todas as páginas originais)
    public String buscarComTableScan(String chave, List<Pagina> paginas) {
        acessosDisco = 0;
        for (Pagina p : paginas) {
            acessosDisco++;
            if (p.getRegistros().contains(chave)) {
                return "Encontrado em " + p + "\nPáginas lidas: " + acessosDisco;
            }
        }
        return "Não encontrado!\nPáginas lidas: " + acessosDisco;
    }

    public int getColisoes() {
        return colisoes;
    }

    public int getOverflows() {
        return overflows;
    }
}
