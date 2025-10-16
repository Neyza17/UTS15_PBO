public class User {
    protected UserProfile profile;
    protected boolean loggedIn = false;

    public User(UserProfile profile) {
        this.profile = profile;
    }

    public boolean log_in(int user_id, String password) {
        if (profile.get_User_id() == user_id && profile.get_password().equals(password)) {
            loggedIn = true;
            System.out.println("Login berhasil. Selamat datang, " + profile.get_name() + "!");
            return true;
        } else {
            System.out.println("Login gagal. ID atau Password salah.");
            return false;
        }
    }

    public void recover_password() {
        System.out.println("Password telah dikirim ke email : " + profile.get_email());
    }

    public void log_out() {
        loggedIn = false;
        System.out.println("Anda telah logout.");
    }
}