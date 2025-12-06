package Test28;
import java.util.*;
public class PersonComparatorExample {
    // Person 类
    static class Person {
        private String name;
        private int age;
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        public String getName() {
            return name;
        }
        public int getAge() {
            return age;
        }
        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }
    // 按年龄升序的比较器
    static class AgeComparator implements Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return Integer.compare(p1.getAge(), p2.getAge());
        }
    }
    public static void main(String[] args) {
        // 创建 Person 列表
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("张三", 25));
        persons.add(new Person("李四", 30));
        persons.add(new Person("王五", 20));
        persons.add(new Person("赵六", 35));
        persons.add(new Person("孙七", 28));
        // 使用 Comparator 按年龄升序排序
        Collections.sort(persons, new AgeComparator());
        // 输出排序结果
        System.out.println("按年龄升序排序：");
        for (Person person : persons) {
            System.out.println(person);
        }
    }
}