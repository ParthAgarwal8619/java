// COLLECTIONS – Complete From Start
// 🔹 ArrayList
// import java.util.*;

// ArrayList<Integer> list = new ArrayList<>();

// list.add(10);
// list.add(20);

// System.out.println(list.get(0));
// list.remove(0);
// System.out.println(list.size());

// 🔹 HashSet
// HashSet<Integer> set = new HashSet<>();

// set.add(10);
// set.add(20);
// set.add(10);  // duplicate ignore

// System.out.println(set.contains(10));

// 🔹 HashMap
// HashMap<Integer, Integer> map = new HashMap<>();

// map.put(1, 100);
// map.put(2, 200);

// System.out.println(map.get(1));
// System.out.println(map.containsKey(2));


// Loop Map:

// for(Map.Entry<Integer,Integer> entry : map.entrySet()){
//     System.out.println(entry.getKey() + " " + entry.getValue());
// }

// 🔹 Queue
// Queue<Integer> q = new LinkedList<>();

// q.add(10);
// q.add(20);

// System.out.println(q.poll());

// 🔹 PriorityQueue
// PriorityQueue<Integer> pq = new PriorityQueue<>();

// pq.add(5);
// pq.add(1);

// System.out.println(pq.poll());  // smallest first

// 🔥 Complete Collections Template
// import java.util.*;

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);

//         HashSet<Integer> set = new HashSet<>();
//         set.add(5);

//         HashMap<Integer,Integer> map = new HashMap<>();
//         map.put(1,100);

//         System.out.println(list);
//         System.out.println(set);
//         System.out.println(map);
//     }
// }