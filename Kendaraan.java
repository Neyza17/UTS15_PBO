public class Kendaraan {
    private String noPlat;
    private String merk;
    private int tahun;
    private String jenis;

    public Kendaraan(String noPlat, String merk, int tahun, String jenis) {
        this.noPlat = noPlat;
        this.merk = merk;
        this.tahun = tahun;
        this.jenis = jenis;
    }

    public void tampilData() {
        System.out.println("No Plat : " + noPlat);
        System.out.println("Merk : " + merk);
        System.out.println("Tahun : " + tahun);
        System.out.println("Jenis : " + jenis);
    }

    public double hitungBiayaServis() {
        return 0;
    }

    public double hitungBiayaServis(boolean denganCuci) {
        return hitungBiayaServis();
    }
}