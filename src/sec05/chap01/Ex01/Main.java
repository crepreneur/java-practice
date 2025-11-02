package sec05.chap01.Ex01;

public class Main {
    public static void main(String[] args) {

        Button button1 = new Button('a', 1, "DARK");
        Button buttonPlus = new Button('+', 3, "DARK");
        Button buttonClear = new Button('C', 2, "DARK");

        button1.place();
        buttonPlus.place();
        buttonClear.place();
    }
}
