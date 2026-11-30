package JavaQstns;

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
    Animal a= new Animal("Jim",20);
    Dog d = new Dog("Rex", 3);
    Cat c = new Cat("Whiskers", 5);
    Bird b = new Bird("Tweety", 2);
    a.makeSound();
    d.makeSound();
    c.makeSound();
    b.makeSound();

    }
}

 class Dog extends Animal{
    Dog(String name, int age)
    {

        super(name,age);
    }

     @Override
     void makeSound() {
         System.out.print(name+" says:Wolf");
     }
 }

 class Cat extends Animal
 {
     Cat(String name, int age)
     {
         super(name,age);
     }

     @Override
     void makeSound() {
         System.out.print(" "+name+" says:Meow");;
     }
 }

 class Bird extends Animal
 {
     Bird(String name, int age)
     {
         super(name,age);
     }

     @Override
     void makeSound() {
         System.out.print(" "+name+" says:Tweet");
     }
 }


