public class hierarchial_inheritance {
    public static void main(String[] args) {
        Mammal dobby = new Mammal();
        dobby.eat();
    }
}

//base class/parent class
class Animal {
    String color;

    void eat(){
        System.out.println("eats");
    }
    void breathe() {
        System.out.println("breathes");
    }
}


class Mammal extends Animal {
    void walk(){
        System.out.println("walks");
    }
}

class Fish extends Mammal {
    void swim(){
        System.out.println("swim");
    }
}

class Bird extends Mammal {
    void fly(){
        System.out.println("fly");
    }
}