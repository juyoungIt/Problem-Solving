// BOJ - 6973
// Problem Sheet - https://acmicpc.net/problem/6973

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
            Map<String, Integer> dict = new HashMap<>();
            int code = 1;
            while (true) {
                String row = br.readLine();
                if (row == null || row.length() == 0) {
                    break;
                }
                String[] words = row.split(" ");
                for (String word : words) {
                    if (!dict.containsKey(word)) {
                        dict.put(word, code++);
                        sb.append(word).append(" ");
                        continue;
                    }
                    sb.append(dict.get(word)).append(" ");
                }
                sb.append("\n");
            }
            sb.append("\n");
        }
        System.out.println(sb);
        br.close();
    }
}
