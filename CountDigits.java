public class CountDigits {
    public static void main(String[] args) {
        String str = "java21 pr8o6gramm21ing";
        int digits = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= '0' && ch <= '9') {
                digits++;
            }
        }

        System.out.println("No. of Digits: " + digits);
    }
}
