package com.coditas.week_8_aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* com.coditas.week_8_aop.controller..*.*(..))")
    public void controllerMethods(){};

    @Before("controllerMethods()")
    public void logBeforeMethod(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info("API Called: {}() with arguments {}",methodName,args);
    }

    @AfterReturning("controllerMethods()")
    public void logAfterMethod(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        logger.info("API Completed: {}()",methodName);
    }



}
