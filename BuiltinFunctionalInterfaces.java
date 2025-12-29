import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class BuiltinFunctionalInterfaces {
    public static void main(String[] args) {
        Predicate<Integer> isEven= x->x%2==0;
        Function<Integer,Integer> product=x->x*x;
        Consumer<Integer> print=x-> System.out.println(x);
        Supplier<Integer> in=()->100;

        if(isEven.test(in.get()))
        {
            print.accept(product.apply(in.get()));
        }

        //With 2 inputs:

        BiPredicate<Integer,Integer> isEvenn= (x, y)->(x+y)%2==0;
        System.out.println(isEvenn.test(4,9));

        BiConsumer<String,String> printt=(x,y)->
        {
            System.out.println(x);
            System.out.println(y);

        };
        printt.accept("aa","bb");

        BiFunction<String,String,Integer> a=(x,y)->(x+y).length();
        System.out.println(a.apply("a","dns"));

        //Unary operator
        UnaryOperator<Integer>isEve= x->2*x;
        BinaryOperator<Integer>isodd=(x,y)->x+y;

        //Method Reference---> use method without invoking & in place of lambda Expression
        List<String> p= Arrays.asList("A","B","C");
        p.forEach(x-> System.out.println(x));
        p.forEach(System.out::println);


    }
}
