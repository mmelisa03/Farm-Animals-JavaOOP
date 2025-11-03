public class Cow extends Animal {

    public Cow(String name) {
        super(name);    
}

  @Override
    public void makeSound() {
        System.out.println(getName() + " says Moo!");
    }

  @Override
    public void eat() {
        System.out.println(getName() + " is grazing on grass.");
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " is lying down in the field to sleep.");
    }
}

    