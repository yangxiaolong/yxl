package com.lego.yxl.core.loader.lazyloadproxyfactory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ClassUtils;

import java.lang.reflect.Modifier;

@Slf4j
abstract class AbstractLazyLoadProxyFactory implements LazyLoadProxyFactory {

    @Override
    public <T> T createProxyFor(T t) {
        if (t == null) {
            return null;
        }

        // 基础类型直接返回
        Class cls = t.getClass();
        if (cls.isPrimitive() || ClassUtils.isPrimitiveWrapper(cls)) {
            log.warn("Skip lazyload proxy for primitive or wrapper type: {}", cls.getName());
            return t;
        }
        // 跳过 final 类
        if (Modifier.isFinal(cls.getModifiers())) {
            log.warn("Skip lazyload proxy for final class: {}, its fields will never be lazily loaded"
                    , cls.getName());
            return t;
        }

        return createProxyFor(cls, t);
    }

    protected abstract <T> T createProxyFor(Class cls, T t);

}
