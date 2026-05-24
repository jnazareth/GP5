package GP2.input.model;

public class FromToEntry {
    private String name;
    private Double amount;

    public FromToEntry(String name, Double amount) {
        this.name = name;
        this.amount = amount;
    }

    public FromToEntry(FromToEntry other) {
        this.name = other.name;
        this.amount = other.amount;
    }

    public String getName() {
        return name;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public boolean hasAmount() {
        return amount != null;
    }

    public boolean hasName() {
        return name != null && !name.isBlank();
    }

    @Override
    public String toString() {
        return "FromToEntry[" + name + ", " + amount + "]";
    }
}