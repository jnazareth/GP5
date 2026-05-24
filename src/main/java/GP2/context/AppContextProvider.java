package GP2.context;

public class AppContextProvider {
    private static volatile AppContext instance;

    private AppContextProvider() {}

    public static void init(AppContext ctx) {
        if (instance != null) throw new IllegalStateException("Already initialized");
        instance = ctx;
    }

    public static AppContext instance() {
        AppContext ctx = instance;
        if (ctx == null) throw new IllegalStateException("Not initialized");
        return ctx;
    }
}
