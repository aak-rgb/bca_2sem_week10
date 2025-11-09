package q3;

public class q3 {

    void minMaxAdd(int a, int b) {
        int min = (a < b) ? a : b;
        int max = (a > b) ? a : b;
        int sum = a + b;
        System.out.println("Integer: min=" + min + ", max=" + max + ", sum=" + sum);
    }
    void minMaxAdd(double a, double b) {
        double min = (a < b) ? a : b;
        double max = (a > b) ? a : b;
        double sum = a + b;
        System.out.println("Double: min=" + min + ", max=" + max + ", sum=" + sum);
    }
    void minMaxAdd(char a, char b) {
        char min = (a < b) ? a : b;
        char max = (a > b) ? a : b;
        String sum = "" + a + b; 
        System.out.println("Char: min=" + min + ", max=" + max + ", sum=" + sum);
    }
    public static void main(String[] args) {
        q3 calc = new q3();
        calc.minMaxAdd(5, 10);
        calc.minMaxAdd(4.5, 2.3);
        calc.minMaxAdd('A', 'Z');
    }
}
