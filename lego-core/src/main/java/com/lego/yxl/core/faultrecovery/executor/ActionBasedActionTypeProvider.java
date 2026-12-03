package com.lego.yxl.core.faultrecovery.executor;

import com.lego.yxl.core.faultrecovery.smart.ActionContext;
import com.lego.yxl.core.faultrecovery.smart.ActionType;
import org.springframework.context.annotation.Role;
import org.springframework.stereotype.Component;

import static org.springframework.beans.factory.config.BeanDefinition.ROLE_INFRASTRUCTURE;

@Component
@Role(value = ROLE_INFRASTRUCTURE)
public class ActionBasedActionTypeProvider implements ActionTypeProvider {
    @Override
    public ActionType get() {
        return ActionContext.get();
    }
}
