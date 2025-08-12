package net.cyforkk.util;

/**
 * ClassName: MyHashMap
 * Package: net.cyforkk.util
 * Description:
 *
 * @Author Cyfor
 * @Create 2025/8/12 上午11:48
 * @Version 1.0
 */
// MyHashMap.java
public class MyHashMap<K, V> {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();
//        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        System.out.println("测试一：" + map.get("a"));

        map.put("a", 2);
        System.out.println("测试二：" + map.get("a"));

        System.out.println("测试三：" + map.get("b"));

        map.put("FB",3);
        map.put("Ea",4);
        System.out.println("冲突测试FB：" + map.get("FB"));
        System.out.println("冲突测试Ea:" + map.get("Ea"));

    }

    // 1. 声明数组（直接复制）
    private Node<K, V>[] table;
    private int size;
    private static final int DEFAULT_CAPACITY = 4;

    // 2. 节点类（直接复制）
    static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    // 3. 构造函数（手写！）
    public MyHashMap() {
        // >>> 您的代码 <<<
        // 提示：初始化table数组（长度=DEFAULT_CAPACITY）
        table = new Node[DEFAULT_CAPACITY];

    }

    public void put(K key, V value) {
        // 防御性编程（手写）
        if (key == null) throw new IllegalArgumentException("key不能为空");

        // >>> 您的代码 <<< （手写以下部分）
        // 步骤1：计算索引（用Math.abs防止负数）
        //   int index = ?
        int index = Math.abs(key.hashCode()) & (DEFAULT_CAPACITY - 1);
        // 步骤2：如果该位置为空
        //   if (table[index] == null) { 创建新节点并放入; size++; return; }
        if (table[index] == null) {
            table[index] = new Node<>(key, value);
            size++;
            return;
        }
        // 步骤3：遍历链表
        Node<K, V> current = table[index];
        while (true) {
            // 情况1：key已存在 → 更新value
            //   if (current.key.equals(key)) { ? }
            if (current.key.equals(key)) {
                current.value = value;
                return; // 结束方法,否则继续执行，创建新的节点
            }
            // 情况2：到达链表尾部 → 追加新节点
            //   if (current.next == null) { ? }
            if (current.next == null) {
                current.next = new Node<>(key, value);
                size++;
                break;
            }
            current = current.next;
        }
    }

    public V get(K key) {
        // >>> 从零手写 <<<
        // 1. 计算索引（同put方法）
        int index = Math.abs(key.hashCode()) & (DEFAULT_CAPACITY - 1);
        // 2. 遍历链表查找key
        if (table[index] == null)
            return null;
        // 3. 找到返回value，否则返回null
        Node<K, V> current = table[index];
        while (true) {
            if (current.key.equals(key)) {
                return current.value;
            }
            if (current.next == null) {
                return null;
            }
            current = current.next;
        }
    }
}