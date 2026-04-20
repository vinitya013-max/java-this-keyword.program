class Animal {
    void show() {
        System.out.println("Animal class");
    }

    void call() {
        this.show(); // runtime polymorphism
    }
}

class Dog extends Animal {
    void show() {
        System.out.println("Dog class");
    }

    public static void main(String[] args) {
        Animal a = new Dog();
        a.call();
    }
}
