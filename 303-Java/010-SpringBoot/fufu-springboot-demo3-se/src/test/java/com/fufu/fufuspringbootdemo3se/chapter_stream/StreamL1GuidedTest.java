package com.fufu.fufuspringbootdemo3se.chapter_stream;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * W1 路线 A · Lambda、方法引用与 Stream 流 L1 领航对照实验（Windows 接力点火入口）。
 *
 * <p>设计目的：不背干瘪语法！前半部分直接拿你上午亲手写过的集合代码与 Stream 写法做 1:1 对照；
 * 后半部分留了 3 个循序渐进的 L1->L2 填空练习，换到 Windows 后先点绿三角跑通对照区，再动手填练习区。
 */
class StreamL1GuidedTest {

    record NoteChunk(String topic, String title, int wordCount) {
    }

    record Note(Long id, String title) {
    }

    // ==================== 第一部分：L1 对照观摩区（直接运行看绿勾，对照上午的 for 循环） ====================

    @Test
    @DisplayName("对照 1：过滤 + 转换 + 打包成 List（对比上午训练 1 的新建 ArrayList + for + if）")
    void demo1_filterAndMapToList() {
        List<String> words = List.of("Spring", "的", "事务", "失效", "了");
        Set<String> stopWords = Set.of("的", "了", "吗");

        // 三段流水线：上传送带(.stream) -> 筛掉停用词(.filter) -> 转成大写或加工(.map) -> 装盒下线(.toList)
        List<String> result = words.stream()
                .filter(word -> !stopWords.contains(word))
                .map(word -> "【关键词】" + word)
                .toList();

        Assertions.assertEquals(List.of("【关键词】Spring", "【关键词】事务", "【关键词】失效"), result);
    }

    @Test
    @DisplayName("对照 2：按字段嵌套分组（对比上午训练 3 的 computeIfAbsent）")
    void demo2_groupingByTopic() {
        List<NoteChunk> chunks = List.of(
                new NoteChunk("Spring", "IoC容器", 500),
                new NoteChunk("MySQL", "B+树索引", 800),
                new NoteChunk("Spring", "AOP代理", 650)
        );

        // NoteChunk::topic 等价于 chunk -> chunk.topic()（方法引用：拿到对象直接调它的某个无参方法）
        Map<String, List<NoteChunk>> chunksByTopic = chunks.stream()
                .collect(Collectors.groupingBy(NoteChunk::topic));

        Assertions.assertEquals(2, chunksByTopic.get("Spring").size());
        Assertions.assertEquals(1, chunksByTopic.get("MySQL").size());
    }

    @Test
    @DisplayName("对照 3：List 转 Map<ID, 对象>（对比上午训练 4 的手写 HashMap 循环）")
    void demo3_listToMapSafely() {
        List<Note> notes = List.of(
                new Note(101L, "旧版IoC笔记"),
                new Note(102L, "MySQL事务"),
                new Note(101L, "新版IoC笔记")
        );

        // 第三个参数 (oldVal, newVal) -> newVal 是防崩护栏：遇到重复 ID 时保留新值，否则 toMap 默认会抛异常！
        Map<Long, Note> noteById = notes.stream()
                .collect(Collectors.toMap(
                        Note::id,
                        note -> note,
                        (oldNote, newNote) -> newNote
                ));

        Assertions.assertEquals("新版IoC笔记", noteById.get(101L).title());
        Assertions.assertEquals(2, noteById.size());
    }

    // ==================== 第二部分：Windows 下午接力实操区（3 个 L1/L2 小练习） ====================

    /**
     * 练习 1（L1 照猫画虎）：筛选出字数 >= 600 的长笔记切片，并只提取它们的标题（title）组成 List 返回。
     *
     * <p>流水线步骤提示：
     * {@code chunks.stream()}
     *   -> {@code .filter(chunk -> chunk.wordCount() >= 600)}
     *   -> {@code .map(NoteChunk::title)} （或者写 {@code chunk -> chunk.title()}）
     *   -> {@code .toList()}
     */
    static List<String> extractLongChunkTitles(List<NoteChunk> chunks) {
        if (chunks == null || chunks.isEmpty()) {
            return List.of();
        }
        // TODO 练习 1：把上面 4 步流水线连起来返回！
        return List.of();
    }

    /**
     * 练习 2（L1 保序去重）：利用 Stream 的 {@code .distinct()} 对标签去重（底层自动按 equals/hashCode 保序去重！），
     * 并过滤掉空白字符串（{@code !tag.isBlank()}），最后 {@code .toList()} 返回。
     */
    static List<String> cleanAndDeduplicateTags(List<String> rawTags) {
        if (rawTags == null || rawTags.isEmpty()) {
            return List.of();
        }
        // TODO 练习 2：rawTags.stream() -> filter 掉空白 -> distinct 去重 -> toList()
        return List.of();
    }

    /**
     * 练习 3（L2 工程高频）：将切片列表按「专题 -> 该专题下的切片数量（Long）」聚合统计。
     *
     * <p>提示：{@code Collectors.groupingBy(NoteChunk::topic, Collectors.counting())}
     */
    static Map<String, Long> countChunksByTopicWithStream(List<NoteChunk> chunks) {
        if (chunks == null || chunks.isEmpty()) {
            return Map.of();
        }
        // TODO 练习 3：用 stream().collect(...) 一行完成分组计数！
        return Map.of();
    }

    @Test
    @DisplayName("实操验收 1：提取字数达标的长笔记标题")
    void extractLongChunkTitles_works() {
        List<NoteChunk> chunks = List.of(
                new NoteChunk("Spring", "快速入门", 300),
                new NoteChunk("MySQL", "B+树索引底层", 850),
                new NoteChunk("Redis", "缓存击穿互斥锁", 600)
        );
        Assertions.assertEquals(List.of("B+树索引底层", "缓存击穿互斥锁"), extractLongChunkTitles(chunks));
    }

    @Test
    @DisplayName("实操验收 2：过滤空白标签并保序去重")
    void cleanAndDeduplicateTags_works() {
        List<String> raw = List.of("Java", "  ", "Spring", "Java", "", "MySQL", "Spring");
        Assertions.assertEquals(List.of("Java", "Spring", "MySQL"), cleanAndDeduplicateTags(raw));
    }

    @Test
    @DisplayName("实操验收 3：使用 groupingBy + counting 统计各专题切片数")
    void countChunksByTopicWithStream_works() {
        List<NoteChunk> chunks = List.of(
                new NoteChunk("Spring", "IoC", 500),
                new NoteChunk("MySQL", "索引", 800),
                new NoteChunk("Spring", "AOP", 600)
        );
        Map<String, Long> counts = countChunksByTopicWithStream(chunks);
        Assertions.assertEquals(2L, counts.get("Spring"));
        Assertions.assertEquals(1L, counts.get("MySQL"));
    }
}
