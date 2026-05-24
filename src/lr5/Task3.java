package lr5;

public class Task3 {

    static class Numbers {
        int first;
        int second;

        Numbers() {
            first = 0;
            second = 0;
        }

        Numbers(int value) {
            first = value;
            second = 0;
        }

        Numbers(int value1, int value2) {
            first = value1;
            second = value2;
        }

        void showValues() {
            System.out.println("Первое поле: " + first);
            System.out.println("Второе поле: " + second);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Numbers obj1 = new Numbers();
        Numbers obj2 = new Numbers(10);
        Numbers obj3 = new Numbers(10, 20);

        obj1.showValues();
        obj2.showValues();
        obj3.showValues();
    }
}