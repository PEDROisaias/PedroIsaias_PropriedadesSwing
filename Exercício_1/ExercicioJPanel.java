package Exercício_1;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;

public class ExercicioJPanel extends JFrame {
    
    public ExercicioJPanel() {
        super("Painel de Controle!");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200,900);
        setLocationRelativeTo(null);
        

        JPanel painel = new JPanel();

        painel.setSize(200,100);
        painel.setBackground(Color.GREEN);
        

       Border borda = BorderFactory.createTitledBorder("Painel de Controle");
       painel.setBorder(borda);

       JButton btn = new JButton("Clique Aqui");

       btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                painel.setBackground(Color.YELLOW);
            }
       });

       painel.add(btn);
       add(painel);

       setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExercicioJPanel());
    }
}