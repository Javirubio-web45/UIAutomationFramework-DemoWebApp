package drivers;

public class DriverFactory {
    public static Browser chooseBrowser(String browser){
        browser = browser == null ? "" : browser.trim().toLowerCase();
        switch (browser){
            case("chrome"):
                return new Chrome();
            case("firefox"):
                return new Firefox();
            case("edge"):
                return new Edge();
            default:
                throw new IllegalArgumentException("Browser not found " + browser);
        }
    }
}
