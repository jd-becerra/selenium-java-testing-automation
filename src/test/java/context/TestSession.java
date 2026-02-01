package context;

import java.time.Instant;

/**
 * Singleton holding metadata for the current test session.
 *
 * This class provides access to the execution environment
 * and the session start time.
 */
public final class TestSession {

    private static final TestSession INSTANCE = new TestSession();

    private final String environment;
    private final Instant startTime;

    /**
     * Creates and initializes the test session.
     */
    private TestSession() {
        this.environment = System.getProperty("env", "dev");
        this.startTime = Instant.now();
    }

    /**
     * Returns the singleton test session instance (method is synchronized
     * for multiple threads).
     *
     * @return TestSession instance
     */
    public static synchronized TestSession getInstance() {
        return INSTANCE;
    }

    /**
     * Returns the current execution environment.
     *
     * @return Environment name
     */
    public synchronized String getEnvironment() {
        return environment;
    }

    /**
     * Returns the test session start time.
     *
     * @return Session start timestamp
     */
    public synchronized Instant getStartTime() {
        return startTime;
    }
}
