public class Duck extends Animal {


    public Duck(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says Quack!");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating duck food.");
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " is tucking its head under its wing to sleep.");
    }
}
