class Vechile{
    Vechile(){
        System.out.println("This is the Vechile class");
    }
}
class Car extends Vechile{
    Car(){
        System.out.println("This is the Car class");
    }
}
class singleInhert{
    public static void main(String[] args) {
        Car v=new Car();
    }
}