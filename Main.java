import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Main {
    private static ArrayList<Jogo> jogos = new ArrayList<>();

    public static void main(String[] args){
        JFrame f = new JFrame("Controle de Jogos");
        f.setSize(400,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());

        JTextField nome = new JTextField(10);
        JTextField cat = new JTextField(10);
        JButton add = new JButton("Cadastrar");
        JTextArea area = new JTextArea(10,30);

        add.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Jogo j = new Jogo(nome.getText(), cat.getText());
                jogos.add(j);
                area.setText(listar());
            }
        });

        f.add(new JLabel("Nome:"));
        f.add(nome);
        f.add(new JLabel("Categoria:"));
        f.add(cat);
        f.add(add);
        f.add(new JScrollPane(area));

        f.setVisible(true);
    }

    private static String listar(){
        StringBuilder sb = new StringBuilder();
        for (Jogo j : jogos)
            sb.append(j.toString() + " - " + (j.isEmprestado() ? "Emprestado" : "Disponível") + "\n");
        return sb.toString();
    }

}
