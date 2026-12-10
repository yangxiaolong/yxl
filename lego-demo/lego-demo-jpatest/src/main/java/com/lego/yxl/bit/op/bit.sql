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
    id         BIGINT PRIMARY KEY AUTO_INCREMENT,
    name       VARCHAR(64) NOT NULL,
    switches   INT         NOT NULL DEFAULT 0
        COMMENT 'bit 开关：bit0 缓存，bit1 缓存同步，bit2 过期校验',
    created_at DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

-- 覆盖几种典型组合
INSERT INTO bit_demo (name, switches)
VALUES ('全关', 0),
       ('仅缓存', 1),
       ('仅同步', 2),
       ('缓存+同步', 3),
       ('仅过期校验', 4),
       ('缓存+过期校验', 5),
       ('同步+过期校验', 6),
       ('全开', 7);

-- 用二进制对照 bit 位
SELECT id,
       name,
       switches,
       LPAD(BIN(switches), 8, '0') AS switches_bin
FROM bit_demo;

-- ============================================================
-- 1. 单 bit 查询
-- 与 IntMaskOp.toSqlFilter("switches") 生成的片段完全一致
-- ============================================================

-- 开启缓存
SELECT id, name, switches
FROM bit_demo
WHERE (switches & 1) = 1;

-- 开启缓存同步
SELECT id, name, switches
FROM bit_demo
WHERE (switches & 2) = 2;

-- 开启过期校验
SELECT id, name, switches
FROM bit_demo
WHERE (switches & 4) = 4;

-- ============================================================
-- 2. 组合查询
-- 对应 IntBitOp 的 or / and / not
-- ============================================================

-- or：缓存或缓存同步，任意一个开启
SELECT id, name, switches
FROM bit_demo
WHERE ((switches & 1) = 1 OR (switches & 2) = 2);

-- and：缓存与缓存同步，两个都开启
SELECT id, name, switches
FROM bit_demo
WHERE ((switches & 1) = 1 AND (switches & 2) = 2);

-- not：没有开启缓存
SELECT id, name, switches
FROM bit_demo
WHERE (switches & 1) <> 1;

-- ============================================================
-- 3. 更新操作
-- ============================================================

-- 开启 bit0：switches = switches | mask
UPDATE bit_demo
SET switches = switches | 1
WHERE id = 1;

-- 关闭 bit0：switches = switches & ~mask
UPDATE bit_demo
SET switches = switches & ~1
WHERE id = 1;

-- 切换 bit0：switches = switches ^ mask
UPDATE bit_demo
SET switches = switches ^ 1
WHERE id = 1;

-- 只给还没开启缓存的记录补上 bit0，避免重复更新
UPDATE bit_demo
SET switches = switches | 1
WHERE (switches & 1) = 0;

-- 校验某条记录
SELECT id,
       name,
       switches,
       LPAD(BIN(switches), 8, '0') AS switches_bin,
       (switches & 1) = 1          AS cache_enable,
       (switches & 2) = 2          AS cache_sync_enable,
       (switches & 4) = 4          AS expire_check_enable
FROM bit_demo
WHERE id = 1;

-- ============================================================
-- 4. 索引优化：位运算条件默认用不上普通索引
-- 用生成列把 bit 位物化出来，再建索引
-- MySQL 5.7+
-- ============================================================

ALTER TABLE bit_demo
    ADD COLUMN cache_enable TINYINT(1)
        GENERATED ALWAYS AS ((switches & 1) = 1) STORED,
    ADD COLUMN cache_sync_enable TINYINT(1)
        GENERATED ALWAYS AS ((switches & 2) = 2) STORED,
    ADD COLUMN expire_check_enable TINYINT(1)
        GENERATED ALWAYS AS ((switches & 4) = 4) STORED;

CREATE INDEX idx_bit_demo_cache_enable ON bit_demo (cache_enable);

-- 之后就可以按生成列过滤，走索引
SELECT id, name, switches
FROM bit_demo
WHERE cache_enable = 1;

-- MySQL 8.0.13+ 也可以使用函数索引，不必新增列
-- CREATE INDEX idx_bit_demo_cache ON bit_demo ((switches & 1));