public class Compra {

    private Pagamento pagamento;

    public Compra(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void finalizarCompra(double valor) {
        pagamento.pagar(valor);
    }

}