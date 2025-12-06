public class TestaConexao {
    public static void main(String[] args) {
        ConnectionFactory factory = new ConnectionFactory();
        if (factory.obtemConexao() != null) {
            System.out.println("Conexão bem-sucedida!");
        } else {
            System.out.println("Falha na conexão.");
        }
    }
}
