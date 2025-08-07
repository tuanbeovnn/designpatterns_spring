package com.designpatterns.mock.proxy;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class RetryAdvice implements MethodInterceptor {

    private final int maxRetries;

    public RetryAdvice(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        int attempt = 0;
        Throwable last = null;
        while (attempt < maxRetries) {
            try {
                return invocation.proceed();
            } catch (Throwable ex) {
                last = ex;
                attempt++;
                System.out.println("Retry " + attempt + " for " + invocation.getMethod().getName());
                if (attempt < maxRetries) {
                    Thread.sleep(500);
                }
            }
        }
        throw last;
    }
}
