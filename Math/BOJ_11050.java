// BOJ - 11050
// Problem Sheet - https://acmicpc.net/problem/11050

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        br.close();
        System.out.println(factorial(n) / (factorial(k) * factorial(n - k)));
    }

    private static int factorial(int n) {
        if (n == 0) return 1;
        else return n * factorial(n - 1);
    }
}
