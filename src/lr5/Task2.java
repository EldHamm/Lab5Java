package lr5;

public class Task2 {

    static class SymbolRange {
        char first;
        char second;

        public void showRange() {
            char start;
            char end;

            if (first < second) {
                start = first;
                end = second;
            } else {
                start = second;
                end = first;
            }

            for (char ch = start; ch <= end; ch++) {
                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        SymbolRange obj = new SymbolRange();

        obj.first = 'A';
        obj.second = 'D';

        obj.showRange();
    }
}