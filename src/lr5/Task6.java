package lr5;

public class Task6 {

    static class MyClass {
        private int min;
        private int max;

        MyClass(int number) {
            min = number;
            max = number;
        }

        MyClass(int number1, int number2) {
            setValues(number1, number2);
        }

        public void setValues(int number) {
            if (number > max) {
                max = number;
            }

            if (number < min) {
                min = number;
            }
        }

        public void setValues(int number1, int number2) {
            if (number1 > number2) {
                max = number1;
                min = number2;
            } else {
                max = number2;
                min = number1;
            }
        }

        public void showValues() {
            System.out.println("Минимальное значение: " + min);
            System.out.println("Максимальное значение: " + max);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MyClass obj = new MyClass(10, 20);

        obj.showValues();

        obj.setValues(5);
        obj.showValues();

        obj.setValues(30);
        obj.setValues(3);
        obj.showValues();
    }
}