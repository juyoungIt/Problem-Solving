// BOJ - 14382
// Problem Sheet - https://acmicpc.net/problem/14382

import java.io.*;

public class Main {

    private static final String FORMAT = "Case #%d: %s\n";

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for (int i=1; i<=t; i++) {
            int n = Integer.parseInt(br.readLine());
            if (n == 0) {
                sb.append(String.format(FORMAT, i, "INSOMNIA"));
                continue;
            }
            boolean[] isUsed = new boolean[10];
            int seq = 1;
            while (!isFinished(isUsed)) {
                int cur = n * seq++;
                while (cur > 0) {
                    isUsed[cur % 10] = true;
                    cur /= 10;
                }
            }
            sb.append(String.format(FORMAT, i, n * (seq - 1)));
        }
        System.out.println(sb);
        br.close();
    }

    private static boolean isFinished(boolean[] arr) {
        for (boolean b : arr) {
            if (!b) return false;
        }
        return true;
    }
}