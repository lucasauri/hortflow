import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class  teste {
    public static void main(String[] args) {
        System.out.println("Teste de conexão!");
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    public void testDatabaseConnection{
        assertNotNull(jdbcTemplate);
        try {
            // Executa uma consulta simples para verificar a conexão
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            assertNotNull(result);
        } catch (Exception e) {
            System.err.println("Erro na conexão com o banco de dados: " + e.getMessage());
            throw e;
        }
        System.out.println("Conexão com o banco de dados estabelecida com sucesso!");
    }
}