public class Motor extends Kendaraan {

    public Motor(String noPlat, String merk, int tahun) {
        super(noPlat, merk, tahun, "Motor");
    }

    public double hitungBiayaServis() {
        return 250000;
    }

    public double hitungBiayaServis(boolean denganCuci) {
        if (denganCuci) {
            return hitungBiayaServis() + 50000;
        } else {
            return hitungBiayaServis();
        }
    }
}