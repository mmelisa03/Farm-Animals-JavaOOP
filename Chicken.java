public class Chicken extends Animal {

    public Chicken(String name) {
        super(name);
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + " says Cluck!");
    }
    @Override
    public void eat() {
        System.out.println(getName() + " is pecking at grains.");
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " is roosting for the night.");
    }

}