public sealed class AppConfig
{
    private AppConfig() { }
    public int MaxRetries => 3;
    public bool EmailEnabled => true;
    public bool SmsEnabled => true;

    // TODO 2a: ruaj të njëjtën instancë.
    public static AppConfig GetInstance() => new AppConfig();
}
