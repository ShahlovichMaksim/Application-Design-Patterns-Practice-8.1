public class UserRecord {
    public final String userId, name, city;
    public final double totalSpent;

    public UserRecord(String userId, String name, String city, double totalSpent) {
        this.userId = userId; this.name = name;
        this.city = city; this.totalSpent = totalSpent;
    }
    @Override public String toString() {
        return userId + " | " + name + " | " + city + " | " + totalSpent;
    }
}