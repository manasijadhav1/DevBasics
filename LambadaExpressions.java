
public class LambadaExpressions {
    public static void main(String[] args) {
        int x=10;//data field should be final or effectively final
        A obj = () -> System.out.println("ValueOf: X="+x);
        obj.show();
    }
}

