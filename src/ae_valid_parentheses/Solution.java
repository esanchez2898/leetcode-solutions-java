package ae_valid_parentheses;

public class Solution {

    public static void main(String[] args) {
        String s = "{}";
        System.out.println("Is valid? " + isValid(s));
    }

    public static boolean isValid(String s) {

        if (s.length() % 2 != 0) {
            return false;
        } else {

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);

                switch (c) {
                    case '(':


                        continue;
                    case '[':

                        continue;
                    case '{':

                        continue;
                    default:

                        break;
                }

                System.out.println(c);
            }
        }

        return true;
    }
}
