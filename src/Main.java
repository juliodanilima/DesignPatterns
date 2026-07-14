//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Compra compraPix = new Compra(new Pix());
        compraPix.finalizarCompra(150.00);

        Compra compraCartao = new Compra(new CartaoCredito());
        compraCartao.finalizarCompra(300.00);

    }

}