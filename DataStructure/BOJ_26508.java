// BOJ - 26508
// Problem Sheet - https://acmicpc.net/problem/26508

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Map<Character, String> encrypt = new HashMap<>();
        Map<String, Character> decrypt = new HashMap<>();
        for (int i=0; i<26; i++) {
            String row = br.readLine();
            char c = row.charAt(0);
            String code = row.substring(1);
            encrypt.put(c, code);
            decrypt.put(code, c);
        }
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
            String[] row = br.readLine().split("#");
            for (String s : row) {
                int cur = 0;
                while (cur < s.length()) {
                    String sub = s.substring(cur, cur + 2);
                    if (decrypt.containsKey(sub)) {
                        sb.append(decrypt.get(sub));
                        cur += 2;
                        continue;
                    }
                    sub = s.substring(cur, cur + 3);
                    sb.append(decrypt.get(sub));
                    cur += 3;
                }
                sb.append(" ");
            }
            sb.append("\n");
        }
        n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
            String[] row = br.readLine().split(" ");
            boolean isFirst = true;
            for (String s : row) {
                if (!isFirst) sb.append("#");
                for (int i=0; i<s.length(); i++) {
                    sb.append(encrypt.get(s.charAt(i)));
                }
                isFirst = false;
            }
            sb.append("\n");
        }
        System.out.println(sb);
        br.close();
    }
}
