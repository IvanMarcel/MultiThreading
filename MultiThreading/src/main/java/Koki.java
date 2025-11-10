public class Koki extends Thread{
    private Restoran restoran;

    public Koki(Restoran restoran) {
        this.restoran = restoran;
    }

    public void run() {
        restoran.masakPesanan();
    }
}
