public final class AppConfig {
    public final int maxRetries = 3;
    public final boolean emailEnabled = true;
    public final boolean smsEnabled = true;
    private AppConfig() {}
    // TODO 2a: ndaj një instancë.
    public static AppConfig getInstance() { return new AppConfig(); }
}
