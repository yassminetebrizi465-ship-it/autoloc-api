package tn.esprit.autolocapi.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autolocapi.service..*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {

            long end = System.nanoTime();

            long duration = (end - start) / 1_000_000;

            String methodName =
                    joinPoint.getSignature().getName();

            System.out.println("========== PERFORMANCE ==========");
            System.out.println("Method: " + methodName);
            System.out.println("Execution time: " + duration + " ms");

            if (duration > 1000) {
                System.out.println("WARNING: Execution exceeded 1000 ms!");
            }
        }
    }
}