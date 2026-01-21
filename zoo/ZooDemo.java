package zoo;

import java.util.ArrayList;

public class ZooDemo {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Lion("test", 123456));
        animals.add(new Elephant("test", 12345));
        animals.add(new Monkey("test", 13579));

        for (Animal animal : animals) {
            animal.displayInfo();
            animal.eat();
            animal.sleep();
            animal.makeSound(3);
            System.out.println();
        }
    }
}
