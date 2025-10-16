public class Customer extends User {
    private boolean verification_status = false;

    public Customer(UserProfile profile) {
        super(profile);
    }

    public boolean get_verification_status() {
        return verification_status;
    }

    public void apply_verification(String doc) {
    if (!doc.contains(".")) {
        doc += ".pdf";
    }

    System.out.println("Mengirim dokumen verifikasi : " + doc);
    verification_status = true;
    System.out.println("Akun telah diverifikasi : " + verification_status);
    }
}