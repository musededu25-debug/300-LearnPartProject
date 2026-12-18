package com.fufu.fufuspringbootdemo3se.chapter_generics;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 12 章《泛型机制与类型擦除》L1 极简地基靶场（剥掉复杂业务外壳，3 个小实验彻底搞懂泛型！）。
 */
class Chapter12GenericsBasicDrillTest {

    // ==================== 【示范对照】一个最简单的泛型盒子 Box<T> ====================
    record Box<T>(T value) {
        // 注意看 static 后面的 <T>：因为静态方法调用时还没 new 对象，必须自己单独声明 <T>！
        public static <T> Box<T> of(T value) {
            return new Box<>(value);
        }
    }

    // ==================== 微题 1：手写后端每天必用的统一响应体 ApiResult<T> ====================

    record ApiResult<T>(int code, String message, T data) {
        // TODO 1：仿照上面 Box.of 的写法，在下方写出静态成功工厂方法 ok(T data)：
        //  要求：返回 ApiResult<T>，其中 code 填 200，message 填 "success"，data 填传入的 data。
        //  （重点体会：static 和返回值 ApiResult<T> 之间一定要写什么？）

        static <T> ApiResult<T> ok (T data) {
            return new ApiResult<>(200, "OK", data);
        }

    }

    @Test
    @DisplayName("地基 1：同一个 ApiResult<T> 既能装 String 又能装 Integer，且零强转")
    void drill1GenericRecordAndStaticMethod() {
        // TODO 1 写好后，取消下面 4 行注释，点左侧绿箭头运行验收！
         ApiResult<String> strRes = ApiResult.ok("笔记保存成功");
         ApiResult<Integer> countRes = ApiResult.ok(42);
         Assertions.assertEquals("笔记保存成功", strRes.data());
         Assertions.assertEquals(42, countRes.data());
    }

    // ==================== 微题 2：独立写 1 个静态泛型工具方法 ====================

    // 【示范】判断任意类型的列表是否非空：
    static <T> boolean isNotEmpty(List<T> list) {
        return list != null && !list.isEmpty();
    }

    // TODO 2：仿照上面 static <T> 的声明方式，写一个通用方法 firstOrNull：
    //  1. 方法签名：static <T> T firstOrNull(List<T> list)
    //  2. 逻辑：如果 list == null || list.isEmpty() 返回 null；否则返回第一个元素 list.getFirst()（或 list.get(0)）。

    static <T> T firstOrNull(List<T> list){
        if(list == null || list.isEmpty()){ return null;}
        return list.get(0);
    }

    @Test
    @DisplayName("地基 2：静态泛型方法自动推断返回类型")
    void drill2GenericStaticToolMethod() {
        // TODO 2 写好后，取消下面 3 行注释，点绿箭头验收！
         Assertions.assertEquals("java", firstOrNull(List.of("java", "spring")));
         Assertions.assertEquals(100, firstOrNull(List.of(100, 200)));
         Assertions.assertNull(firstOrNull(List.of()));
    }

    // ==================== 微题 3：亲眼验证类型擦除 & 看懂 ? extends 上界通配符 ====================

    // 思考：为什么这里参数如果写成 List<Number> nums，下面传入 List<Integer> 会直接编译报红？
    // 因为 List<Integer> 不是 List<Number> 的子类！
    // TODO 3：把下面参数里的 List<Number> 改成上界通配符 List<? extends Number>，让它能接收 Number 的任意子类列表！
    static double sumNumbers(List<? extends Number> nums) {
        double sum = 0.0;
        for (Number n : nums) {
            // 从 ? extends Number 里只读拿出来，每一个元素一定都是 Number，调 doubleValue() 绝对安全！
            sum += n.doubleValue();
        }
        return sum;
    }

    @Test
    @DisplayName("地基 3：验证运行时类型擦除 & ? extends Number 兼容 Integer/Double 列表")
    void drill3TypeErasureAndExtendsWildcard() {
        // 1. 亲眼见证「类型擦除」：编译完到了运行时，<String> 和 <Integer> 标签全撕掉了，底层都是同一个 ArrayList.class！
        List<String> strList = new ArrayList<>();
        List<Integer> intList = new ArrayList<>();
        Assertions.assertSame(strList.getClass(), intList.getClass());

        // 2. TODO 3 改好上面 sumNumbers 的参数签名后，取消下面 4 行注释，点绿箭头验收！
         List<Integer> scores = List.of(10, 20, 30);
         List<Double> prices = List.of(1.5, 2.5);
         Assertions.assertEquals(60.0, sumNumbers(scores));
         Assertions.assertEquals(4.0, sumNumbers(prices));
    }
}
