public class HybridInhert {

    public static void main(String[] args) {
        car c = new car(); // single inherit
        Fare f = new Fare();//multilevel inherit
    }
}

class Vehicle {

    Vehicle() {
        System.out.println("Iam vehicle");
    }
}

class car extends Vehicle {

    car() {
        System.out.println("Iam car");
    }
}

class Bus extends Vehicle {

    Bus() {
        System.out.println("This is bus");
    }
}

class Fare extends Bus {

    Fare() {
        System.out.println("Iam fare");
    }
}