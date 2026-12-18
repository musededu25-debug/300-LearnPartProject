package com.fufu.fufuspringbootdemo3se.chapter_collection;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 21 章笔记 × 阶段 A 极简基本功单点靶场（每次只练 1 个 API，治好 API 调用手生！）。
 *
 * <p>做题规则：每个测试方法里先看上面的「3 行极简示范」，再在下方 TODO 处仿写 1~2 行，点左侧绿箭头跑绿即可。
 */
class NoteBridgeBasicApiDrillTest {

    @Test
    @DisplayName("单点 1：removeIf 按条件原地删除（对应 21 章四·坑 2）")
    void drill1RemoveIf() {
        // 【极简示范】删掉列表中所有小于 60 的不及格分数：
        List<Integer> demoScores = new ArrayList<>(List.of(90, 45, 80, 30));
        demoScores.removeIf(score -> score < 60);
        Assertions.assertEquals(List.of(90, 80), demoScores);

        // 【轮到你手敲】注意：List.of(...) 是不可变列表不能删，所以外层包了 new ArrayList<>(...)
        List<String> tags = new ArrayList<>(List.of("java", "todo", "spring", "todo", "mysql"));

        // TODO 1：仿照上面示范，用 1 行 tags.removeIf(...) 把所有等于 "todo" 的标签删掉
        //  （提示：字符串判等用 "todo".equals(tag) 最防空指针！）


        Assertions.assertEquals(List.of("java", "spring", "mysql"), tags);
    }

    @Test
    @DisplayName("单点 2：list.sort 自定义排序口诀（对应 21 章 2.5 节比较器防溢出）")
    void drill2ListSort() {
        // 【核心口诀（彻底告别死记硬背！）】：
        //   比较器 (a, b) -> ... 里：
        //   1. 想【升序】（从小到大 / 字母 a->z）：顺着写 -> Integer.compare(a, b) 或 a.compareTo(b)
        //   2. 想【降序】（从大到小 / 字母 z->a）：反过来写 -> Integer.compare(b, a) 或 b.compareTo(a)
        //   （⚠️ 严禁写 b - a，遇到极端负数会整型溢出！）

        // 【极简示范】把数字列表按【降序】（从大到小）排列：
        List<Integer> demoNums = new ArrayList<>(List.of(10, 50, 30));
        demoNums.sort((a, b) -> Integer.compare(b, a));
        Assertions.assertEquals(List.of(50, 30, 10), demoNums);

        // 【轮到你手敲 A】把 counts 按【降序】（从大到小：9, 5, 2, 1）排列：
        List<Integer> counts = new ArrayList<>(List.of(2, 9, 1, 5));
        // TODO 2A：写 1 行 counts.sort(...) 实现数字降序


        Assertions.assertEquals(List.of(9, 5, 2, 1), counts);

        // 【轮到你手敲 B】把 words 按【字典序升序】（从 a 到 z："apple", "banana", "redis"）排列：
        List<String> words = new ArrayList<>(List.of("redis", "apple", "banana"));
        // TODO 2B：写 1 行 words.sort(...) 实现字符串升序（提示：字符串比较调 w1.compareTo(w2)）


        Assertions.assertEquals(List.of("apple", "banana", "redis"), words);
    }

    @Test
    @DisplayName("单点 3：subList 左闭右开安全截取前 K 个（对应 21 章三·套路 4）")
    void drill3SafeSubList() {
        // 【极简示范】subList(fromIndex, toIndex) 是【左闭右开 [from, to)】：
        //   比如 subList(0, 2) 取的是下标 0 和 1（共 2 个元素）。
        //   如果想要前 k 个，但列表总长度可能不足 k（比如只有 2 个元素却想要前 5 个），
        //   直接写 subList(0, 5) 会炸 IndexOutOfBoundsException！
        //   工程防崩写法：终点写成 Math.min(k, list.size())，外层再包 new ArrayList<>(...) 切断原列表视图引用。
        List<String> demoRanked = List.of("第1名", "第2名");
        int demoK = 5;
        List<String> demoTop = new ArrayList<>(demoRanked.subList(0, Math.min(demoK, demoRanked.size())));
        Assertions.assertEquals(List.of("第1名", "第2名"), demoTop);

        // 【轮到你手敲】从 candidates 里安全截取前 k（k = 3）个元素放进 topThree：
        List<String> candidates = List.of("java", "redis", "spring", "mysql");
        int k = 3;
        // TODO 3：把下面 List.of() 替换成安全的 subList 截取代码（包一层 new ArrayList<>(...)）
        List<String> topThree = List.of();

        Assertions.assertEquals(List.of("java", "redis", "spring"), topThree);
    }
}
