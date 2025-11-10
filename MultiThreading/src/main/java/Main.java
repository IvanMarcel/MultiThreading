
public class Main {
    public static void main(String[] args) {
        Restoran restoran = new Restoran();

        Koki koki = new Koki(restoran);
        Pelayan pelayan = new Pelayan(restoran);
        Kasir kasir = new Kasir(restoran);

        koki.start();
        pelayan.start();
        kasir.start();
        }
}