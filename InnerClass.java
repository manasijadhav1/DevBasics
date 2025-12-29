public class InnerClass {
    public static void main(String[] args) {
        A obj = new A() {
            public void show() {
                System.out.println("Hi from main class");
            }
        };
        obj.show();
    }
}

