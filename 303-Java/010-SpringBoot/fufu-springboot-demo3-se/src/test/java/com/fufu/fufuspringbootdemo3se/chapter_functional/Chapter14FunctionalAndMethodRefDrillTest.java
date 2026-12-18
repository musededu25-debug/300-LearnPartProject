package com.fufu.fufuspringbootdemo3se.chapter_functional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 14 章《函数式编程》上篇 L1 极简靶场：四大函数式接口 + 双冒号 :: 方法引用 1:1 破冰。
 */
class Chapter14FunctionalAndMethodRefDrillTest {

    record Note(Long id, String title, int tokenCount) {
    }

    // ==================== 微题 1：四大函数式接口（每个只干一件事，3 行看懂！） ====================

    @Test
    @DisplayName("单点 1：认清 Predicate / Function / Consumer / Supplier 四大标准接口")
    void drill1FourFunctionalInterfaces() {
        // 1. Predicate<T>（断言裁判：收 T -> 返回 boolean，调 .test()）
        Predicate<String> isNotBlankDemo = str -> !str.isBlank();
        Assertions.assertTrue(isNotBlankDemo.test("JavaSE"));

        // 2. Function<T, R>（转换机器：收 T -> 吐出 R，调 .apply()）
        Function<String, Integer> strLengthDemo = str -> str.length();
        Assertions.assertEquals(6, strLengthDemo.apply("JavaSE"));

        // 3. Consumer<T>（只吃不吐消费者：收 T -> void 没返回值，调 .accept()）
        List<String> sink = new ArrayList<>();
        Consumer<String> collectorDemo = item -> sink.add(item);
        collectorDemo.accept("第一条");
        Assertions.assertEquals(List.of("第一条"), sink);

        // 4. Supplier<T>（空手供货商：不收参数 () -> 吐出 T，调 .get()，只有调 get 时才真正执行！）
        Supplier<List<String>> emptyListMakerDemo = () -> new ArrayList<>();
        Assertions.assertTrue(emptyListMakerDemo.get().isEmpty());

        // ---------------- 【轮到你手敲 2 行】 ----------------
        Note sample = new Note(1L, "Stream入门", 120);

        // TODO 1A：写一个 Predicate<Note> isLongNote，判断 note.tokenCount() >= 100
        Predicate<Note> isLongNote = null;

        // TODO 1B：写一个 Function<Note, String> extractTitle，输入 note 返回它的 note.title()
        Function<Note, String> extractTitle = null;

        // 写好上面两行后，取消下面 2 行注释点绿箭头验收！
        // Assertions.assertTrue(isLongNote.test(sample));
        // Assertions.assertEquals("Stream入门", extractTitle.apply(sample));
    }

    // ==================== 微题 2：彻底扒开双冒号 ::（Lambda 的 1:1 帅气简写！） ====================

    @Test
    @DisplayName("单点 2：把 4 种最常见的 Lambda 一步翻译成双冒号 :: 方法引用")
    void drill2MethodReferences() {
        // 【核心真相】：当你写的 Lambda 啥额外逻辑都没干，仅仅是「把收到的参数原封不动拿去调一个现成方法」，就能简写成 :: ！

        // 情况 A【类的任意对象实例方法 类名::实例方法】（以后在 Stream 里见得最多，90% 都是它！）
        // 原版 Lambda：note -> note.title()   （拿到第一个参数 note，直接调它自己身上的无参方法 title()）
        // 简写公式  ：Note::title
        Function<Note, String> lambdaA = note -> note.title();
        // TODO 2A：把下面的 null 改成等价的双冒号写法 Note::title
        Function<Note, String> refA = null;

        // 情况 B【静态方法 类名::静态方法】
        // 原版 Lambda：s -> Integer.parseInt(s) （拿到参数 s，原封不动喂给静态方法 Integer.parseInt）
        // 简写公式  ：Integer::parseInt
        Function<String, Integer> lambdaB = s -> Integer.parseInt(s);
        // TODO 2B：把下面的 null 改成等价的双冒号写法
        Function<String, Integer> refB = null;

        // 情况 C【构造器引用 类名::new】
        // 原版 Lambda：() -> new ArrayList<>()  （调用无参构造器造新对象）
        // 简写公式  ：ArrayList::new
        Supplier<List<String>> lambdaC = () -> new ArrayList<>();
        // TODO 2C：把下面的 null 改成等价的双冒号写法
        Supplier<List<String>> refC = null;

        // 情况 D【外面现成对象的实例方法 现成对象名::实例方法】
        // 原版 Lambda：word -> stopWords.contains(word) （外面已经有个现成的集合 stopWords，拿参数喂给它的 contains）
        // 简写公式  ：stopWords::contains
        Set<String> stopWords = Set.of("的", "了");
        Predicate<String> lambdaD = word -> stopWords.contains(word);
        // TODO 2D：把下面的 null 改成等价的双冒号写法
        Predicate<String> refD = null;

        // 写好上面 4 个 TODO 后，取消下面 5 行注释，点绿箭头亲眼验证它们和原版 Lambda 结果 100% 一致！
        // Note n = new Note(2L, "双冒号秒懂", 80);
        // Assertions.assertEquals(lambdaA.apply(n), refA.apply(n));
        // Assertions.assertEquals(lambdaB.apply("2026"), refB.apply("2026"));
        // Assertions.assertEquals(lambdaC.get(), refC.get());
        // Assertions.assertEquals(lambdaD.test("的"), refD.test("的"));
    }
}
