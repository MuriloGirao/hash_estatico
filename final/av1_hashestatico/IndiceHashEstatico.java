package com.example.av1_hashestatico;

import java.util.List;

class IndiceHashEstatico {
    private FuncaoHash hash;
    private Bucket bucket;
    private List<Pagina> paginas;

    public IndiceHashEstatico(int qtdBuckets, int capacidadeBucket, List<Pagina> paginas) {
        this.hash = new FuncaoHash(qtdBuckets);
        this.bucket = new Bucket(capacidadeBucket, qtdBuckets);
        this.paginas = paginas;
        construirIndice();
    }

    private void construirIndice() {
        for (Pagina pagina : paginas) {
            for (String registro : pagina.getRegistros()) {
                int h = hash.aplicar(registro);
                bucket.adicionar(h, pagina);
            }
        }
    }

    public String buscarComIndice(String chave) {
        int acessosDisco = 0; // Custo começa em 0
        int h = hash.aplicar(chave);
        List<Pagina> paginasPossiveis = bucket.buscar(h);

        if (paginasPossiveis != null && !paginasPossiveis.isEmpty()) {
            for (Pagina p : paginasPossiveis) {
                acessosDisco++;
                if (p.getRegistros().contains(chave)) {
                    return "Encontrado em " + p + "\nAcessos a disco: " + acessosDisco;
                }
            }
        }

        return "Não encontrado!\nAcessos a disco: " + acessosDisco;
    }

    public String buscarComTableScan(String chave) {
        int acessosDisco = 0;
        for (Pagina p : paginas) {
            acessosDisco++;
            if (p.getRegistros().contains(chave)) {
                return "Encontrado em " + p + "\nPáginas lidas: " + acessosDisco;
            }
        }
        return "Não encontrado!\nPáginas lidas: " + acessosDisco;
    }

    public Bucket getBucket() {
        return bucket;
    }
}