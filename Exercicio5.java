import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;


public class Exercicio5 extends JFrame {
    public Exercicio5 () {
        super("Generos");
        // Config do frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        // criacao e config do painel
        JPanel painel = new JPanel();
        Border borda = BorderFactory.createTitledBorder("Selecione o gênero:");
        painel.setBorder(borda);

        // criacao botoes de selecao
        JRadioButton radioButton1 = new JRadioButton("Masculino");
        JRadioButton radioButton2 = new JRadioButton("Feminino");
        JRadioButton radioButton3 = new JRadioButton("Outro");

        // criacao campo de txt
        JTextField campoGenero = new JTextField(12);
        campoGenero.setEnabled(false);

        // criacao btn
        JButton btnConfirmar = new JButton("Confirmar");

        // criacao de grupo de botao (habilita a selecao de apenas uma opcao)
        ButtonGroup buttongroup = new ButtonGroup();
        buttongroup.add(radioButton1);
        buttongroup.add(radioButton2);
        buttongroup.add(radioButton3);

        // criacao lbl
        JLabel lblGenero = new JLabel("Gênero escolhido: ");

        // adiciona elementos ao painel
        painel.add(radioButton1);
        painel.add(radioButton2);
        painel.add(radioButton3);
        painel.add(campoGenero);

        // acao de botao para habilitar o campo de txt
        radioButton3.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                campoGenero.setEnabled(radioButton3.isSelected());
            }
        }); 

        // acao de botao para exibir o genero selecionado
        btnConfirmar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String generoEscolhido = "";
                if (radioButton1.isSelected()) {
                    generoEscolhido = "Masculino";
                } else if (radioButton2.isSelected()) {
                    generoEscolhido = "Feminino";
                } else if (radioButton3.isSelected()) {
                    generoEscolhido = campoGenero.getText().toUpperCase();
                }
                    lblGenero.setText("Gênero escolhido: " + generoEscolhido.toUpperCase());
            }
        });
        
        // adiciona elementos no frame
        add(painel);
        add(btnConfirmar);
        add(lblGenero);
         
        // torna todos elementos visiveis
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio5());
    }
}