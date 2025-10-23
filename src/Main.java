//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //TODO Task 4

        Person person1 = new Person("Айдана", 18, "разработчик", 200000, 30000);
        Person person2 = new Person("Айжаркын", 30, "агент по продажам", 100000, 50000);
        Person person3 = new Person("Самира", 20, "официант", 50000, 60000);
        Person person4 = new Person("Айсалкын", 27, "мастер маникюра", 90000, 70000);
        Person person5 = new Person("Айжамал", 32, "лаборант", 60000, 50000);

        Person[] people = {person1, person2, person3, person4, person5};
        for (Person person : people) {
            System.out.println("- name: " + person.name + "\nage: " + person.age + "\nwork: " + person.work + "\nsalary: "
                    + person.salary + "\nphone price: " + person.phonePrice);
        }
        Person max = people[0];
        Person min = people[0];
        Person phone = people[0];
        for (Person p : people) {
            if (p.salary > max.salary) {
                max = p;
            }
            if (p.salary < min.salary) {
                min = p;
            }
            if (p.phonePrice > phone.phonePrice) {
                phone = p;
            }
        }
        System.out.println();
        System.out.println("Самая высокая зарплата у " + max.name);
        System.out.println("Самая низкая зарплата у " + min.name);
        System.out.println("Самый дорогой телефон у " + phone.name);


    }
}