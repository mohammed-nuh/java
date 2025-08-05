final class Configuration {
    private final String url;
    private final int port;

    public Configuration(String url, int port) {
        this.url = url;
        this.port = port;
    }

    public String getUrl() {
        return url;
    }

    public int getPort() {
        return port;
    }
}

// The following class will cause a compile-time error because Configuration is
// final and cannot be subclassed
// class ExtendedConfiguration extends Configuration {
// public ExtendedConfiguration(String url, int port) {
// super(url, port);
// }
// }

public class FinalClassDemo {
    public static void main(String[] args) {
        Configuration config = new Configuration("http://example.com", 8080);
        // config.url = "http://example2.com";

        System.out.println("URL: " + config.getUrl());
        System.out.println("Port: " + config.getPort());
    }
}