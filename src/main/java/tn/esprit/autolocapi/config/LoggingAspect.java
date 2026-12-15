package tn.esprit.autolocapi.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* tn.esprit.autolocapi.service..*(..))")
    public void logBefore(JoinPoint joinPoint) {

        System.out.println("========== BEFORE METHOD ==========");
        System.out.println("Method name: " +
                joinPoint.getSignature().getName());

        System.out.println("Parameters: " +
                Arrays.deepToString(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.autolocapi.service..*(..))")
    public void logAfter(JoinPoint joinPoint) {

        System.out.println("========== AFTER METHOD ==========");
        System.out.println("Method finished: " +
                joinPoint.getSignature().getName());
    }
}