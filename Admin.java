public class Admin extends User {

    public Admin(UserProfile profile) {
        super(profile);
    }

    public void update_vehicle_details(int vehicle_id) {
        System.out.println("Detail kendaraan dengan ID " + vehicle_id + " telah diperbarui.");
    }

    public void add_vehicle(String vehicle) {
        System.out.println("Kendaraan baru ditambahkan : " + vehicle);
    }

    public void retrieve_complain() {
        System.out.println("Menampilkan daftar laporan pelanggan...");
    }

    public void verify_user(Customer customer) {
        if (!customer.get_verification_status()) {
            System.out.println("Memverifikasi akun milik : " + customer.profile.get_name());
            
            customer.apply_verification("verified_document");
            
        } else {
            System.out.println("Akun sudah terverifikasi sebelumnya.");
        }
    }
}