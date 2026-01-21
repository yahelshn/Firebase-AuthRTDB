package sc.example.firebasestart;

public class User {
    private String uid;
    private String name;

    public User(String uid, String name) {
        this.uid = uid;
        this.name = name;
    }

    public User() {
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
    }
}
