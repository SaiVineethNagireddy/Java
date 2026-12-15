public class DebugDemo2 {

    static int add(int a, int b) {
        return a + b;
    }

    static int multiply(int x, int y) {
        int sum = add(x, y);
        return sum * 2;
    }

    public static void main(String[] args) {
        int result = multiply(10, 20);
        System.out.println(result);
    }
}