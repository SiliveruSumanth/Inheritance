public class Hierarchical {
    public static void main(String[] args) {
        Bus b=new Bus();
        Train t=new Train();
    }
}
class Vehicle{
    Vehicle() {
        System.out.println("This a vechile class");
    }
}
class Bus extends Vehicle{
    Bus() {
        System.out.println("This a Bus class");
    }
}
class Train extends Vehicle{
    Train() {
        System.out.println("This a Train class");
    }
}
