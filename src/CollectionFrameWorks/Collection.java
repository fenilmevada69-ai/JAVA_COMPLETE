package CollectionFrameWorks;
////Lists
//import java.util.*;
//public class Collection{
//    public static void print(List<String> li) {
//        Iterator<String> itr = li.iterator();
//        while (itr.hasNext()) {
//            String name = itr.next();
//            System.out.println(name);
//        }
//    }
//    public static void main(String[] args) {
////        ArrayList<String> list = new ArrayList<String>();
////        Vector<String> list = new Vector<String>();(Used when multi-threading is used!)
//        LinkedList<String> list = new LinkedList<String>();
//        list.add("Rahul");
//        list.add("Mayank");
//        list.add("Rajat");
//        list.add("Sammerr");
//        list.add("Rahul");
//        list.add("Mihir");
//        list.add("Mihir");
//        list.add("Karan");
//        print(list);
//    }
//}



////Sets(Remove Duplicate Values)
//import java.util.*;
//public class Collection{
//    public static void print(Set<String> li) {
//        Iterator<String> itr = li.iterator();
//        while (itr.hasNext()) {
//            String name = itr.next();
//            System.out.println(name);
//        }
//    }
//    public static void main(String[] args) {
////        HashSet<String> list = new HashSet<String>();                 //Does not insertion order
////        LinkedHashSet<String> list = new LinkedHashSet<String>();     //Maintain insertion order
//        TreeSet<String> list = new TreeSet<String>();                 //Set in Ascending Order
//        list.add("Rahul");
//        list.add("Rahul");
//        list.add("Mayank");
//        list.add("Rajat");
//        list.add("Sammerr");
//        list.add("Mihir");
//        list.add("Mihir");
//        list.add("Karan");
//        print(list);
//    }
//}



////Queue
//import java.util.*;
////public class Collection {
////    public static void print(Queue<String> li) {
////        Iterator<String> itr = li.iterator();
////        while (itr.hasNext()) {
////            String name = itr.next();
////            System.out.println(name);
////        }
////    }
////    public static void main(String[] args) {
////        PriorityQueue<String> list = new PriorityQueue<String>();
////        list.add("Rahul");
////        list.add("Rahul");
////        list.add("Mayank");
////        list.add("Rajat");
////        list.add("Sammerr");
////        list.add("Mihir");
////        list.add("Mihir");
////        list.add("Karan");
//////        print(list);
////        System.out.println(list.peek());
////        while(!list.isEmpty()) {
////            String name = list.poll();
////            System.out.println(name);
////        }   //prints in natural order ===> (1-9A-Za-z)
////    }
////}


//Maps
import java.util.*;
public class Collection {
    public static void main(String[] args) {
//        HashMap<Integer, String> m = new HashMap<Integer,String>();
//        LinkedHashMap<Integer, String> m = new LinkedHashMap<Integer,String>();
        TreeMap<Integer, String> m = new TreeMap<Integer, String>();
        m.put(11, "Rahul");
        m.put(2, "Krunal");
        m.put(13, "Rakesh");
        m.put(49, "Sagar");
        m.put(50, "Ankur");

        for (Map.Entry<Integer, String> e : m.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}