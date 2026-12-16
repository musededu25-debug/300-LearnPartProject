package com.fufu.fufuspringbootdemo3se.chapter_collection;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 集合进阶强化特训营（第二弹）：打通「Java 集合 API」到「算法刷题 & 高阶操作」的肌肉记忆桥梁。
 *
 * <p>为什么做完上午的练习还会觉得虚？因为视频课和基础业务代码里漏掉了刷题最核心的 4 个集合动作：
 * <ol>
 *   <li>基本类型数组（{@code int[]} / {@code char[]}）与包装类集合（{@code Set<Integer>}）的配合；</li>
 *   <li>{@code HashMap} 的「边走边回头查账本」模式（单次遍历，而不是先全塞进去再查）；</li>
 *   <li>用 {@code ArrayDeque} 当栈（Stack）和队列（Queue）用（工程与刷题标准姿势，彻底告别老旧的 {@code java.util.Stack}）；</li>
 *   <li>{@code Map} 一键转二维列表 {@code new ArrayList<>(map.values())} 与自定义排序 {@code list.sort(...)}。</li>
 * </ol>
 *
 * <p>食用指南：
 * <ul>
 *   <li>第一步：先点绿箭头运行最上面的 2 个 <b>L1 新武器演示 Demo</b>（视频没讲过的 {@code ArrayDeque} 和 {@code PriorityQueue}），看懂API；</li>
 *   <li>第二步：按顺序完成 <b>第 1 关 -> 第 5 关</b>（从 L2 引导逐步过渡到 L3 独立手写完整方法）。</li>
 * </ul>
 */
class CollectionAlgoBridgeDrillTest {

    // =========================================================================
    // Part 0：L1 新武器演示区（无需修改，先跑通看懂视频里没讲的 2 个刷题神器）
    // =========================================================================

    @Test
    @DisplayName("L1 演示 1：为什么不用 Stack？用 ArrayDeque 同时拿下「栈」和「队列」")
    void demo1_arrayDequeAsStackAndQueue() {
        // Why：JDK 1.0 的 java.util.Stack 继承自 Vector，每个方法都带 synchronized 锁，且允许 stack.get(1) 破坏栈规矩。
        // 现代 Java（工程 + LeetCode）统一用 ArrayDeque（底层循环数组，极快、无锁）：

        // 1. 当「栈（后进先出 LIFO，像往弹匣里压子弹）」用 —— 认准 push / pop / peek / isEmpty
        Deque<String> stack = new ArrayDeque<>();
        stack.push("第1发");
        stack.push("第2发");
        stack.push("第3发");
        // peek() 只瞄一眼栈顶，不弹出来
        Assertions.assertEquals("第3发", stack.peek());
        // pop() 把最后压进去的弹出来
        Assertions.assertEquals("第3发", stack.pop());
        Assertions.assertEquals("第2发", stack.pop());

        // 2. 当「队列（先进先出 FIFO，像食堂排队打饭）」用 —— 认准 offer / poll / peek / isEmpty
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("张三");
        queue.offer("李四");
        Assertions.assertEquals("张三", queue.peek());
        Assertions.assertEquals("张三", queue.poll());
        Assertions.assertEquals("李四", queue.poll());
    }

    @Test
    @DisplayName("L1 演示 2：自动帮你排好最小/最大值的容器 —— PriorityQueue（优先队列/堆）")
    void demo2_priorityQueueMinAndMaxHeap() {
        // Why：普通队列谁先来谁先出；PriorityQueue 不管你按什么顺序塞进去，poll() 出来的永远是当前「最小」（或最大）的元素！
        // 默认是「小根堆」（最小的永远浮在最上面 peek()）
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(50);
        minHeap.offer(10);
        minHeap.offer(30);
        Assertions.assertEquals(10, minHeap.poll());
        Assertions.assertEquals(30, minHeap.poll());

        // 想要「大根堆」（最大的浮在最上面）？传一个反转比较器 Comparator.reverseOrder() 即可
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.offer(50);
        maxHeap.offer(10);
        maxHeap.offer(30);
        Assertions.assertEquals(50, maxHeap.poll());
    }

    // =========================================================================
    // Part 1：实战闯关区（第 1 关 ~ 第 5 关）
    // =========================================================================

    /**
     * 第 1 关（Set + 基本类型数组）：找出两个整数数组的「不重复交集」。
     *
     * <p>例如：{@code nums1 = [1, 2, 2, 1]}, {@code nums2 = [2, 2, 3]} -> 返回包含 {@code 2} 的集合（顺序不限）。
     *
     * <p>集合技巧提示：
     * <ol>
     *   <li>Java 泛型不能写 {@code Set<int>}，要写包装类 {@code Set<Integer>}（遍历 {@code for (int num : nums1)} 时直接 {@code add(num)} 会自动装箱）；</li>
     *   <li>先把 {@code nums1} 里的数全放进一个 {@code Set<Integer> seenInFirst}；</li>
     *   <li>再建一个结果集 {@code Set<Integer> intersection = new HashSet<>()}（用 Set 装结果天然帮你把重复的 2 去重了！）；</li>
     *   <li>遍历 {@code nums2}，只要 {@code seenInFirst.contains(num)}，就塞进 {@code intersection}。</li>
     * </ol>
     */
    static Set<Integer> findIntersection(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0) {
            return Set.of();
        }
        // TODO 第 1 关：用两个 HashSet 找出两个 int[] 数组的无重复交集并返回
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }

        Set<Integer> result = new HashSet<>();

        for (int num : nums2) {
            if(set1.contains(num)){
                result.add(num);
            }
        }

        return result;
    }

    /**
     * 第 2 关（HashMap 边走边查模式）：在一串数字里找出「相加等于 target」的两个不同位置的下标。
     *
     * <p>例如：{@code nums = [2, 7, 11, 15]}, {@code target = 9} -> 因为 {@code nums[0] + nums[1] == 9}，返回 {@code new int[]{0, 1}}。
     * 若找不到则返回空数组 {@code new int[0]}。
     *
     * <p>为什么上午没练到这个感觉？
     * 上午我们都是先把数据全塞进 Map 再查；而刷题最精妙的是<b>「边走边回头看账本」</b>：
     * <ol>
     *   <li>建一个账本 {@code Map<Integer, Integer> indexByValue = new HashMap<>()}（Key 存数字本身，Value 存它的下标 {@code i}）；</li>
     *   <li>用普通索引循环 {@code for (int i = 0; i < nums.length; i++)} 遍历：
     *     <ul>
     *       <li>当前数字是 {@code nums[i]}，我们需要凑齐的「另一半（补数）」是 {@code int need = target - nums[i]}；</li>
     *       <li><b>先查账本</b>：如果 {@code indexByValue.containsKey(need)}，说明前面已经遇到过另一半了！直接 {@code return new int[]{indexByValue.get(need), i};}</li>
     *       <li><b>没查到再登记自己</b>：{@code indexByValue.put(nums[i], i);}（先查后存，绝不会自己和自己配对！）</li>
     *     </ul>
     *   </li>
     * </ol>
     */
    static int[] findPairIndices(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[0];
        }
        // TODO 第 2 关：实现 HashMap「先查补数 need，没查到再 put(nums[i], i)」的单次遍历查找

        Map<Integer,Integer> indexByValue = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int need = target - nums[i];
            if(indexByValue.containsKey(need)){
                return new int[]{indexByValue.get(need),i};
            }
            indexByValue.put(nums[i],i);
        }

        return new int[0];
    }

    /**
     * 第 3 关（巩固 computeIfAbsent + Map.values() 一键转二维列表）：把由相同字母组成的单词归到同一组。
     *
     * <p>例如：{@code ["eat", "tea", "tan", "ate", "nat", "bat"]}
     * -> 分成 3 组：{@code [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]}（组间顺序不限）。
     *
     * <p>集合 + 字符串组合拳提示：
     * <ol>
     *   <li>怎么知道 "eat" 和 "tea" 是一家人？把单词拆成字符数组排序后再拼回字符串，它们都会变成同一个「身份证 Key」 {@code "aet"}！
     *     <pre>{@code
     * char[] chars = word.toCharArray();
     * Arrays.sort(chars);
     * String sortedKey = new String(chars);
     *     }</pre>
     *   </li>
     *   <li>建一个分组账本 {@code Map<String, List<String>> groupsBySortedKey = new HashMap<>()}；</li>
     *   <li>用上午你死磕拿下的<b>两行拆解法 {@code computeIfAbsent}</b> 把 {@code word} 放进对应的列表里；</li>
     *   <li>最后怎么把 Map 里所有的 List 取出来变成 {@code List<List<String>>}？
     *       记住这句刷题高频收尾公式：{@code return new ArrayList<>(groupsBySortedKey.values());}</li>
     * </ol>
     */
    static List<List<String>> groupAnagrams(String[] words) {
        if (words == null || words.length == 0) {
            return List.of();
        }
        // TODO 第 3 关：用「排序后的字符串做 Key + computeIfAbsent 分组 + new ArrayList<>(map.values())」完成归类
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            // 1. 拆成字符数组 -> 排序 -> 拼回字符串，得到统一标签（如 "aet"）
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);

            // 2. 拿到这个标签对应的篮子（没有就自动新建），把原单词放进去
            List<String> bucket = groups.computeIfAbsent(sortedKey, k -> new ArrayList<>());
            bucket.add(word);
        }

        // 3. 把 Map 里所有的篮子一键打包成 List<List<String>> 返回
        return new ArrayList<>(groups.values());
    }

    /**
     * 第 4 关（ArrayDeque 当栈用）：判断只含 {@code '(', ')', '[', ']', '{', '}'} 的括号字符串是否合法闭合。
     *
     * <p>例如：{@code "([{}])"} -> {@code true}；{@code "([)]"} -> {@code false}；{@code "((("} -> {@code false}；{@code ")"} -> {@code false}。
     *
     * <p>用栈（{@code Deque<Character> stack = new ArrayDeque<>()}）的巧妙思路：
     * <ul>
     *   <li>遍历 {@code for (char ch : s.toCharArray())}：</li>
     *   <li>遇到左括号 {@code '('}，我们直接往栈里<b>压入期待遇到的右括号</b> {@code stack.push(')')}！（同理遇到 {@code '['} 压 {@code ']'}，遇到 {@code '{'} 压 {@code '}'}）；</li>
     *   <li>否则（说明遇到了右括号）：如果此时栈已经是空的 {@code stack.isEmpty()}（没左括号配对），或者弹出来的栈顶 {@code stack.pop() != ch}（括号型号对不上），直接返回 {@code false}！</li>
     *   <li>全部遍历完后，只有栈被彻底消空了（{@code return stack.isEmpty();}）才算全部闭合！</li>
     * </ul>
     */
    static boolean isValidBrackets(String s) {
        if (s == null || s.isEmpty()) {
            return true;
        }
        // 如果长度是奇数，肯定不可能两两配对，直接卫语句早返回
        if (s.length() % 2 != 0) {
            return false;
        }
        // TODO 第 4 关：用 Deque<Character> stack = new ArrayDeque<>() 完成括号配对消消乐
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            // 1. 遇到左括号，直接把「期待配对的右括号」压进栈里
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '[') {
                stack.push(']');
            } else if (ch == '{') {
                stack.push('}');
            } else {
                // 2. 遇到右括号：如果栈空了（多出右括号），或者弹出的期待盖子对不上，直接失败
                if (stack.isEmpty() || stack.pop() != ch) {
                    return false;
                }
            }
        }

// 3. 全部走完，只有栈被彻底消空（没剩下落单的左括号），才算合法
        return stack.isEmpty();

    }

    // ==================== 第 5 关（L3 综合大考：自己手写完整方法外壳！） ====================
    //
    // 需求说明（请直接在下面空白处独立写出完整的 static 方法，包括返回值、方法名、参数和卫语句）：
    // 1. 方法签名要求：
    //    static List<String> topKFrequentWords(List<String> words, int k)
    // 2. 边界卫语句：
    //    如果 words == null || words.isEmpty() || k <= 0，返回空列表 List.of()。
    // 3. 业务与算法逻辑（把集合三大件 HashMap + ArrayList + 自定义排序 一次性串起来！）：
    //    (1) 先用 Map<String, Integer> countByWord 和 getOrDefault 统计每个单词出现的次数；
    //    (2) 把所有不重复的单词取出来放进列表：List<String> uniqueWords = new ArrayList<>(countByWord.keySet());
    //    (3) 给 uniqueWords 自定义排序 uniqueWords.sort((w1, w2) -> { ... })：
    //        - 先取出两者的次数 c1 = countByWord.get(w1), c2 = countByWord.get(w2)；
    //        - 如果次数不同（!c1.equals(c2)），次数多的排前面（降序）：return Integer.compare(c2, c1);
    //        - 如果次数相同，按单词字典序升序排（"apple" 在 "banana" 前面）：return w1.compareTo(w2);
    //    (4) 截取前 k 个返回（防止 k 比总词数还大，取 Math.min(k, uniqueWords.size())）：
    //        return uniqueWords.subList(0, Math.min(k, uniqueWords.size()));

    // TODO 第 5 关：请在下方独立写出 topKFrequentWords 方法，写完后取消最下面 testLevel5 里的注释运行验收！


    // =========================================================================
    // 自动化验收区（写完一关，点左侧绿箭头跑一关！）
    // =========================================================================

    @Test
    @DisplayName("第 1 关验收：HashSet 求两个 int[] 数组的无重复交集")
    void testLevel1() {
        Assertions.assertEquals(Set.of(2), findIntersection(new int[]{1, 2, 2, 1}, new int[]{2, 2, 3}));
        Assertions.assertEquals(Set.of(4, 9), findIntersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}));
        Assertions.assertEquals(Set.of(), findIntersection(new int[]{1, 3}, new int[]{2, 4}));
    }

    @Test
    @DisplayName("第 2 关验收：HashMap 边走边回头查账本（两数下标）")
    void testLevel2() {
        Assertions.assertArrayEquals(new int[]{0, 1}, findPairIndices(new int[]{2, 7, 11, 15}, 9));
        // 注意 [3, 2, 4] 凑 6：不能用下标 0 的 3 和自己凑成 [0, 0]，应该返回 [1, 2]
        Assertions.assertArrayEquals(new int[]{1, 2}, findPairIndices(new int[]{3, 2, 4}, 6));
        Assertions.assertArrayEquals(new int[]{0, 1}, findPairIndices(new int[]{3, 3}, 6));
    }

    @Test
    @DisplayName("第 3 关验收：computeIfAbsent + Map.values() 字母异位词分组")
    void testLevel3() {
        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> groups = groupAnagrams(input);
        Assertions.assertEquals(3, groups.size(), "应该分成 3 组");

        // 为了不受组间顺序影响，把每组转成 Set 校验内容
        Set<Set<String>> actualAsSets = new HashSet<>();
        for (List<String> group : groups) {
            actualAsSets.add(new HashSet<>(group));
        }
        Set<Set<String>> expectedAsSets = Set.of(
                Set.of("eat", "tea", "ate"),
                Set.of("tan", "nat"),
                Set.of("bat")
        );
        Assertions.assertEquals(expectedAsSets, actualAsSets);
    }

    @Test
    @DisplayName("第 4 关验收：ArrayDeque 栈实现括号配对校验")
    void testLevel4() {
        Assertions.assertTrue(isValidBrackets("()[]{}"));
        Assertions.assertTrue(isValidBrackets("([{}])"));
        Assertions.assertFalse(isValidBrackets("(]"));
        Assertions.assertFalse(isValidBrackets("([)]"));
        Assertions.assertFalse(isValidBrackets("((("));
        Assertions.assertFalse(isValidBrackets(")))"));
    }

    @Test
    @DisplayName("第 5 关验收：L3 独立手写 Top-K 高频词（HashMap + List 自定义排序 + subList）")
    void testLevel5() {
        List<String> words = List.of("java", "redis", "java", "spring", "redis", "java", "mysql", "spring");
        // 频次：java(3), redis(2), spring(2), mysql(1)
        // 前 3 名：java 第 1；redis 和 spring 都是 2 次，按字母序 "redis" 在 "spring" 前面！

        // TODO 第 5 关写完方法后，取消下面两行注释点绿箭头验收：
        // Assertions.assertEquals(List.of("java", "redis", "spring"), topKFrequentWords(words, 3));
        // Assertions.assertEquals(List.of(), topKFrequentWords(List.of(), 3));
    }
}
