// BOJ - 25371
// Problem Sheet - https://acmicpc.net/problem/25371

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        br.close();
        long sum = Arrays.stream(Integer.toString(n, k).split("0"))
                .filter(e -> !e.isEmpty())
                .mapToLong(Long::parseLong)
                .sum();
        System.out.println(Long.toString(sum, k));
    }
}
