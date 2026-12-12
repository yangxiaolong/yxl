-- ============================================================
-- Bit 位操作 Demo：数据库层的读写与过滤
-- 配合 BitPO / IntMaskOp 使用，mask 约定：
--   CACHE_ENABLE        = 1 << 0 = 1
--   CACHE_SYNC_ENABLE   = 1 << 1 = 2
--   EXPIRE_CHECK_ENABLE = 1 << 2 = 4
-- ============================================================

DROP TABLE IF EXISTS bit_demo;

CREATE TABLE bit_demo
(
    id       BIGINT PRIMARY KEY AUTO_INCREMENT,
    switches INT NOT NULL DEFAULT 0 COMMENT 'bit 开关：bit0 缓存，bit1 缓存同步，bit2 过期校验',
    vsn      int null
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;


select * from bit_demo;