package context;

import java.time.Instant;

public final class TestSession {

    private static final TestSession INSTANCE = new TestSession();

    private final String environment;
    private final Instant startTime;

    private TestSession() {
        this.environment = System.getProperty("env", "dev");
        this.startTime = Instant.now();
    }

    public static TestSession getInstance() {
        return INSTANCE;
    }

    public String getEnvironment() {
        return environment;
    }

    public Instant getStartTime() {
        return startTime;
    }
}
