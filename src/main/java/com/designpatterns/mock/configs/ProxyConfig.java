package com.designpatterns.mock.configs;

import org.springframework.aop.framework.ProxyFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.designpatterns.mock.proxy.RetryAdvice;
import com.designpatterns.mock.services.WeatherService;
import com.designpatterns.mock.services.impl.WeatherServiceImpl;

@Configuration
public class ProxyConfig {

    @Bean
    @Primary
    public WeatherService weatherServiceProxy(WeatherServiceImpl target) {
        ProxyFactory proxyFactory = new ProxyFactory();
        proxyFactory.setTarget(target);
        proxyFactory.setInterfaces(WeatherService.class);
        proxyFactory.addAdvice(new RetryAdvice(5));
        return (WeatherService) proxyFactory.getProxy();
    }
}
