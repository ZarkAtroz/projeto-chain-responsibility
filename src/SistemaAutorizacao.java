public class SistemaAutorizacao {

    public static absHandler getCadeiaAutorizacao() {
        // 1. Instanciar os handlers concretos
        absHandler comprador = new compradorHandler();
        absHandler gerente = new gerenteHandler();
        absHandler diretor = new diretorHandler();

        // 2. Montar a cadeia (encadeamento)
        comprador.setNextHandle(gerente);
        gerente.setNextHandle(diretor);

        // 3. Retornar *apenas* o início da cadeia.
        return comprador;
    }
}