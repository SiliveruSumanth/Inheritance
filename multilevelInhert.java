public class multilevelInhert {
    public static void main(String[] args) {
        GrandFather g=new GrandFather();
        System.out.println();
        Father f=new Father();
        System.out.println();
        Son s=new Son();
    }
}
class GrandFather{
    GrandFather(){
        System.out.println("Iam the Grandpa");
    }
}
class Father extends GrandFather{
    Father() {
        System.out.println("Iam the Father");
    }
}
class Son extends Father{
    Son() {
        System.out.println("Iam the Son");
    }
}

