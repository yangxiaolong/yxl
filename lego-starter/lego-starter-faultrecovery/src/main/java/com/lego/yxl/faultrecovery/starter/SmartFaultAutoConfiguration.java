package com.lego.yxl.faultrecovery.starter;

import com.lego.yxl.core.faultrecovery.annotation.SmartFault;
import com.lego.yxl.core.faultrecovery.executor.ActionTypeProvider;
import com.lego.yxl.core.faultrecovery.executor.ExceptionMapProvider;
import com.lego.yxl.core.faultrecovery.executor.SmartFaultMethodInterceptor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.PointcutAdvisor;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.Pointcuts;
import org.springframework.aop.support.annotation.AnnotationMatchingPointcut;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Role;

import java.util.Optional;

import static org.springframework.beans.factory.config.BeanDefinition.ROLE_INFRASTRUCTURE;

@AutoConfiguration
@ConditionalOnBean(ActionTypeProvider.class)
@Role(value = ROLE_INFRASTRUCTURE)
public class SmartFaultAutoConfiguration {

    @ConditionalOnBean(ActionTypeProvider.class)
    @Bean
    @Role(value = ROLE_INFRASTRUCTURE)
    public SmartFaultMethodInterceptor smartFaultAspect(ActionTypeProvider actionTypeProvider,
                                                        Optional<ExceptionMapProvider> defaultExceptionMapProvider) {
        return new SmartFaultMethodInterceptor(actionTypeProvider, defaultExceptionMapProvider.orElse(null));
    }

    @Bean
    @Role(value = ROLE_INFRASTRUCTURE)
    @ConditionalOnBean(SmartFaultMethodInterceptor.class)
    public PointcutAdvisor smartAdvisor(SmartFaultMethodInterceptor smartFaultMethodInterceptor) {
        AnnotationMatchingPointcut methodPointcut =
                new AnnotationMatchingPointcut(null, SmartFault.class);
        AnnotationMatchingPointcut clsPointcut = new AnnotationMatchingPointcut(SmartFault.class, true);

        Pointcut pointcut = Pointcuts.union(methodPointcut, clsPointcut);

        DefaultPointcutAdvisor advisor = new DefaultPointcutAdvisor(pointcut, smartFaultMethodInterceptor);
        advisor.setOrder(-1000);
        return advisor;
    }

}
