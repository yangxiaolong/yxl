package com.lego.yxl.jpatest.repository;

import com.lego.yxl.core.bitop.intop.IntMaskOp;
import com.lego.yxl.jpatest.command.BitDemoCommand;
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
public class BitDemo {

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
    private transient static final IntMaskOp CACHE_ENABLE = IntMaskOp.MASK_1;

    /**
     * 占用第 2 个 bit 位
     */
    private transient static final IntMaskOp CACHE_SYNC_ENABLE = IntMaskOp.MASK_2;

    /**
     * 占用第 3 个 bit 位
     */
    private transient static final IntMaskOp EXPIRE_CHECK_ENABLE = IntMaskOp.MASK_3;
    //...

    private transient static final IntMaskOp CHECK_32_ENABLE = IntMaskOp.MASK_32;

    public boolean isEnableCache() {
        return CACHE_ENABLE.isSet(this.switches);
    }

    public boolean isEnableCacheSync() {
        return CACHE_SYNC_ENABLE.isSet(this.switches);
    }

    public boolean isExpireCheckEnable() {
        return EXPIRE_CHECK_ENABLE.isSet(this.switches);
    }

    public boolean isCheck32Enable() {
        return CHECK_32_ENABLE.isSet(this.switches);
    }

    public static BitDemo create(BitDemoCommand command) {
        BitDemo bitDemo = new BitDemo();
        bitDemo.updateSwitches(command);
        return bitDemo;
    }

    public void updateSwitches(BitDemoCommand command) {
        if (command.getEnableCache() != null) {
            setSwitches(CACHE_ENABLE.set(this.getSwitches(), command.getEnableCache()));
        }
        if (command.getEnableCacheSync() != null) {
            setSwitches(CACHE_SYNC_ENABLE.set(this.getSwitches(), command.getEnableCacheSync()));
        }
        if (command.getEnableExpireCheck() != null) {
            setSwitches(EXPIRE_CHECK_ENABLE.set(this.getSwitches(), command.getEnableExpireCheck()));
        }
        //...
        if (command.getEnableCheck32() != null) {
            setSwitches(CHECK_32_ENABLE.set(this.getSwitches(), command.getEnableCheck32()));
        }
    }
}