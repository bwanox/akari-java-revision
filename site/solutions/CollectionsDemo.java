import java.util.*;
public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Java"); list.add("C++"); list.add("Java");
        Set<String> set = new HashSet<>(list);
        Map<String,Integer> notes = new HashMap<>();
        notes.put("TD1", 14);
        System.out.println(list);
        System.out.println(set);
        System.out.println(notes.get("TD1"));
    }
}
