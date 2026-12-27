public final class AppConfig {
    public final int maxRetries = 3;
    public final boolean emailEnabled = true;
    public final boolean smsEnabled = true;
    private AppConfig() {}
    private static final AppConfig INSTANCE = new AppConfig();
    public static AppConfig getInstance() { return INSTANCE ; }
}
