public class Animal {

    String name;
    int age;

    void makeSound() {
        System.out.println(" Some Sound");
    }

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Animal a = new Animal("human",12);
        Animal d = new Dog("jacky",12);
        a.makeSound();
        d.makeSound();
        
    }
    
}

 class Dog extends Animal{
    Dog(String name, int age)
    {

        super(name,age);
    }
    
    void makeSound()
    {
        System.out.println("Hello");
    }
    

}


