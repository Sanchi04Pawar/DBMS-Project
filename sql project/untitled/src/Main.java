class Animal
{
    void animal()
    {
        System.out.print(" This is animal class");
    }
}
class Dog extends Animal {
    void Dog() {

        System.out.print(" This is Dog class");
    }
}
class Constructor_inheritance {
    public static void main(String[] args) {
        Dog dog=new Dog();
        dog.Dog();
    }
}