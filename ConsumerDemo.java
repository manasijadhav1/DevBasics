import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<Integer> con=x-> System.out.println(x);
        con.accept(51);
        List<Integer> a= Arrays.asList(1,2,3);
        Consumer<List<Integer>> print=y->{
                for(int i:y)
                {
                    System.out.println(i);
                }
        };
        print.accept(a);
    }
}
