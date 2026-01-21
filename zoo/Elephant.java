package zoo;

public class Elephant extends Animal {
    public Elephant(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("trumpet!");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
    }
}
