public class SquareDigit {

    public int squareDigits(int n) {


        if (n == 0){
            return 0;
        }

        String result = "";

        while (n > 0) {
            int digit = n % 10;
            int square = digit * digit;
            result = square + result;
            n = n / 10;
        }

        return Integer.parseInt(result);
    }
}