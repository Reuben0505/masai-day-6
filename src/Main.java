import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> alphabets = new ArrayList<>();
        alphabets.add("A");
        alphabets.add("B");
        alphabets.add("C");
        alphabets.add("D");

        Iterator<String> itr = alphabets.iterator();
        while (itr.hasNext()){
            System.out.print(itr.next() + " ");
        }
        System.out.println();

        ArrayList<String> employees = new ArrayList<>();
        employees.add("Reuben1");
        employees.add("Reuben2");
        employees.add("Reuben3");
        employees.add("Reuben4");

        System.out.println(employees);
        System.out.println(employees.get(1));
        System.out.println();

        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("task1");
        tasks.add("task2");
        tasks.addFirst("task3");
        tasks.addLast("task4");
        System.out.println(tasks);
        System.out.println();

        HashSet<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("USA");
        countries.add("India");
        System.out.println(countries);
        System.out.println();

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(50);
        pq.add(10);
        pq.add(20);
        pq.add(40);
        pq.add(30);

        while (!pq.isEmpty()){
            System.out.print(pq.poll() + " ");
        }
        System.out.println("\n");

        ArrayDeque<String> numbers = new ArrayDeque<>();
        numbers.add("One");
        numbers.addFirst("Zero");
        numbers.addLast("Two");
        System.out.println(numbers);

        System.out.println();

        HashMap<Integer,String> students = new HashMap<>();
        students.put(101,"Reuben1");
        students.put(102,"Reuben2");
        students.put(103,"Reuben3");
        System.out.println(students.get(103));
        System.out.println(students);

    }
}