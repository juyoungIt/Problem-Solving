// BOJ - 28514
// Problem Sheet - https://acmicpc.net/problem/28514

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String k = br.readLine();
        String s = br.readLine();
        boolean[][] nextKeys = new boolean[26][26];
        for (int i=0; i<n; i++) {
            nextKeys[k.charAt(i) - 'a'][k.charAt((i + 1) % n) - 'a'] = true;
        }
        for (int i=0; i<s.length()-1; i++) {
            char cur = s.charAt(i);
            char next = s.charAt(i + 1);
            if (!nextKeys[cur - 'a'][next - 'a']) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
        br.close();
    }
}