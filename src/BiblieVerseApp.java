import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;
import java.util.List;
import java.awt.Desktop; // Adicionado para suportar Desktop.browse

/**
 * BiblieVerseApp Versão simples em Java Swing que mostra uma passagem bíblica a cada
 * clique no botão. A passagem é formatada em HTML. O rodapé da tela exibe um
 * link clicável para a rede social do autor.
 * * Como usar:
 * 1) Salve este arquivo como BiblieVerseApp.java
 * 2) Compile: javac BiblieVerseApp.java
 * 3) Execute: java BiblieVerseApp
 * * Requer Java 11+ (Desktop.browse disponível na maioria das JREs modernas)
 */
public class BiblieVerseApp implements ActionListener { // A classe principal DEVE implementar ActionListener!

    // Componentes da Interface Gráfica
    private final JFrame frame;
    private final JLabel verseLabel; // Onde o versículo é exibido
    private final JButton nextButton; // Botão para ir para o próximo versículo
    private final JLabel footerLabel; // Rodapé com link do autor

    // Dados e Estado
    private final List<String> verses = List.of(
            // LISTA AQUI AS PASSAGENS BÍBLICAS (HTML funciona para formatação)
            "<html><div style='text-align:center'><br>João 3:16</br><b><br>Porque Deus amou o mundo...</b></div></html>",
            "<html><div style='text-align:center'><br>Salmos 23:1</br><br><b>O Senhor é o meu pastor; nada me faltará.</b></div></html>",
            "<html><div style='text-align:center'><br>Filipenses 4:13</br><br><b>Tudo posso naquele que me fortalece.</b></div></html>",
            "<html><div style='text-align:center'><br>Romanos 8:28</br><br>Sabemos que todas as coisas cooperam para o bem daqueles que amam a Deus...</b></div></html>"
    );

    // Link para a rede social do autor (modifique aqui)
    private final String authorSocialLink = "https://www.instagram.com/exemplo_autor/";

    // Índice do versículo atual na lista
    private int index = 0;

    /**
     * Construtor: Inicializa a janela e seus componentes.
     */
    public BiblieVerseApp() {
        // Inicialização dos Componentes
        frame = new JFrame("Versículo do Dia - Clique para Próximo"); // Visível na imagem 2

        // Configurações básicas do Frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Visível na imagem 2
        frame.setSize(new Dimension(560, 360)); // Visível na imagem 2 (ajustei para usar Dimension)
        frame.setLocationRelativeTo(null); // Centraliza a janela
        frame.setLayout(new BorderLayout()); // Visível na imagem 2

        // --- Painel principal com margem (main) ---
        JPanel main = new JPanel(new BorderLayout()); // Visível na imagem 2
        main.setBorder(new EmptyBorder(18, 18, 18, 18)); // Visível na imagem 2 (top, left, bottom, right)

        // --- Cabeçalho bonito (header) ---
        JLabel header = new JLabel("Versículo para o seu dia", SwingConstants.CENTER); // Visível na imagem 3
        header.setFont(header.getFont().deriveFont(Font.BOLD, 20f)); // Visível na imagem 3 (tamanho 20f)
        header.setBorder(new EmptyBorder(6, 6, 12, 6)); // Visível na imagem 3 (top, left, bottom, right)
        main.add(header, BorderLayout.NORTH);

        // --- Área do versículo (verseLabel) ---
        verseLabel = new JLabel(verses.get(index), SwingConstants.CENTER); // Inicializa com o primeiro verso
        verseLabel.setFont(verseLabel.getFont().deriveFont(16f)); // Visível na imagem 3 (tamanho 16f)
        verseLabel.setOpaque(true); // Permite mudar a cor de fundo
        verseLabel.setBackground(new Color(245, 245, 250)); // Visível na imagem 3

        // Borda composta: Linha externa + padding interna
        verseLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 230), 1, true), // Visível na imagem 3
                new EmptyBorder(16, 16, 16, 16) // Padding
        ));
        main.add(verseLabel, BorderLayout.CENTER); // Visível na imagem 3

        // --- Rodapé (Footer) e Botão ---

        // O footerLabel deve ser criado para conter o link e o botão
        footerLabel = new JLabel("<html><a href=\"#\">Siga o Autor no Instagram</a></html>", SwingConstants.CENTER);
        footerLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Mãozinha ao passar o mouse

        // Adiciona um MouseListener para tratar o clique no link (simula um link)
        footerLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                try {
                    // Tenta abrir o link no navegador
                    Desktop.getDesktop().browse(new URI(authorSocialLink));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Não foi possível abrir o link: " + ex.getMessage());
                }
            }
        });

        // Cria e configura o botão
        nextButton = new JButton("Próximo Versículo >>"); // Assumindo este nome

        // Adiciona o ActionListener ao botão para que ele chame actionPerformed()
        nextButton.addActionListener(this);

        // Painel para organizar o botão e o link
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.add(footerLabel, BorderLayout.CENTER); // Link no centro/topo
        footerPanel.add(nextButton, BorderLayout.SOUTH); // Botão abaixo

        main.add(footerPanel, BorderLayout.SOUTH); // Adiciona o painel de rodapé ao main

        // Finaliza o Frame
        frame.add(main, BorderLayout.CENTER); // Visível na imagem 2
        frame.pack(); // Ajusta o tamanho da janela para caber todos os componentes
        frame.setVisible(true);
    }

    /**
     * Tratamento de Eventos (Obrigatório por implementar ActionListener).
     * Chamado quando o botão 'nextButton' é clicado.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            // Lógica para avançar para o próximo versículo
            index = (index + 1) % verses.size(); // Avança e volta para 0 no final da lista
            verseLabel.setText(verses.get(index)); // Atualiza o texto do JLabel
        }
    }

    /**
     * Método Main: Ponto de entrada da aplicação.
     */
    public static void main(String[] args) {
        // Garante que a GUI seja criada na Thread de Despacho de Eventos do Swing (EDT)
        SwingUtilities.invokeLater(() -> {
            new BiblieVerseApp();
        });
    }
}