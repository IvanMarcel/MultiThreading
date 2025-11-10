public class Restoran {
    private boolean pesananSiap = false;
    private boolean pesananDibayar = false;

    // Sinkronisasi antara koki dan pelayan
    public synchronized void masakPesanan() {
        try {
            System.out.println("Koki: Mulai memasak pesanan...");
            Thread.sleep(2000); // simulasi waktu memasak
            pesananSiap = true;
            System.out.println("Koki: Pesanan sudah siap!");
            notifyAll(); // memberi tahu pelayan
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void antarPesanan() {
        try {
            while (!pesananSiap) {
                wait(); // menunggu pesanan siap
            }
            System.out.println("Pelayan: Mengantar pesanan ke pelanggan...");
            Thread.sleep(1500);
            System.out.println("Pelayan: Pesanan telah diantar!");
            pesananDibayar = true;
            notifyAll(); // memberi tahu kasir
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void prosesPembayaran() {
        try {
            while (!pesananDibayar) {
                wait(); // menunggu pesanan diantar
            }
            System.out.println("Kasir: Menerima pembayaran dari pelanggan...");
            Thread.sleep(1000);
            System.out.println("Kasir: Pembayaran selesai, terima kasih!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


