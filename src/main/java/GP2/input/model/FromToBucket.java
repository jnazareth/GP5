package GP2.input.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FromToBucket {
    private int count;
    private final List<FromToEntry> entries = new ArrayList<>();

    public FromToBucket() {
    }

    public FromToBucket(FromToEntry entry) {
        add(entry);
    }

    public void add(FromToEntry entry) {
        entries.add(new FromToEntry(entry));
    }

    public List<FromToEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public List<FromToEntry> getMutableEntries() {
        return entries;
    }

    public Double getTotalAmount() {
        Double total = 0d;
        for (FromToEntry entry : entries) {
            if (entry.getAmount() != null) {
                total += entry.getAmount();
            }
        }
        return total;
    }

    public int getNullAmountCount() {
        int count = 0;
        for (FromToEntry entry : entries) {
            if (entry.getAmount() == null) {
                count++;
            }
        }
        return count;
    }

    public int size() {
        return entries.size();
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}