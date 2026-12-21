package com.lego.yxl.core.loader.lazyloaderinterceptor;

import com.lego.yxl.core.loader.propertylazyloader.PropertyLazyLoader;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.springframework.aop.ProxyMethodInvocation;
import org.springframework.beans.BeanUtils;
import org.springframework.cglib.proxy.InvocationHandler;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class LazyLoaderInterceptor implements InvocationHandler, MethodInterceptor {

    private final Map<String, PropertyLazyLoader> lazyLoaderCache;
    private final ConcurrentMap<String, Object> loadLocks = new ConcurrentHashMap<>();
    private final Object target;

    public LazyLoaderInterceptor(Map<String, PropertyLazyLoader> lazyLoaderCache, Object target) {
        this.target = target;
        this.lazyLoaderCache = lazyLoaderCache;
    }

    @Override
    public Object invoke(@javax.annotation.Nonnull MethodInvocation methodInvocation) throws Throwable {
        Object proxy;
        if (methodInvocation instanceof ProxyMethodInvocation proxyMethodInvocation) {
            proxy = proxyMethodInvocation.getProxy();
        } else {
            proxy = methodInvocation.getThis();
        }
        return invoke(proxy, methodInvocation.getMethod(), methodInvocation.getArguments());
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] objects) throws Throwable {
        // 通过 Spring 的 JavaBeans 内省判断是否为 getter，等价于：getXxx/isXxx、无参、非 void
        PropertyDescriptor propertyDescriptor = BeanUtils.findPropertyForMethod(method);
        if (propertyDescriptor != null && method.equals(propertyDescriptor.getReadMethod())) {
            String propertyName = propertyDescriptor.getName();
            PropertyLazyLoader propertyLazyLoader = this.lazyLoaderCache.get(propertyName);

            if (propertyLazyLoader != null) {
                Object data = method.invoke(target, objects);
                if (data != null) {
                    return data;
                }

                // 同一个字段只允许一个线程真正触发加载，其余线程在锁上等待后直接复用结果
                synchronized (this.loadLocks.computeIfAbsent(propertyName, name -> new Object())) {
                    data = method.invoke(target, objects);
                    if (data == null) {
                        data = propertyLazyLoader.loadData(proxy);
                        if (data != null) {
                            FieldUtils.writeField(target, propertyName, data, true);
                        }
                    }
                    return data;
                }
            }
        }

        return method.invoke(target, objects);
    }

}
