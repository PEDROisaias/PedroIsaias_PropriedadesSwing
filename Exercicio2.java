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
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        JPanel painel1 = new JPanel();
        painel1.add(new JLabel("Bem-Vinfo às Configurações!"));
        tabbedPane.addTab("Configurações", painel1);


        JPanel painel2 = new JPanel();
        painel2.add(new JTextField("Nome"));
        painel2.setBackground(Color.BLUE);
        Icon iconePerfil = UIManager.getIcon("OptionPane.informationIcon");
        
        tabbedPane.addTab("Perfil", iconePerfil, painel2);
        

        
        JPanel painel3 = new JPanel();
        painel3.add(new JTextArea("Digite suas dúvidas aqui"));
        tabbedPane.addTab("Ajuda", painel3);

        add(tabbedPane);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio2());
    }
}
