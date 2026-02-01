package listeners;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;
import org.testng.internal.annotations.DisabledRetryAnalyzer;
import utils.Log;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * TestNG annotation transformer that automatically attaches a retry analyzer
 * to all test methods. This is useful to handle flaky tests by retrying
 * them a configurable number of times.
 */
public class RetryTransformer implements IAnnotationTransformer {
    /**
     * Transforms each test annotation before TestNG executes the test.
     *
     * This method checks if the test already has a retry analyzer. If not,
     * or if it has the default DisabledRetryAnalyzer, it sets a
     * {@link RetryAnalyzer} to handle retries.
     *
     * @param annotation     The TestNG test annotation to potentially modify
     * @param testClass      The test class (may be null if not a class-level annotation)
     * @param testConstructor The test constructor (if the annotation is on a constructor)
     * @param testMethod     The test method (if the annotation is on a method)
     */
    @Override
    public void transform(
        ITestAnnotation annotation,
        Class testClass,
        Constructor testConstructor,
        Method testMethod
    ) {
        Log.info("RetryTransformer loaded, class: " + annotation.getRetryAnalyzerClass());
        if ( annotation.getRetryAnalyzerClass() == null ||
            annotation.getRetryAnalyzerClass() == DisabledRetryAnalyzer.class
        ) {
            annotation.setRetryAnalyzer(RetryAnalyzer.class);
        }
    }
}