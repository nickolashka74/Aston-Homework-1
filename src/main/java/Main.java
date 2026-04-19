public class Main {
    static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        System.out.println(map.get("one"));
        map.remove("one");
        System.out.println(map.get("one"));
    }
}
