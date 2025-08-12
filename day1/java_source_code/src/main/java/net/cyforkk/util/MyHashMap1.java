package net.cyforkk.util;

/**
 * ClassName: MyHashMap1
 * Package: net.cyforkk.util
 * Description:
 *
 * @Author Cyfor
 * @Create 2025/8/12 下午2:15
 * @Version 1.0
 */
public class MyHashMap1<K, V> {
    public static void main(String[] args) {
        MyHashMap1<String, Integer> map = new MyHashMap1<>();
        map.put("a", 1);
        System.out.println("测试一：" + map.get("a")); // 1

        map.put("a", 2);
        System.out.println("测试二：" + map.get("a")); // 2

        System.out.println("测试三：" + map.get("b")); // null

        map.put("FB", 3);
        map.put("Ea", 4); // 与FB哈希值相同

        System.out.println("冲突测试FB：" + map.get("FB")); // 3
        System.out.println("冲突测试Ea：" + map.get("Ea")); // 4

        // 测试扩容
        map.put("c", 5);
        map.put("d", 6);
        map.put("e", 7); // 触发扩容
        System.out.println("扩容测试：" + map.get("e")); // 7
        System.out.println(map.capacity);
    }
    private Node<K, V>[] table;  //存放数据的数组
    private int size;   //当前（已存放数据）数组的长度
    private int capacity;   //数组长度
    private int threshold;  //扩容的临界值
    private static final float LOAD_FACTOR = 0.75f; //扩容临界值的负载因子常量
    private static final int DEFAULT_CAPACITY = 4;  //默认数组长度


    //静态内部类
    static class Node<K, V> {
        final K key;
        V value;
        final int hash;
        Node<K, V> next;

        Node(K key, V value, int hash) {
            this.key = key;
            this.value = value;
            this.hash = hash;
        }
    }

    MyHashMap1() {
        capacity = DEFAULT_CAPACITY;
        table = new Node[capacity];
        threshold = (int) (capacity * LOAD_FACTOR);
    }

    public void put(K key, V value) {
        //防御机制，key不能为空
        if (key == null) {
            throw new IllegalArgumentException("key为空");
        }

        //找索引
        int hash = key.hashCode();
        int index = hash & (capacity - 1);

        //判断当前位置是否为空
        if (table[index] == null) {
            table[index] = new Node<>(key, value, hash);
            size++;
            return;
        }
        Node<K, V> current = table[index];
        Node<K, V> prev = null;
        //不为空就遍历链表
        while (current != null) {
            if(current.key.equals(key) && current.hash == hash){
                current.value = value;
                return ;
            }
            prev = current;
            current = current.next;
        }
        // 创建新节点（添加到链表尾部）JDK8为尾部，JDK7为头部
        Node<K, V> newNode = new Node<>(key, value, hash);
        prev.next = newNode;
        size++;
        //放在后面，放在前面和放在后面算出的索引不同（个人感觉更规范）
        if(size >= threshold){
            resize();
        }


    }

    public V get(K key){
        //获取索引
        int hash = key.hashCode();
        int index = hash & (capacity - 1);

        //判断当前索引是否为null
        if(table[index] == null ){
            return null;
        }

        //遍历查询
        Node<K, V> current = table[index];
        while (current != null) {
            if(current.hash == hash && current.key.equals(key))
            {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    //尾插法
    private void resize() {
        // 保存旧表
        Node<K,V>[] oldTable = table;

        // 扩容：容量翻倍
        capacity = capacity * 2;
        threshold = (int) (capacity * LOAD_FACTOR);

        // 创建新表
        table = new Node[capacity];

        // 重新哈希所有节点
        for (int i = 0; i < oldTable.length; i++) {
            Node<K,V> current = oldTable[i];
            while (current != null) {
                // 保存下一个节点
                Node<K,V> next = current.next;

                // 重新计算索引
                int newIndex = current.hash & (capacity - 1);

                // 清空当前节点的next指针
                current.next = null;

                // 尾插法插入节点
                if (table[newIndex] == null) {
                    // 如果该位置为空，直接放入
                    table[newIndex] = current;
                } else {
                    // 如果该位置不为空，找到链表尾部插入
                    Node<K,V> tail = table[newIndex];
                    while (tail.next != null) {
                        tail = tail.next;
                    }
                    tail.next = current;
                }

                // 移动到下一个节点
                current = next;
            }
        }
    }

}
