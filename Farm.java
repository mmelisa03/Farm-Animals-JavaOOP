public class Farm {
    public static void main(String[] args) {
        Animal cow = new Cow("Bessie");
        Animal pig = new Pig("Porky");
        Animal chicken = new Chicken("Henrietta");

        Animal[] farmAnimals = {cow, pig, chicken};
        
        for (Animal animal : farmAnimals) {
            animal.makeSound();
            animal.eat();
            animal.sleep();
            System.out.println();
        }
    }
}