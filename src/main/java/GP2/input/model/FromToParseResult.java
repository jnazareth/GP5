package GP2.input.model;

import java.util.EnumMap;

public class FromToParseResult {
    private final EnumMap<FromToType, FromToBucket> buckets =
            new EnumMap<>(FromToType.class);

    public FromToBucket getBucket(FromToType type) {
        return buckets.get(type);
    }

    public EnumMap<FromToType, FromToBucket> getBuckets() {
        return buckets;
    }

    public void add(FromToType type, FromToEntry entry) {
        buckets.computeIfAbsent(type, t -> new FromToBucket()).add(entry);
    }

    public Double getTotalAmount(FromToType type) {
        FromToBucket bucket = buckets.get(type);
        return bucket == null ? 0d : bucket.getTotalAmount();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (FromToType type : buckets.keySet()) {
            sb.append(type).append(": ").append(buckets.get(type)).append(System.lineSeparator());
        }
        return sb.toString();
    }    
}