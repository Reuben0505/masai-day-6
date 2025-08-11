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
        System.out.println();

        Map<String , Integer> teacher = new HashMap<>();
        teacher.put("Reuben1",101);
        teacher.put("Reuben2",102);
        teacher.put("Reuben3",103);
        System.out.println(teacher);

        Set<String> keySet = teacher.keySet();
        for(String key : teacher.keySet()){
            System.out.print(key + "=>" + teacher.get(key) + " ");
        }
        System.out.println();

        for(Map.Entry<String,Integer> entry : teacher.entrySet()){
            System.out.print(entry.getKey() + "=>" + entry.getValue()+ " ");
        }
        System.out.println();

        Map<String,Employee> empRecord = new HashMap<>();
        empRecord.put("Employee1 ",new Employee(001,"Reuben1",10000000.00));
        empRecord.put("Employee2 ",new Employee(002,"Reuben2",20000000.00));
        empRecord.put("Employee3 ",new Employee(003,"Reuben3",30000000.00));
        System.out.println(empRecord);

    }
}