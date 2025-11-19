package rizkigunawan.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

// Definisikan satu class dengan anotasi @Aspect dan @Component.
@Aspect
@Component
@Slf4j
public class LogAspect {

    // Point cut ini akan menjadi patokan di mana 
    // setiap eksekusi method di class HelloService
    // akan bisa dijadikan patokan.
    @Pointcut("target(rizkigunawan.aop.service.HelloService)")
    public void helloServiceMethod() {
    }

    // Advice yang memakai point cut yaitu setiap eksekusi method helloServiceMethod().
    // Parameter JoinPoint bersifat optional, bisa juga tidak usah ada parameter.
    // Jika ingin mengambil informasi mengenai class dan method yang akan dieksekusi, maka 
    // bisa diambil melalui joinPoint ini.
    @Before("helloServiceMethod()")
    public void beforeHelloServiceMethod(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Before {}.{}()", className, methodName);
    }
    
    @Before("helloServiceMethod()")
    public void beforeHelloServiceMethohAgain(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Before {}.{}() again", className, methodName);
    }

    @After("helloServiceMethod()")
    public void afterHelloServiceMethod(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        log.info("After {}.{}()", className, methodName);
    }

    // Around seperti gabungan dari @Before dan @After. Bagian try akan menjadi before
    // paling awal (lebih awal dibandingkan advice @Before), sedangkan bagian finally
    // akan menjadi bagian after paling akhir (lebih akhir dari advice @After).
    // Parameter ini bersifat wajib karena harus memanggil method proceed.
    // HARUS DIINGAT, tipe parameter untuk advice @Around harus ProceedingJoinPoint agar bisa
    // memanggil method proceed.
    @Around("helloServiceMethod()")
    public Object aroundHelloServiceMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String className = proceedingJoinPoint.getTarget().getClass().getName();
        String methodName = proceedingJoinPoint.getSignature().getName();

        try {
            log.info("Around Before {}.{}()", className, methodName);
            return proceedingJoinPoint.proceed(proceedingJoinPoint.getArgs());
        } catch (Exception exception) {
            log.info("Around Error {}.{}()", className, methodName);
            throw exception;
        } finally {
            log.info("Around Finally {}.{}()", className, methodName);
        }
    }

    // Method dengan modifier apapun,
    // di package service tepatnya di class HelloService,
    // dengan nama method apapun,
    // method tersebut memiliki parameter berjumlah 1 dengan tipe String.
    @Pointcut("execution(* rizkigunawan.aop.service.HelloService.*(java.lang.String))")
    public void pointcutHelloStringParam() {
    }

    // @Before("pointcutHelloStringParam()")
    // public void logStringParameter(JoinPoint joinPoint) {
        //     String param = (String) joinPoint.getArgs()[0];
        //     log.info("Before String Param with Parameter Value: {}", param);
    @Before("pointcutHelloStringParam() && args(name)")
    public void logStringParameter(String name) {
        log.info("Before String Param with Parameter Value: {}", name);
    }

    @Pointcut("execution(* rizkigunawan.aop.service.*.*(..))")
    public void pointcutServicePackage() {
    }

    @Pointcut("bean(*Service)")
    public void pointcutServiceBean() {
    }

    @Pointcut("execution(public * *(..))")
    public void pointcutPublicMethod() {
    }

    @Pointcut("pointcutServicePackage() && pointcutServiceBean() && pointcutPublicMethod()")
    public void pointcutPublicMethodWithServiceSuffixForServicePackage() {
    }

    @Before("pointcutPublicMethodWithServiceSuffixForServicePackage()")
    public void logAllServiceMethod() {
        log.info("Log for all service methods");
    }

    @Pointcut("execution(* rizkigunawan.aop.service.HelloService.*(java.lang.String,java.lang.String))")
    public void pointcutHelloDoubleStringParam() {
    }

    @Before("pointcutHelloDoubleStringParam() && args(firstName, lastName)")
    public void logStringParameter(String firstName, String lastName) {
        log.info("Before String Param with Parameter Value: {} {}", firstName, lastName);
    }

}
