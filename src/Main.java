public class Main {
    public static void main(String[] args) {

        // O programador de borda (cliente) agora só conhece
        // a classe de nível mais alto (absHandler) e a Factory.
        // Ele não sabe (e não precisa saber) a sequência
        // ou quais classes concretas existem.
        absHandler sistema = SistemaAutorizacao.getCadeiaAutorizacao();

        System.out.println("--- Testes da Cadeia de Autorização ---");

        // Teste 1: Valor baixo (Deve ser tratado pelo Comprador)
        double valor1 = 500.00;
        System.out.println("\nTestando valor: " + valor1);
        sistema.handleRequest(valor1);

        // Teste 2: Valor médio (Deve ser tratado pelo Gerente)
        double valor2 = 10000.00;
        System.out.println("\nTestando valor: " + valor2);
        sistema.handleRequest(valor2);

        // Teste 3: Valor alto (Deve ser tratado pelo Diretor)
        double valor3 = 100000.00;
        System.out.println("\nTestando valor: " + valor3);
        sistema.handleRequest(valor3);

        // Teste 4: Valor no limite do comprador (Deve ser tratado pelo Comprador)
        double valor4 = 1000.00;
        System.out.println("\nTestando valor: " + valor4);
        sistema.handleRequest(valor4);

        // Teste 5: Valor no limite do gerente (Deve ser tratado pelo Gerente)
        double valor5 = 50000.00;
        System.out.println("\nTestando valor: " + valor5);
        sistema.handleRequest(valor5);
    }
}