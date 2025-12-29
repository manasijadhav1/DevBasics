import java.util.function.Predicate;
public class PredictorDemo {
    public static void main(String[] args) {
        Predicate<Integer> isAdult=(x) -> (x>18);

       // System.out.println(isAdult.test(25));
        //System.out.println(isAdult.test(17));

        //name starts with

        Predicate<String> isStartWithA=x->x.trim().toLowerCase().startsWith("a");
        System.out.println(isStartWithA.test("Ankit"));
        Predicate<String> isEndsWitht=x->x.trim().toLowerCase().endsWith("t");
        System.out.println(isEndsWitht.test("Ankit"));


        //Combining two conditions
        Predicate<String> isAandT=isStartWithA.and(isEndsWitht);
        System.out.println(isAandT.test("Ananya"));






    }
}
