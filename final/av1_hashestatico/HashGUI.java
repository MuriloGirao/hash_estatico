package com.example.av1_hashestatico;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HashGUI extends JFrame {
    private JTextField campoChave;
    private JTextField campoTamanhoPagina;
    private JTextArea areaResultado;
    private IndiceHashEstatico indice;
    private List<Pagina> paginas;
    private int totalRegistros;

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

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        btnCarregar.addActionListener(e -> {
            try {
                int tamanhoPagina = Integer.parseInt(campoTamanhoPagina.getText());

                String caminhoArquivo = "C:\\Users\\Ian\\Downloads\\words.txt";

                List<String> palavras = CarregadorDados.carregarPalavras(caminhoArquivo);
                paginas = CarregadorDados.dividirEmPaginas(palavras, tamanhoPagina);

                int NR = palavras.size();
                this.totalRegistros = NR;
                int capacidadeBucket = 5;
                int FR = capacidadeBucket;
                int qtdBuckets = (NR / FR) + 1;

                indice = new IndiceHashEstatico(qtdBuckets, capacidadeBucket, paginas);

                areaResultado.setText("Dados carregados!\n" +
                        "Total de páginas: " + paginas.size() + "\n" +
                        "Primeira página: " + paginas.get(0) + "\n" +
                        "Última página: " + paginas.get(paginas.size() - 1));
            } catch (Exception ex) {
                areaResultado.setText("Erro ao carregar dados: " + ex.getMessage());
            }
        });

        btnIndice.addActionListener(e -> {
            if (indice == null) {
                areaResultado.setText("Carregue os dados primeiro!");
                return;
            }
            String chave = campoChave.getText();

            long inicio = System.nanoTime();
            String resultadoIndice = indice.buscarComIndice(chave);
            long fim = System.nanoTime();
            double tempoIndiceSegundos = (fim - inicio) / 1_000_000_000.0;

            int colisoes = indice.getBucket().getColisoes();
            int overflows = indice.getBucket().getOverflows();

            double percColisoes = (this.totalRegistros > 0) ? ((double) colisoes / this.totalRegistros) * 100.0 : 0.0;
            double percOverflows = (this.totalRegistros > 0) ? ((double) overflows / this.totalRegistros) * 100.0 : 0.0;

            areaResultado.setText(
                    "Busca com índice:\n" + resultadoIndice +
                            "\nTempo(s): " + String.format("%.6f", tempoIndiceSegundos) +
                            "\nColisões: " + colisoes + " (" + String.format("%.2f", percColisoes) + "%)" +
                            "\nOverflows: " + overflows + " (" + String.format("%.2f", percOverflows) + "%)"
            );
        });

        btnScan.addActionListener(e -> {
            if (indice == null) {
                areaResultado.setText("Carregue os dados primeiro!");
                return;
            }
            String chave = campoChave.getText();

            long inicio = System.nanoTime();
            String resultadoScan = indice.buscarComTableScan(chave);
            long fim = System.nanoTime();

            double tempoScanSegundos = (fim - inicio) / 1_000_000_000.0;

            areaResultado.setText(
                    "Busca com table scan:\n" + resultadoScan +
                            "\nTempo(s): " + String.format("%.6f", tempoScanSegundos)
            );
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HashGUI().setVisible(true));
    }
}