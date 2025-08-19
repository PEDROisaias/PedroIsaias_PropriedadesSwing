import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.SwingUtilities;

public class Exercicio6 extends JFrame{
    
    public Exercicio6() {
        super("Split");
        // criacao e config do frame
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout());

        // criacao do painel esquerdo
        JPanel leftPainel = new JPanel();
        leftPainel.add(new JLabel("Esquerda"));
        leftPainel.setBackground(Color.RED);

        // criacao do painel direito
        JPanel rightPainel = new JPanel();
        rightPainel.add(new JLabel("Direita"));
        rightPainel.setBackground(Color.BLUE);
        
        // criacao da divisao de frames
        JSplitPane telaDividida = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPainel, rightPainel);

        // posicao da divisao de frames (define a posicao do divisor que separa dois componentes)
        telaDividida.setDividerLocation(0.40);

        // Adicionando elementos no frame
        add(telaDividida);

        // tornando todos os elementos visiveis
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio6());
    }
}
