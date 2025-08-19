
import java.awt.FlowLayout;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.text.MaskFormatter;

public class Exercicio4 extends JFrame {

    public Exercicio4() throws Exception {
        super("Campo de datas");
        // criacao e config do frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(200, 80);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        // criacao lbl de nascimento
        JLabel dtNascimento = new JLabel("Data de nascimento");

        // criacao de mascara de formatacao (deine o formato da entrada de texto atraves de caracteres especiais representando alguns tipos de entrada)
        MaskFormatter mascara = new MaskFormatter("##/##/####");
        mascara.setPlaceholderCharacter('_');

        // criacao de campo de txt com a formatacao da mascara
        JFormattedTextField campoData = new JFormattedTextField(mascara);
        campoData.setColumns(0); //ajusta a largura do campo de txt

        // adiciona os elementos ao frame
        add(dtNascimento);
        add(campoData);

        // Torna todos os elementos visiveis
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
