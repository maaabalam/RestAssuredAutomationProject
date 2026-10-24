package com.api.listners;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

// This implements IAnnotationTransformer, which is fully supported by the XML listeners tag
public class AnnotationTransformListner implements IAnnotationTransformer {
    
    @Override
    public void transform(ITestAnnotation annotation, Class testClass, 
                          Constructor testConstructor, Method testMethod) {
        // This injects the inner retry logic into every test automatically
        annotation.setRetryAnalyzer(RetryAnalyzerListner.class);
    }
}
