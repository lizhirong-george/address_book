package com.homestay.homestay.config.aop;

import java.lang.annotation.*;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: LT
 * @Date: 2024/7/24/15:19
 * @Description:
 */

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SysLog {
    String value() default "";
}
