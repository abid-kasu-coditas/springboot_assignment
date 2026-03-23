package com.coditas.week_8_aop.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

@Aspect
@Component
public class ValidationAspect {

    private static final Logger logger = LoggerFactory.getLogger(ValidationAspect.class);

    private static final Set<String> VALID_PRIORITIES= Set.of("LOW","MEDIUM","HIGH");
    private static final Set<String> VALID_STATUS=Set.of("ASSIGNED","IN_PROGRESS","COMPLETED");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Before("execution(* com.coditas.week_8_aop.controller.TaskController.getTasksByStatus(..)) || "+"execution(* com.coditas.week_8_aop.controller.TaskController.updateTaskStatus(..))")
    public void validateTaskStatus(JoinPoint joinPoint){
        Object[] args = joinPoint.getArgs();
        String methodName = joinPoint.getSignature().getName();
        if(methodName.equals("getTasksByStatus")){
            String status = (String) args[0];
            validateStatusValue(status);
        }
        if(methodName.equals("updateTaskStatus")){
            Map<String, String> body = (Map<String, String>) args[1];
            String status = body.get("status");
            validateStatusValue(status);
        }
    }

    @Before("execution(* com.coditas.week_8_aop.controller.TaskController.getTasksByPriority(..)) ||"+"execution(* com.coditas.week_8_aop.controller.TaskController.updateTaskPriority(..))")
    public void validatePriority(JoinPoint joinPoint){
        Object[] args = joinPoint.getArgs();
        String methodName = joinPoint.getSignature().getName();

        if(methodName.equals("getTasksByPriority")){
            String priority = (String) args[0];
            validatePrioritiesValue(priority);
        }
        if(methodName.equals("updateTaskPriority")){
            Map<String,String> body = (Map<String,String>) args[1];
            String priority = body.get("priority");
            validatePrioritiesValue(priority);
        }

    }
    @Before("execution(* com.coditas.week_8_aop.controller.TaskController.getTasksByEmployeeEmail(..))")
    public void validateEmail(JoinPoint joinPoint){
        Object[] args= joinPoint.getArgs();
        String email = (String) args[0];
        if(!EMAIL_PATTERN.matcher(email).matches()){
            logger.warn("Invalid email format: {}", email);
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
        logger.info("Email validation passed for: {}", email);
    }


    private void validateStatusValue(String status){
        if(status==null || !VALID_STATUS.contains(status.toUpperCase())){
            logger.warn("Invalid Status value {}",status);
            throw new IllegalArgumentException("INVALID STATUS "+status+"VALID STATUS ARE:"+VALID_STATUS);
        }
        logger.info("STATUS IS VALID {}",status);
    }

    private void validatePrioritiesValue(String priority){
        if(priority==null || !VALID_PRIORITIES.contains(priority.toUpperCase())){
            logger.warn("INVALID Priorities value {}",priority);
            throw new IllegalArgumentException("INVALID PRIORITY"+priority+"VALID PIRORITY ARE"+VALID_PRIORITIES);
        }
        logger.info("PRIORITY IS VALID {}",priority);
    }
}
