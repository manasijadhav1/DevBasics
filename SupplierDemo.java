import java.util.function.Supplier;
public class SupplierDemo {
    public static void main(String[] args) {
       Supplier<String> str=()-> "String";
        System.out.println(str.get());
    }
}
