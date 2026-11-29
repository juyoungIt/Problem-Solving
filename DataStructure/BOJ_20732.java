// BOJ - 20732
// Problem Sheet - https://acmicpc.net/problem/20732

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Set<String> proven = new HashSet<>();
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int i=1; i<=n; i++) {
            st = new StringTokenizer(br.readLine());
            while (true) {
                String token = st.nextToken();
                if (token.equals("->")) break;
                if (!proven.contains(token)) {
                    System.out.println(i);
                    return;
                }
            }
            proven.add(st.nextToken());
        }
        System.out.println("correct");
        br.close();
    }
}
