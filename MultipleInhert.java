public class MultipleInhert {
    public static void main(String[] args) {
        FlyingCar f=new FlyingCar();
        f.flying();
        f.car();
    }
}
interface Fly{
    default void flying(){
        System.out.println("Iam flying");
    }
}
interface Car{
    default void car(){
        System.out.println("Iam Car");
    }
}
class FlyingCar implements  Fly,Car{
    FlyingCar(){
        System.out.println("Flying car");
    }
}
