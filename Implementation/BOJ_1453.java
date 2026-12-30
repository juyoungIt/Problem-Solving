// BOJ - 1453
// Problem Sheet - https://acmicpc.net/problem/1453

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        boolean[] isOccupied = new boolean[101];
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        int rejectCount = 0;
        for (int i=0; i<n; i++) {
            int index = Integer.parseInt(st.nextToken());
            if (isOccupied[index]) {
                rejectCount++;
                continue;
            }
            isOccupied[index] = true;
        }
        System.out.println(rejectCount);
    }
}
