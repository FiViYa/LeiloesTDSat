
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        
        try {                   
            conn = DriverManager.getConnection("jdbc:mysql://localhost/uc11?user=root&password=Fil159000@#");          
        } catch (SQLException erro){
            JOptionPane.showMessageDialog(null, "Não foi possível conectar ao banco de dados!\n"
                    + erro.getMessage(), "Erro", 0);
        }
        return conn;
    }    
}