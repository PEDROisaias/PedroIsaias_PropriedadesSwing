
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Exercicio3 extends JFrame {
    public Exercicio3() {
        super("Exemplo JTabbedPane");
        // criacao e config do frame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        // criacao e config da area de txt
        JTextArea textoJiraya = new JTextArea(10, 30);
        textoJiraya.setText(
                "Java Swing é usado para interfaces gráficas. O Java Swing é um kit de ferramentas de interface gráfica de usuário (GUI) que faz parte do Java Foundation Classes (JFC). Diferente do seu antecessor, o AWT (Abstract Window Toolkit), o Swing se destaca por ser um conjunto de componentes leves, ou seja, eles são totalmente escritos em Java e não dependem dos recursos nativos do sistema operacional para serem renderizados. Isso confere ao Swing a grande vantagem de ser multiplataforma, garantindo que a aplicação tenha a mesma aparência e comportamento em diferentes sistemas operacionais.Com uma rica variedade de componentes, o Swing permite aos desenvolvedores criar interfaces robustas e visualmente atraentes. Botões, caixas de texto, rótulos, listas, tabelas, e até mesmo barras de progresso e menus são facilmente construídos e gerenciados. A arquitetura de manipulação de eventos do Swing é intuitiva, permitindo que as ações do usuário, como cliques de mouse e digitação, sejam capturadas e processadas de forma eficiente. Apesar do surgimento de frameworks mais modernos, o Swing continua sendo uma ferramenta relevante, especialmente para a criação de aplicações desktop empresariais. Sua maturidade, vasta documentação e a grande comunidade de desenvolvedores garantem que ele seja uma escolha sólida para projetos que demandam uma interface de usuário rica e funcional em ambientes de desktop");
        textoJiraya.setFont(new Font("Arial", Font.PLAIN, 12));
        textoJiraya.setBackground(Color.lightGray);
        textoJiraya.setLineWrap(true);
        textoJiraya.setWrapStyleWord(true);

        // criacao de scroll (se torna necessario pois o texto ultrapassa o tamanho do componente)
        JScrollPane scrollPane = new JScrollPane(textoJiraya);

        // adiciona os elementos ao frame
        add(scrollPane);

        // Torna todos os elementos visiveis
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio3());
    }
}