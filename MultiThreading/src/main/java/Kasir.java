public class Kasir extends Thread{
    private Restoran restoran;

    public Kasir(Restoran restoran) {
        this.restoran = restoran;
    }

    public void run() {
        restoran.prosesPembayaran();
    }
}
