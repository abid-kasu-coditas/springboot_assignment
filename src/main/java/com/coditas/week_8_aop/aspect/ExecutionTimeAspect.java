package com.coditas.week_8_aop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionTimeAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExecutionTimeAspect.class);

    @Pointcut("execution(* com.coditas.week_8_aop.controller.*.*(..)) || execution(* com.coditas.week_8_aop.service.*.*(..))")
    public void appMethods(){}

    @Around("appMethods()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable{
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis()-start;
        String methodName = joinPoint.getSignature().getName();
        logger.info("Method {} executed in {} ms",methodName,elapsed);
        return result;
    }


}
