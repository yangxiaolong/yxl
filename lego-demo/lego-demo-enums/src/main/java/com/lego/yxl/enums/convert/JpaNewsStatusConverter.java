package com.lego.yxl.enums.convert;

import com.lego.yxl.enums.controller.NewsStatus;

public class JpaNewsStatusConverter extends CommonEnumAttributeConverter<NewsStatus> {
    public JpaNewsStatusConverter() {
        super(NewsStatus.values());
    }
}
