package clinicaveterinaria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {

    public static Connection conectar() {
        Connection conn = null;

        try {
            String url = "jdbc:mysql://localhost:3306/vetvida?useSSL=false&serverTimezone=UTC";
            String usuario = "root";
            String senha = "root";

            conn = DriverManager.getConnection(url, usuario, senha);

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar: " + erro.getMessage());
        }

        return conn;
    }
}