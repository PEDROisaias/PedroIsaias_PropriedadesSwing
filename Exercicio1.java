
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;

public class Exercicio1 extends JFrame {

    public Exercicio1() {
        super("Painel de Controle!");
        // criacao e config do frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 900);
        setLocationRelativeTo(null);

        // criacao e config do painel
        JPanel painel = new JPanel();
        painel.setBackground(Color.GREEN);
        Border borda = BorderFactory.createTitledBorder("Painel de Controle");
        painel.setBorder(borda);

        // criacao de btn
        JButton btn = new JButton("Clique Aqui");

        // acao do btn para mudar de cor
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                painel.setBackground(Color.YELLOW);
            }
        });

        // Adicionando elementos no frame
        painel.add(btn);
        add(painel);

        // tornando todos os elementos visiveis
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio1());
    }
}