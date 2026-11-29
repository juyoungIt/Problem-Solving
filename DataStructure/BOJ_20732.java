// BOJ - 20732
// Problem Sheet - https://acmicpc.net/problem/20732

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Set<String> proven = new HashSet<>();
        int n = Integer.parseInt(br.readLine());
        for (int i=1; i<=n; i++) {
            String[] row = Arrays.stream(br.readLine().split("->"))
                .map(String::trim)
                .filter(e -> e.length() > 0)
                .toArray(String[]::new);
            if (row.length == 1) {
                proven.add(row[0]);
                continue;
            }
            String[] a = row[0].split(" ");
            String b = row[1];
            for (String e : a) {
                if (!proven.contains(e)) {
                    System.out.println(i);
                    return;
                }
            }
            proven.add(b);
        }
        System.out.println("correct");
        br.close();
    }
}
