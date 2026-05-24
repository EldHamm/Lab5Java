package lr5;

public class Task5 {

    static class MyClass {
        private int number;

        MyClass() {
            setNumber();
        }

        MyClass(int number) {
            setNumber(number);
        }

        public void setNumber() {
            number = 0;
        }

        public void setNumber(int number) {
            if (number > 100) {
                this.number = 100;
            } else {
                this.number = number;
            }
        }

        public void showNumber() {
            System.out.println("Значение поля: " + number);
        }
    }

    public static void main(String[] args) {
        MyClass obj1 = new MyClass();
        MyClass obj2 = new MyClass(50);
        MyClass obj3 = new MyClass(150);

        obj1.showNumber();
        obj2.showNumber();
        obj3.showNumber();

        obj1.setNumber(80);
        obj2.setNumber();
        obj3.setNumber(200);

        System.out.println("После изменения значений:");

        obj1.showNumber();
        obj2.showNumber();
        obj3.showNumber();
    }
}