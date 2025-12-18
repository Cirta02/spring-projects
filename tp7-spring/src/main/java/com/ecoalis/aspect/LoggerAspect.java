package com.ecoalis.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggerAspect {

    private static final Logger log =
            Logger.getLogger(LoggerAspect.class.getName());

    @Around("execution(* com.ecoalis.service..*(..))")
    public Object log(ProceedingJoinPoint pjp) throws Throwable {

        String nom =
                pjp.getTarget().getClass().getSimpleName() + "." +
                        pjp.getSignature().getName();

        log.info(nom + " - appelée");

        Object ret = pjp.proceed();

        log.info(nom + " - terminée");

        return ret;
    }
}
