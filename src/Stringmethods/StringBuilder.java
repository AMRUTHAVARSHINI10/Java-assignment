package Stringmethods;

public class StringBuilder {
    public static void main(String[] args) {
        String str = "hii hello i am ur friend";

        String[] words = str.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}
