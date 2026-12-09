package com.lego.yxl.bit.op;

import com.lego.yxl.core.bitop.intop.IntMaskOp;
import lombok.Data;

/**
 * Bit 位开关入参
 */
@Data
public class BitPO {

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

    private Integer switches = 0;

    private void setEnableCache() {
        setSwitches(CACHE_ENABLE.set(this.getSwitches(), true));
    }

    private void setEnableCacheSync() {
        setSwitches(CACHE_SYNC_ENABLE.set(this.getSwitches(), true));
    }

    private void setExpireCheckEnable() {
        setSwitches(EXPIRE_CHECK_ENABLE.set(this.getSwitches(), true));
    }

    public boolean isEnableCache() {
        return CACHE_ENABLE.isSet(this.switches);
    }

    public boolean isEnableCacheSync() {
        return CACHE_SYNC_ENABLE.isSet(this.switches);
    }

    public boolean isExpireCheckEnable() {
        return EXPIRE_CHECK_ENABLE.isSet(this.switches);
    }

    public void init(BitCommand command) {
        if (command.getEnableCache() != null && command.getEnableCache()) {
            setEnableCache();
        }
        if (command.getEnableCacheSync() != null && command.getEnableCacheSync()) {
            setEnableCacheSync();
        }
        if (command.getEnableExpireCheck() != null && command.getEnableExpireCheck()) {
            setExpireCheckEnable();
        }
    }
}