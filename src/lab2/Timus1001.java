package lab2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Locale;
import java.util.StringTokenizer;

public class Timus1001 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));

        ArrayList<Long> numbers = new ArrayList<>();
        String line;

        while ((line = reader.readLine()) != null) {
            StringTokenizer tokenizer = new StringTokenizer(line);

            while (tokenizer.hasMoreTokens()) {
                numbers.add(Long.parseLong(tokenizer.nextToken()));
            }
        }

        for (int i = numbers.size() - 1; i >= 0; i--) {
            double root = Math.sqrt(numbers.get(i));
            System.out.printf(Locale.US, "%.4f%n", root);
        }
    }
}
