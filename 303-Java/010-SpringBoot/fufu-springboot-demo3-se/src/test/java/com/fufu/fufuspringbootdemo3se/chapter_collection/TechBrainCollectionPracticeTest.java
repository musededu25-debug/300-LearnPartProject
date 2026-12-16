package com.fufu.fufuspringbootdemo3se.chapter_collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * W1 集合框架工程导向强化练习（对齐 TechBrain 知识库核心业务场景）。
 *
 * <p>说明：纯 JavaSE 单元测试无需贴 {@code @SpringBootTest}，直接点击左侧绿三角即可毫秒级运行验收。
 * 跑绿本类的 3 个关卡后，下一步我们将把这 3 个方法原地重构为 Lambda + Stream 一行流写法。
 */
class TechBrainCollectionPracticeTest {

    /**
     * 知识库笔记切片载体。
     * Why 用 record：JDK 21 record 编译期已自动按全部字段生成 equals() 与 hashCode()，
     * 放入 HashSet / HashMap 作元素或 Key 时无需像传统 class 那样手写样板代码。
     */
    record NoteChunk(String topic, String title) {
    }

    // ==================== 待你补全的 3 个核心业务方法（L2 骨架挖空） ====================

    /**
     * 关卡 1：导入笔记切片去重，且必须严格保留首次出现的先后顺序。
     *
     * @param chunks 原始上传切片列表（可能为 null、空列表或包含重复切片）
     * @return 按原顺序去重后的新列表；无数据时返回不可变空列表 {@code List.of()}，严禁返回 null
     */
    static List<NoteChunk> deduplicateKeepOrder(List<NoteChunk> chunks) {
        if (chunks == null || chunks.isEmpty()) {
            return List.of();
        }
        // TODO 关卡 1（约 2~3 行）：
        //  想一想：HashSet 无序，哪个 Set 实现类既能按 equals/hashCode 去重、又能保留插入顺序？
        //  提示：可直接 new XxxSet<>(chunks) 去重，再转回 new ArrayList<>(...) 返回。
        //我读题看到的只是去重，一开始就没想到要LinkedHashSet，看你上面的提示才知道，而且为什么能new LinkedHashSet(chunks);
        //里面直接放chunks我还是第一次见到
        LinkedHashSet<NoteChunk> linkedHashSet = new LinkedHashSet<>(chunks);
        List<NoteChunk> list = new ArrayList<>(linkedHashSet);

        return list;
    }

    /**
     * 关卡 2：统计用户在各技术专题下的错题出现次数（刷题与后端聚合高频基本功）。
     *
     * @param mistakeTopics 错题所属专题流水（如 ["MySQL", "Spring", "MySQL"]）
     * @return key=专题名，value=错题次数；无数据时返回 {@code Map.of()}
     */
    static Map<String, Integer> countMistakesByTopic(List<String> mistakeTopics) {
        if (mistakeTopics == null || mistakeTopics.isEmpty()) {
            return Map.of();
        }
        Map<String, Integer> countByTopic = new HashMap<>();
        // TODO 关卡 2（约 3~4 行）：
        //  遍历 mistakeTopics，用工程现代写法 countByTopic.getOrDefault(topic, 0) + 1 更新次数，
        //  告别课程里冗长的 if (map.containsKey(...)) 分支！
        for (String mistakeTopic : mistakeTopics) {
            int oldCount = countByTopic.getOrDefault(mistakeTopic,0);
            countByTopic.put(mistakeTopic,oldCount + 1);
        }

        return countByTopic;
    }

    /**
     * 关卡 3（集合嵌套）：将笔记切片按「专题 -> 该专题下的标题列表」分组归档，供前端渲染侧边栏目录树。
     *
     * @param chunks 去重后的笔记切片列表
     * @return key=专题名，value=该专题下的笔记标题列表（按原顺序追加）；无数据时返回 {@code Map.of()}
     */
    static Map<String, List<String>> groupTitlesByTopic(List<NoteChunk> chunks) {
        if (chunks == null || chunks.isEmpty()) {
            return Map.of();
        }
        Map<String, List<String>> titlesByTopic = new HashMap<>();
        // TODO 关卡 3（约 3~4 行）：
        //  遍历 chunks，用工程高频写法：
        //  titlesByTopic.computeIfAbsent(chunk.topic(), key -> new ArrayList<>()).add(chunk.title());
        //  把同一个 topic 下的 title 聚合到同一个 List 中！

        for (NoteChunk chunk : chunks) {

            titlesByTopic.computeIfAbsent(chunk.topic , key-> new ArrayList<>()).add(chunk.title);
        }

        return titlesByTopic;
    }

    // ==================== 自动验收单元测试（点击类左侧绿三角一键运行） ====================

    @Test
    @DisplayName("关卡 1：笔记切片按原始顺序去重，且兼容空入参")
    void deduplicateKeepOrder_removesDuplicatesAndPreservesOrder() {
        List<NoteChunk> rawChunks = List.of(
                new NoteChunk("Spring", "IoC容器"),
                new NoteChunk("MySQL", "B+树索引"),
                new NoteChunk("Spring", "IoC容器"),
                new NoteChunk("Redis", "缓存击穿"),
                new NoteChunk("MySQL", "B+树索引")
        );

        List<NoteChunk> expected = List.of(
                new NoteChunk("Spring", "IoC容器"),
                new NoteChunk("MySQL", "B+树索引"),
                new NoteChunk("Redis", "缓存击穿")
        );

        Assertions.assertEquals(expected, deduplicateKeepOrder(rawChunks));
        Assertions.assertEquals(List.of(), deduplicateKeepOrder(null));
        Assertions.assertEquals(List.of(), deduplicateKeepOrder(List.of()));
    }

    @Test
    @DisplayName("关卡 2：统计各专题错题频次")
    void countMistakesByTopic_countsCorrectly() {
        List<String> logs = List.of("MySQL", "Spring", "MySQL", "Redis", "MySQL", "Spring");

        Map<String, Integer> result = countMistakesByTopic(logs);

        Assertions.assertEquals(3, result.get("MySQL"));
        Assertions.assertEquals(2, result.get("Spring"));
        Assertions.assertEquals(1, result.get("Redis"));
        Assertions.assertEquals(3, result.size());
    }

    @Test
    @DisplayName("关卡 3：集合嵌套按专题归档标题目录树")
    void groupTitlesByTopic_groupsNestedListCorrectly() {
        List<NoteChunk> chunks = List.of(
                new NoteChunk("Spring", "IoC容器"),
                new NoteChunk("MySQL", "多表JOIN"),
                new NoteChunk("Spring", "AOP动态代理"),
                new NoteChunk("MySQL", "事务隔离级别")
        );

        Map<String, List<String>> grouped = groupTitlesByTopic(chunks);

        Assertions.assertEquals(List.of("IoC容器", "AOP动态代理"), grouped.get("Spring"));
        Assertions.assertEquals(List.of("多表JOIN", "事务隔离级别"), grouped.get("MySQL"));
        Assertions.assertEquals(2, grouped.size());
    }
}
