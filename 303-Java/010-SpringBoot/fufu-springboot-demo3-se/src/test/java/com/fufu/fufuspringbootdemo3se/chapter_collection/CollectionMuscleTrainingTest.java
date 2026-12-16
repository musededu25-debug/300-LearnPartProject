package com.fufu.fufuspringbootdemo3se.chapter_collection;

import java.util.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 集合工程肌肉记忆强化训练营（4 道渐进实战题：从半辅助 L2 过渡到完全独立手写方法外壳 L3）。
 *
 * <p>建议顺序：先把 TechBrainCollectionPracticeTest 的第 3 关改绿，再按题号 1 -> 4 依次通关本文件。
 */
class CollectionMuscleTrainingTest {

    record StudentScore(String name, String grade) {
    }

    record Note(Long id, String title) {
    }

    // ==================== 训练 1：Set O(1) 查表过滤 ====================

    /**
     * 训练 1：过滤掉用户提问中的停用词（如 "的"、"了"、"吗"），保留有效检索词并维持原顺序。
     *
     * <p>工程直觉：判断“某个词在不在黑名单里”一律用 {@code Set.contains}（哈希一步到位），不要用 {@code List.contains}。
     */
    static List<String> filterStopWords(List<String> words, Set<String> stopWords) {
        if (words == null || words.isEmpty()) {
            return List.of();
        }
        List<String> validWords = new ArrayList<>();
        // TODO 训练 1：
        //  遍历 words，如果 stopWords 为 null 或者 stopWords 不包含当前词（!stopWords.contains(word)），
        //  就把它加进 validWords 中。



        //便利把链表里面包含stop的去掉
        for (String word : words) {
            if(stopWords == null || !stopWords.contains(word)){
                validWords.add(word);
            }
        }

        return validWords;
    }

    // ==================== 训练 2：getOrDefault 计数 + entrySet 打擂台 ====================

    /**
     * 训练 2：找出用户错题记录中出现次数最多的「头号薄弱专题」。
     *
     * <p>提示（分两步写，非常清晰）：
     * 1. 先建一个 {@code Map<String, Integer> countByTopic}，用你刚学会的 {@code getOrDefault} 统计每个专题的次数；
     * 2. 再用昨天学的 {@code for (Map.Entry<String, Integer> entry : countByTopic.entrySet())} 遍历账本，
     *    拿两个变量 {@code String topTopic = ""} 和 {@code int maxCount = 0} 打擂台找出次数最大的 key！
     */
    static String findMostFrequentMistakeTopic(List<String> mistakeTopics) {
        if (mistakeTopics == null || mistakeTopics.isEmpty()) {
            return "";
        }
        // TODO 训练 2：独立写出「Map 统计次数 + entrySet 遍历找最大值」两步组合拳！

        //创建map集合存放错题以及错误的次数
        Map<String ,Integer> map =new HashMap<>();
        //循环统计
        for (String mistakeTopic : mistakeTopics) {
            int oldCount = map.getOrDefault(mistakeTopic,0);
            map.put(mistakeTopic,oldCount + 1);
        }

        String topTopic = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                topTopic = entry.getKey(); // 刷新最高分的同时，直接记下新擂主的名字！
            }
        }
        return topTopic;
    }

    // ==================== 训练 3：不看提示代码，独立敲通集合嵌套分组 ====================

    /**
     * 训练 3：将学生按成绩等级（"A" / "B" / "C"）归档成「等级 -> 学生姓名列表」。
     *
     * <p>要求：这次不给现成代码提示！请用最好懂的「两行拆解法」：
     * 第 1 行：用 {@code namesByGrade.computeIfAbsent(等级, k -> new ArrayList<>())} 拿到对应的 List 抽屉；
     * 第 2 行：往拿到的 List 抽屉里 {@code .add(学生姓名)}。
     * （注意：取 record 字段记得带括号 {@code student.grade()} 和 {@code student.name()}，且 Lambda 形参名 k 别和局部变量重名！）
     */
    static Map<String, List<String>> groupStudentNamesByGrade(List<StudentScore> scores) {
        if (scores == null || scores.isEmpty()) {
            return Map.of();
        }
        Map<String, List<String>> namesByGrade = new HashMap<>();
        // TODO 训练 3：亲手敲出循环与两行分组逻辑！
        for (StudentScore score : scores) {
            namesByGrade.computeIfAbsent(score.grade , key -> new ArrayList<>()).add(score.name);
        }

        return namesByGrade;
    }

    // ==================== 训练 4（L3 脱壳独立写）：List 转 Map<ID, 对象> ====================

    /*
     * 🎯 训练 4 挑战说明（治好“离开架子自己写不出”！）：
     * 后端开发每天必写高频操作 —— 从数据库查出 List<Note> 后，转成 Map<Long, Note>（key 是 note.id()，value 是 note 对象本身），
     * 方便后续按 ID 直接 map.get(id) 秒查（若遇到相同 id，后面的覆盖前面的即可）。
     *
     * 请把下面这 3 行占位方法【整段删掉】，由你自己从方法签名第一行开始完整手敲：
     *   1. 方法签名：static Map<Long, Note> buildNoteByIdMap(List<Note> notes)
     *   2. 开头门卫：如果 notes 为 null 或 isEmpty()，直接 return Map.of();
     *   3. 建 HashMap -> for 循环遍历 notes 并 put(note.id(), note) -> return 该 Map！
     */


    //查询的是单链list返回的是map,map里面的key是id号，value是note对象
    static Map<Long , Note> buildNoteByIdMap(List<Note> list){
        if(list ==null || list.isEmpty()){
            return Map.of();
        }

        //list里面的not里面有id和title的数据
        Map<Long, Note>  map = new HashMap<>();
        for (Note note : list) {
            map.put(note.id, note);
        }
        return map;
    }

    // ==================== 自动验收单元测试 ====================

    @Test
    @DisplayName("训练 1：利用 Set 快速过滤停用词并保持原词序")
    void filterStopWords_filtersCorrectly() {
        List<String> words = List.of("Spring", "的", "事务", "失效", "了", "吗");
        Set<String> stopWords = Set.of("的", "了", "吗");

        Assertions.assertEquals(List.of("Spring", "事务", "失效"), filterStopWords(words, stopWords));
        Assertions.assertEquals(List.of(), filterStopWords(null, stopWords));
    }

    @Test
    @DisplayName("训练 2：Map 计数结合 entrySet 遍历找出最高频错题专题")
    void findMostFrequentMistakeTopic_findsTopTopic() {
        List<String> logs = List.of("Spring", "MySQL", "Redis", "MySQL", "Spring", "MySQL");

        Assertions.assertEquals("MySQL", findMostFrequentMistakeTopic(logs));
        Assertions.assertEquals("", findMostFrequentMistakeTopic(List.of()));
    }

    @Test
    @DisplayName("训练 3：按成绩等级嵌套归档学生姓名列表")
    void groupStudentNamesByGrade_groupsCorrectly() {
        List<StudentScore> scores = List.of(
                new StudentScore("张三", "A"),
                new StudentScore("李四", "B"),
                new StudentScore("王五", "A"),
                new StudentScore("赵六", "B")
        );

        Map<String, List<String>> result = groupStudentNamesByGrade(scores);

        Assertions.assertEquals(List.of("张三", "王五"), result.get("A"));
        Assertions.assertEquals(List.of("李四", "赵六"), result.get("B"));
        Assertions.assertEquals(2, result.size());
    }

    @Test
    @DisplayName("训练 4（L3 独立写完整方法）：将 List<Note> 转换为按 ID 索引的 Map")
    void buildNoteByIdMap_buildsIndexCorrectly() {
        Note note1 = new Note(101L, "IoC核心");
        Note note2 = new Note(102L, "B+树索引");
        List<Note> notes = List.of(note1, note2);

        Map<Long, Note> noteById = buildNoteByIdMap(notes);

        Assertions.assertEquals(note1, noteById.get(101L));
        Assertions.assertEquals(note2, noteById.get(102L));
        Assertions.assertEquals(2, noteById.size());
        Assertions.assertEquals(Map.of(), buildNoteByIdMap(null));
    }
}
