public class Mobil extends Kendaraan {

    public Mobil(String noPlat, String merk, int tahun) {
        super(noPlat, merk, tahun, "Mobil");
    }

    public double hitungBiayaServis() {
        return 500000;
    }

    public double hitungBiayaServis(boolean denganCuci) {
        if (denganCuci) {
            return hitungBiayaServis() + 50000;
        } else {
            return hitungBiayaServis();
        }
    }
}