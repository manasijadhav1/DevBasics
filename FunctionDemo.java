import java.util.function.Function;
public class FunctionDemo {
    public static void main(String[] args) {
        Function<Integer,Integer> doubleIt=x->2*x;
        System.out.println(doubleIt.apply(20));
        Function<Integer,Integer> tripleIt=x->3*x;
        System.out.println(tripleIt.apply(20));

        //addThen-does process one after anither
        System.out.println(doubleIt.andThen(tripleIt).apply(20));

        //Compose-opposit eof abdTHEN- does prosess in reverse order thn addThen
        System.out.println(doubleIt.compose(tripleIt).apply(20));

        //Identity
        Function<Integer,Integer> a=Function.identity();
        int i=a.apply(5);
        System.out.println(i);




    }
}

