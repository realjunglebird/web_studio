package java_edition.src.ru.webstudio.model;

public class Client {
    private final int id;
    private final String name;
    private final String contactPerson;
    private final String email;
    private final String phone;

    public Client(int id, String name, String contactPerson, String email, String phone) {
        this.id = id;
        this.name = name;
        this.contactPerson = contactPerson;
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getContactPerson() { return contactPerson; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
