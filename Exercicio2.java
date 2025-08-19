import java.awt.Color;
import javax.swing.Icon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Exercicio2 extends JFrame {

    public Exercicio2() {
        super("Exemplo JTabbedPane");
        // criacao e config do frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        // criacao de tabbedPane
        JTabbedPane tabbedPane = new JTabbedPane();

        // criacao e config da primeira aba
        JPanel painel1 = new JPanel();
        painel1.add(new JLabel("Bem-Vinfo às Configurações!"));
        tabbedPane.addTab("Configurações", painel1);

        // criacao e config da segunda aba
        JPanel painel2 = new JPanel();
        painel2.add(new JTextField("Nome"));
        painel2.setBackground(Color.BLUE);
        Icon iconePerfil = UIManager.getIcon("OptionPane.informationIcon");
        tabbedPane.addTab("Perfil", iconePerfil, painel2);
        
        // criacao e config da terceira aba
        JPanel painel3 = new JPanel();
        painel3.add(new JTextArea("Digite suas dúvidas aqui"));
        tabbedPane.addTab("Ajuda", painel3);

       // Adicionando elementos no frame 
        add(tabbedPane);

        // tornando todos os elementos visiveis
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio2());
    }
}
