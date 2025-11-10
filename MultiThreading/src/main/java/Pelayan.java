public class Pelayan extends Thread{
    private Restoran restoran;

    public Pelayan(Restoran restoran) {
        this.restoran = restoran;
    }

    public void run() {
        restoran.antarPesanan();
    }
}
