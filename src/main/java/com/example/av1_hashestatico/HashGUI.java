package com.example.av1_hashestatico;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class HashGUI extends JFrame {
    private JTextField campoChave;
    private JTextField campoTamanhoPagina;
    private JTextArea areaResultado;
    private IndiceHashEstatico indice;
    private List<Pagina> paginas;

    public HashGUI() {
        setTitle("Índice Hash Estático");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel superior
        JPanel painelTopo = new JPanel();
        painelTopo.add(new JLabel("Tamanho da página:"));
        campoTamanhoPagina = new JTextField("100", 5);
        painelTopo.add(campoTamanhoPagina);

        JButton btnCarregar = new JButton("Carregar Dados");
        painelTopo.add(btnCarregar);

        painelTopo.add(new JLabel("Chave:"));
        campoChave = new JTextField(10);
        painelTopo.add(campoChave);

        JButton btnIndice = new JButton("Buscar com Índice");
        JButton btnScan = new JButton("Buscar com Table Scan");
        painelTopo.add(btnIndice);
        painelTopo.add(btnScan);

        add(painelTopo, BorderLayout.NORTH);

        // Área de resultado
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        // Listener do botão carregar
        btnCarregar.addActionListener(e -> {
            try {
                int tamanhoPagina = Integer.parseInt(campoTamanhoPagina.getText());

                // Ajuste o caminho local do arquivo (ex: dentro do projeto)
                String caminhoArquivo = "/home/levy/Documentos/trabalho_av1/words.txt";

                List<String> palavras = CarregadorDados.carregarPalavras(caminhoArquivo);
                paginas = CarregadorDados.dividirEmPaginas(palavras, tamanhoPagina);

                int NR = palavras.size();
                int capacidadeBucket = 5;     // total de tuplas
                int FR = capacidadeBucket;       // capacidade do bucket (tuplas por bucket)
                int qtdBuckets = (NR / FR) + 1;  // garante que NB > NR/FR

                indice = new IndiceHashEstatico(qtdBuckets, capacidadeBucket, paginas);

                areaResultado.setText("Dados carregados!\n" +
                        "Total de páginas: " + paginas.size() + "\n" +
                        "Primeira página: " + paginas.get(0) + "\n" +
                        "Última página: " + paginas.get(paginas.size() - 1));
            } catch (Exception ex) {
                areaResultado.setText("Erro ao carregar dados: " + ex.getMessage());
            }
        });

        // Listener de busca com índice
        // Listener de busca com índice
        btnIndice.addActionListener(e -> {
            if (indice == null) {
                areaResultado.setText("Carregue os dados primeiro!");
                return;
            }
            String chave = campoChave.getText();

            long inicio = System.nanoTime();
            String resultadoIndice = indice.buscarComIndice(chave);
            long fim = System.nanoTime();
            double tempoIndiceSegundos = (fim - inicio) / 1_000_000_000.0; // converte ns para s

            int totalPaginas = paginas.size();
            int colisoes = indice.getBucket().getColisoes();
            int overflows = indice.getBucket().getOverflows();

            int percColisoes =  (colisoes / totalPaginas)/100;
            int percOverflows = (overflows / totalPaginas)/100;

            areaResultado.setText(
                    "Busca com índice:\n" + resultadoIndice +
                            "\nTempo(s): " + String.format("%.6f", tempoIndiceSegundos) +
                            "\nColisões: " + colisoes + " (" + String.format(String.valueOf(percColisoes)) + "%)" +
                            "\nOverflows: " + overflows + " (" + String.format(String.valueOf(percOverflows)) + "%)"
            );
        });

// Listener de busca com Table Scan
        btnScan.addActionListener(e -> {
            if (indice == null) {
                areaResultado.setText("Carregue os dados primeiro!");
                return;
            }
            String chave = campoChave.getText();

            long inicio = System.nanoTime();
            String resultadoScan = indice.buscarComTableScan(chave);
            long fim = System.nanoTime();
            long tempoScanSegundos = (fim - inicio);

            areaResultado.setText(
                    "Busca com table scan:\n" + resultadoScan +
                            "\nTempo(s): " + String.format(String.valueOf(tempoScanSegundos))
            );
        });
    }

        public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HashGUI().setVisible(true));
    }
}
