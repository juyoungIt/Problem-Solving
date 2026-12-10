// BOJ - 3230
// Problem Sheet - https://acmicpc.net/problem/3230

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        List<Integer> firstRank = new ArrayList<>(n);
        for (int i=1; i<= n; i++) {
            int rank = Integer.parseInt(br.readLine());
            firstRank.add(rank - 1, i);
        }
        List<Integer> secondRank = new ArrayList<>(m);
        for (int i=m-1; i>=0; i--) {
            int rank = Integer.parseInt(br.readLine());
            secondRank.add(rank - 1, firstRank.get(i));
        }
        System.out.printf("%d\n%d\n%d", secondRank.get(0), secondRank.get(1), secondRank.get(2));
        br.close();
    }
}