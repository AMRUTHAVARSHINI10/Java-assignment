package character;

public class Digits_and_specialcharacter {
    public static void main(String[] args) {

        int Digits = 0;
        int Specialcharacter = 0;

        String str = "hello*&^03";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                Digits++;
            }
            else if (!Character.isLetter(ch) && !Character.isWhitespace(ch)) {
                Specialcharacter++;
            }
        }

        System.out.println("Digits = " + Digits);
        System.out.println("Special Characters = " + Specialcharacter);
    }
}