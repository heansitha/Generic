package co.istad.generictype;

import java.math.BigDecimal;
import java.security.PKCS12Attribute;
import java.util.ArrayList;
import java.util.List;

public class SchoolSystem {
    public static void main(String[] args) {
        Person Student = new Student("Dara","male",1.78,98.6);
        Person Teacher = new Teacher("Seyha","male",1.78, BigDecimal.valueOf(1500));
        Person Student2 = new Student("Koka","male",1.78,90.6);
        Person Teacher2 = new Teacher("Makara","male",1.78, BigDecimal.valueOf(1300));

        List<Person> people = new ArrayList<>();
        people.add(Student);
        people.add(Teacher);
        people.add(Student2);
        people.add(Teacher2);

        School<Person> school = new School<>();
        school.setData(people);

        school.getData().forEach(person -> {
            System.out.println("-> Name  : " + person.getName());
            System.out.println("-> Gender : " + person.getGender());
            System.out.println("-> Height : " + person.getHeight());

            if (person instanceof Student obj) {
                System.out.println("-> Score : " + obj.getScore());
            } else if (person instanceof Teacher obj) {
                System.out.println("-> Salary : " + obj.getSalary());
            } else {
                System.out.println("> Invalid information..!");
            }
            System.out.println("---------------------------------");
        });


    }
}
