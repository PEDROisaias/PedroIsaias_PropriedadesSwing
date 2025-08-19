import java.awt.FlowLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class Exercicio7 extends JFrame {
    public Exercicio7() {
        // Config do frame
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Itens do combobox
        String[] paises = {"Brasil", "Argentina", "Chile"};

        // Criação combobox
        JComboBox<String> comboPaises = new JComboBox<>(paises);
        comboPaises.setSelectedItem("Argentina");

        // Criação lbl
        JLabel lblSelecionado = new JLabel("País Selecionado: Argentina");

        // Implementacao Itemlistener
        comboPaises.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e ) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String pais = (String) comboPaises.getSelectedItem();
                    lblSelecionado.setText("País selecionado: " + pais);
                }
            }
        });

        // Adicionando elementos no frame
        add(comboPaises);
        add(lblSelecionado);

        // tornando todos os elementos visiveis
        setVisible(true);

    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio7());
    }
}