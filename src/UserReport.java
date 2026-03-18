import java.util.*;
public class UserReport implements IReport {
    private final List<UserRecord> data;

    public UserReport() {
        data = new ArrayList<>(Arrays.asList(
                new UserRecord("U-001", "Иван Новицкий",    "Москва", 120000),
                new UserRecord("U-002", "Анна Сидр",  "Алматы",  85000),
                new UserRecord("U-003", "Петя Козлов",    "СПб",     45000),
                new UserRecord("U-004", "Санька Бузулуцкий",  "Гонконг", 200000),
                new UserRecord("U-005", "Сергей Кармов", "Актау",  30000)
        ));
    }
    public UserReport(List<UserRecord> data) { this.data = data; }
    public List<UserRecord> getData() { return data; }

    @Override public String generate() {
        StringBuilder sb = new StringBuilder("ОТЧЁТ ПО ПОЛЬЗОВАТЕЛЯМ\nID | Имя | Город | Потрачено\n");
        data.forEach(r -> sb.append(r).append("\n"));
        return sb.append("Итого: ").append(data.size()).append(" строк").toString();
    }
}
