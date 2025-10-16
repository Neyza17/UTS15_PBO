public class MainApp {
    public static void main(String[] args) {
        UserProfile profileEcha = new UserProfile(1, "1234", "Echa", 20, "echa@example.com", "ktp_echa.pdf");
        UserProfile profileSulis = new UserProfile(2, "admin", "Sulis", 30, "sulis@example.com", "id_admin.pdf");

        Customer customer1 = new Customer(profileEcha);
        Admin admin1 = new Admin(profileSulis);

        System.out.println("=== Simulasi Login ===");
        customer1.log_in(1, "1234");
        admin1.log_in(2, "admin");

        System.out.println("\n=== Proses Verifikasi Customer ===");
        customer1.apply_verification("ktp_echa");

        System.out.println("\n=== Admin Memverifikasi Customer ===");
        admin1.verify_user(customer1);

        System.out.println("\n=== Aktivitas Admin ===");
        admin1.add_vehicle("Mobil Avanza");
        admin1.update_vehicle_details(101);
        admin1.retrieve_complain();
    }
}