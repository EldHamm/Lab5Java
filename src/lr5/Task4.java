package lr5;

public class Task4 {

    static class MyClass {
        char symbol;
        int number;

        MyClass(int number, char symbol) {
            this.number = number;
            this.symbol = symbol;
        }

        MyClass(double value) {
            symbol = (char) value;

            int integerPart = (int) value;
            double fractionalPart = value - integerPart;

            number = (int) (fractionalPart * 100);
        }

        void showValues() {
            System.out.println("Символ: " + symbol);
            System.out.println("Число: " + number);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MyClass obj1 = new MyClass(10, 'B');
        MyClass obj2 = new MyClass(65.1267);

        obj1.showValues();
        obj2.showValues();
    }
}