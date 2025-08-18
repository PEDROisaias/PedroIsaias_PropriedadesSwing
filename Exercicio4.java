
import java.awt.FlowLayout;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.text.MaskFormatter;

public class Exercicio4 extends JFrame {

    public Exercicio4() throws Exception {
        super("Campo de datas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(200, 80);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JLabel dtNascimento = new JLabel("Data de nascimento");

        MaskFormatter mascara = new MaskFormatter("##/##/####");
        mascara.setPlaceholderCharacter('_');

        JFormattedTextField campoData = new JFormattedTextField(mascara);
        campoData.setColumns(0);

        add(dtNascimento);
        add(campoData);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new Exercicio4();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
