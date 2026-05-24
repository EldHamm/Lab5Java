package lr5;

public class Task1 {

    static class Symbol {
        private char symbol;

        public void setSymbol(char symbol) {
            this.symbol = symbol;
        }

        public int getCode() {
            return symbol;
        }

        public void showSymbolAndCode() {
            System.out.println("Символ: " + symbol);
            System.out.println("Код символа: " + (int) symbol);
        }
    }

    public static void main(String[] args) {
        Symbol obj = new Symbol();

        obj.setSymbol('A');

        System.out.println("Код символа через метод: " + obj.getCode());
        obj.showSymbolAndCode();
    }
}