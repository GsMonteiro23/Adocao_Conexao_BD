import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        JFrame tela = new JFrame("CADASTRO PARA ADOÇÃO");
        tela.setSize(800, 850);
        tela.setLayout(null);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelNome = new JLabel("Nome");
        labelNome.setBounds(20, 50, 150, 40);
        tela.add(labelNome);

        JTextField inputNome = new JTextField();
        inputNome.setBounds(20, 80, 200, 30);
        tela.add(inputNome);

        JLabel labelIdade = new JLabel("IDADE");
        labelIdade.setBounds(20, 150, 150, 30);
        tela.add(labelIdade);

        JTextField inputIdade = new JTextField();
        inputIdade.setBounds(20, 200, 200, 30);
        tela.add(inputIdade);


        JLabel labelTipo = new JLabel("TIPO");
        labelTipo.setBounds(20, 250, 150, 30);
        tela.add(labelTipo);

        JComboBox<Tipo> comboTipo = new JComboBox<>(Tipo.values());
        comboTipo.setBounds(20, 280, 150, 30);
        tela.add(comboTipo);

        JLabel labelRaca = new JLabel("RAÇA");
        labelRaca.setBounds(20, 340, 150, 30);
        tela.add(labelRaca);

        JTextField inputRaca = new JTextField();
        inputRaca.setBounds(20, 370, 200, 30);
        tela.add(inputRaca);

        JLabel labelEndereco = new JLabel("Endereço");
        labelEndereco.setBounds(20, 430, 150, 30);
        tela.add(labelEndereco);

        JTextField inputEndereco = new JTextField();
        inputEndereco.setBounds(20, 460, 200, 30);
        tela.add(inputEndereco);


        JLabel labelTelefone = new JLabel("Telefone");
        labelTelefone.setBounds(20, 520, 150, 30);
        tela.add(labelTelefone);

        JTextField inputTelefone = new JTextField();
        inputTelefone.setBounds(20, 550, 200, 30);
        tela.add(inputTelefone);

        JButton buttonEnviar = new JButton("Enviar");
        buttonEnviar.setBounds(20, 620, 250, 50);
        tela.add(buttonEnviar);

        buttonEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {


                String sql = "INSERT INTO pets(nome, idade, tipo, raca, endereco, telefone) VALUES (?, ?, ?, ?, ?, ?)";


                try (Connection conexao = Conexao.conectar();
                     PreparedStatement ps = conexao.prepareStatement(sql)) {

                    ps.setString(1, inputNome.getText());
                    ps.setString(2, inputIdade.getText());
                    ps.setString(3, comboTipo.getSelectedItem().toString());
                    ps.setString(4, inputRaca.getText());
                    ps.setString(5, inputEndereco.getText());
                    ps.setString(6, inputTelefone.getText());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(tela, "Pet cadastrado com sucesso!");


                    inputNome.setText("");
                    inputIdade.setText("");
                    inputRaca.setText("");
                    inputEndereco.setText("");
                    inputTelefone.setText("");

                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(tela, "Erro ao salvar no banco: " + ex.getMessage());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        tela.setVisible(true);
    }
}