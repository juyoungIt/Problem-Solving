// BOJ - 22970
// Problem Sheet - https://acmicpc.net/problem/22970

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        int[] left = new int[n]; left[0] = 1;
        int[] right = new int[n]; right[n - 1] = 1;
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        br.close();
        for (int i=1; i<n; i++) {
            left[i] = (arr[i - 1] < arr[i]) ? left[i - 1] + 1 : 1;
        }
        for (int i=n-2; i>=0; i--) {
            right[i] = (arr[i + 1] < arr[i]) ? right[i + 1] + 1 : 1;
        }
        int answer = 0;
        for (int i=0; i<n; i++) {
            answer = Math.max(answer, left[i] + right[i] - 1);
        }
        System.out.println(answer);
    }
}
