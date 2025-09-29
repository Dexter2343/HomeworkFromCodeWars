public class Troll{
    public static String disemvowel(String str) {
        String vowels = "aeiouAEIOU";
        String result = "";
        for (char ch : str.toCharArray()) {
            if (vowels.contains(String.valueOf(ch))) {
                continue;
            } else{
                result = result + ch;
            }
        }
        return result;
    }

}