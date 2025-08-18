import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingUtilities;


public class Exercicio5 extends JFrame {
    public Exercicio5 () {
        super("Generos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JPanel painelzinho = new JPanel();

        JRadioButton radioButton1 = new JRadioButton("Feminina");
        JRadioButton radioButton2 = new JRadioButton("Masculino");
        JRadioButton radioButton3 = new JRadioButton("Outro");

        ButtonGroup buttongroup = new ButtonGroup();

        buttongroup.add(radioButton1);
        buttongroup.add(radioButton2);
        buttongroup.add(radioButton3);

        add(radioButton1);

        buttongroup.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            
            }
        })

        add(painelzinho);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio5());
    }
}