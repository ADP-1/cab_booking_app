public class User {
    String name;
    String email;
    long mobile;


    public User(String name, String email, long mobile) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }


    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}

// take driving licence from driver
