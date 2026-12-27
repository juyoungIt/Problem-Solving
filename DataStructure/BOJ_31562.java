// BOJ - 31562
// Problem Sheet - https://acmicpc.net/problem/31562

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder buffer = new StringBuilder();
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        StringBuilder sb;
        Map<String, List<String>> map = new HashMap<>();
        for (int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            int t = Integer.parseInt(st.nextToken());
            String title = st.nextToken();
            sb = new StringBuilder();
            for (int j=0; j<7; j++) {
                sb.append(st.nextToken().charAt(0));
            }
            String code = sb.toString();
            String prefix = code.substring(0, 3);
            if (!map.containsKey(prefix)) {
                map.put(prefix, new ArrayList<>());
            }
            map.get(prefix).add(title);
        }
        for (int i=0; i<m; i++) {
            String code = br.readLine().replace(" ", "");
            if (!map.containsKey(code)) {
                buffer.append("!");
            } else {
                buffer.append(map.get(code).size() > 1 ? "?" : map.get(code).get(0));
            }
            buffer.append("\n");
        }
        System.out.println(buffer);
        br.close();
    }
}
