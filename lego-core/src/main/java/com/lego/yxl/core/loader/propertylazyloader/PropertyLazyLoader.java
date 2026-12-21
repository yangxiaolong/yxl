package com.lego.yxl.core.loader.propertylazyloader;

import lombok.Getter;
import org.springframework.expression.BeanResolver;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.common.TemplateParserContext;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

import java.lang.reflect.Field;

/**

 */
public class PropertyLazyLoader {
    @Getter
    private final Field field;
    private final BeanResolver beanResolver;
    private final Expression expression;

    public PropertyLazyLoader(Field field, BeanResolver beanResolver, String loadEl){
        this.field = field;
        this.beanResolver = beanResolver;
        ExpressionParser parser = new SpelExpressionParser();
        TemplateParserContext templateParserContext = new TemplateParserContext();
        this.expression = parser.parseExpression(loadEl, templateParserContext);
    }

    public Object loadData(Object proxy) {
        // EvaluationContext 不是线程安全的，且同一个 Loader 被同类的所有实例共享，
        // 所以每次求值都用独立的 Context
        StandardEvaluationContext evaluationContext = new StandardEvaluationContext();
        evaluationContext.setBeanResolver(this.beanResolver);
        return expression.getValue(evaluationContext, proxy);
    }
}
