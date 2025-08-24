public class AccountInfo {
    private String name;
    private int id;

    AccountInfo(String name) {
        this.name = name;
        this.id = BankSystem.lastId+1;
    }

    <T>AccountInfo(String name, T id) {
        this.name = name;
        if (id instanceof String) {
            this.id = Integer.parseInt((String)id);
        } else if (id instanceof Integer) {
            this.id = (Integer)id;
        } else {
            this.id = BankSystem.lastId+1;
        }
    }

    public String getName() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }
}
