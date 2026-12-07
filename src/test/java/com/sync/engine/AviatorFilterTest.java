package com.sync.engine;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 冒烟测试（EVOLVE-BASELINE B8）。
 *
 * 既有 src/test/java/com/sync/demo/* 全是 main 方法的演示类，Maven 的
 * surefire 不会执行它们（类名不以 Test 结尾、也没有 @Test）。这里补一个
 * 真正的 JUnit 用例，覆盖同步引擎里最基础的表达式判定。
 */
class AviatorFilterTest {

    @Test
    void isAviatorExpression只认前缀() {
        assertTrue(AviatorFilter.isAviatorExpression("Aviator:$status == 'VALID'"));
        assertFalse(AviatorFilter.isAviatorExpression("status = 'VALID'"));
        assertFalse(AviatorFilter.isAviatorExpression(null));
    }

    @Test
    void hasTransform把identity与空串视为不转换() {
        assertTrue(AviatorFilter.hasTransform("$qty * 2"));
        assertFalse(AviatorFilter.hasTransform("identity"));
        assertFalse(AviatorFilter.hasTransform(""));
        assertFalse(AviatorFilter.hasTransform(null));
    }

    @Test
    void filter对非Aviator条件原样返回() {
        List<Map<String, Object>> records = new ArrayList<>();
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("status", "INVALID");
        records.add(row);
        // 非 Aviator 前缀：交给 DB 层处理，这里不动数据。
        assertSame(records, AviatorFilter.filter(records, "status = 'VALID'"));
    }
}
