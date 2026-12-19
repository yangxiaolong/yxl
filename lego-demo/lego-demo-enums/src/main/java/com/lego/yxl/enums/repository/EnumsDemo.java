package com.lego.yxl.enums.repository;

import com.lego.yxl.enums.controller.NewsStatus;
import com.lego.yxl.enums.convert.JpaNewsStatusConverter;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

@Data
@Entity
@Table(name = "enums_demo")
@Setter(AccessLevel.PRIVATE)
@DynamicUpdate
public class EnumsDemo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "news_status")
    @Convert(converter = JpaNewsStatusConverter.class)
    private NewsStatus newsStatus;

    @Column(name = "vsn")
    @Version
    private int vsn = 0;

    public static EnumsDemo create(NewsStatus newsStatus) {
        EnumsDemo demo = new EnumsDemo();
        demo.setNewsStatus(newsStatus);
        return demo;
    }
}
