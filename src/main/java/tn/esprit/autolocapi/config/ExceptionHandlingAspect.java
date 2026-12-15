package tn.esprit.autolocapi.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autolocapi.service..*(..))",
            throwing = "exception"
    )
    public void handleException(
            JoinPoint joinPoint,
            Exception exception) {

        System.out.println("========== EXCEPTION DETECTED ==========");

        System.out.println("Method: " +
                joinPoint.getSignature().getName());

        System.out.println("Exception type: " +
                exception.getClass().getSimpleName());

        System.out.println("Error message: " +
                exception.getMessage());
    }
}