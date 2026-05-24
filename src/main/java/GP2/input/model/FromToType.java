package GP2.input.model;

public enum FromToType {
    REMAINDER("rem", "_rem"),
    ALL("all", "_all"),
    INDIVIDUAL("indiv", "_indiv"),
    UNKNOWN("unknown", "_unknown");

    private final String token;
    private final String key;

    FromToType(String token, String key) {
        this.token = token;
        this.key = key;
    }

    public String getToken() {
        return token;
    }

    public String getKey() {
        return key;
    }
}