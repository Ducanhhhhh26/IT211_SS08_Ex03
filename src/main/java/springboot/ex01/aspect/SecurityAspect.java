package springboot.ex01.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class SecurityAspect {

    @Before("@annotation(springboot.ex01.annotation.RequireOtp)")
    public void checkOtp() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String otp = request.getHeader("X-OTP");
        if (!"123456".equals(otp)) {
            throw new SecurityException("Invalid OTP");
        }
    }

    @Before("@annotation(springboot.ex01.annotation.RequireManagerApproval)")
    public void checkManagerApproval() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String role = request.getHeader("X-Role");
        if (!"MANAGER".equals(role)) {
            throw new SecurityException("Manager approval required");
        }
    }
}

