public class Pig extends Animal {

    public Pig(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says Oink!");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating slop.");
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " is snoring while sleeping.");
    }
}