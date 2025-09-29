public class Vowels {

    static String letters = "aeiou";


    public static int getCount(String str) {
        int count = 0;

        for (char ch : str.toCharArray()) {
            if ("aeiou".contains(String.valueOf(ch))) {
                count++;
            }
        }
        return count;
    }

}