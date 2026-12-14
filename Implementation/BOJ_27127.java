// BOJ - 27127
// Problem Sheet - https://acmicpc.net/problem/27127

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        br.close();
        int count = 0;
        for (int fghij=1234; fghij<=11111; fghij++) {
            int abcde = 9 * fghij;
            if (isValid(abcde, fghij)) {
                count++;
                if (count == n) {
                    System.out.printf("%05d %05d\n", abcde, fghij);
                    return;
                }
            }
        }
    }

    private static boolean isValid(int abcde, int fghij) {
        boolean[] isUsed = new boolean[10];
        for (int num : new int[]{ abcde, fghij }) {
            for (int i=0; i<5; i++) {
                int digit = num % 10;
                if (isUsed[digit]) {
                    return false;
                }
                isUsed[digit] = true;
                num /= 10;
            }
        }
        return true;
    }
}
