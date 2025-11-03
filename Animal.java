public abstract class Animal {
    
    private String name; 

    public Animal(String name) {
        this.name = name; 
    }
    public String getName() {
        return name; 
    }
        // Abstract method, each animal will make its own sound
    public abstract void makeSound();

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(getName() + " is sleeping.");
    }
}