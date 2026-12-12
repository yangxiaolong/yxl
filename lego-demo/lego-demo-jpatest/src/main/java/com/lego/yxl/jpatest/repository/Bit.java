package com.lego.yxl.jpatest.repository;

import com.lego.yxl.core.bitop.intop.IntMaskOp;
import com.lego.yxl.jpatest.command.BitCommand;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Bit 位开关入参
 */
@Data
@Entity
@Table(name = "bit_demo")
@Setter(AccessLevel.PRIVATE)
@DynamicUpdate
public class Bit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "switches")
    private Integer switches = 0;

    @Column(name = "vsn")
    @Version
    private int vsn;

    /**
     * 占用第 1 个 bit 位
     */
    private static final IntMaskOp CACHE_ENABLE = IntMaskOp.MASK_1;

    /**
     * 占用第 2 个 bit 位
     */
    private static final IntMaskOp CACHE_SYNC_ENABLE = IntMaskOp.MASK_2;

    /**
     * 占用第 3 个 bit 位
     */
    private static final IntMaskOp EXPIRE_CHECK_ENABLE = IntMaskOp.MASK_3;

    public boolean isEnableCache() {
        return CACHE_ENABLE.isSet(this.switches);
    }

    public boolean isEnableCacheSync() {
        return CACHE_SYNC_ENABLE.isSet(this.switches);
    }

    public boolean isExpireCheckEnable() {
        return EXPIRE_CHECK_ENABLE.isSet(this.switches);
    }

    public static Bit create(BitCommand command) {
        Bit bit = new Bit();
        bit.initSwitch(command);
        return bit;
    }

    public void initSwitch(BitCommand command) {
        if (command.getEnableCache() != null) {
            setSwitches(CACHE_ENABLE.set(this.getSwitches(), command.getEnableCache()));
        }
        if (command.getEnableCacheSync() != null) {
            setSwitches(CACHE_SYNC_ENABLE.set(this.getSwitches(), command.getEnableCacheSync()));
        }
        if (command.getEnableExpireCheck() != null) {
            setSwitches(EXPIRE_CHECK_ENABLE.set(this.getSwitches(), command.getEnableExpireCheck()));
        }
    }
}