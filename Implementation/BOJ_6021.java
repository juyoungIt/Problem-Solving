// BOJ - 6021
// Problem Sheet - https://acmicpc.net/problem/6021

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int f = Integer.parseInt(st.nextToken());
        String[] dna = new String[m + f];
        for (int i=0; i<m; i++) {
            dna[i] = br.readLine();
        }
        for (int i=m; i<m+f; i++) {
            dna[i] = br.readLine();
        }
        br.close();
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<m; i++) {
            for (int j=m; j<m+f; j++) {
                int count = 0;
                for (int k=0; k<m+f; k++) {
                    if (k == i || k == j) continue;
                    boolean isValid = true;
                    for (int l=0; l<25; l++) {
                        if (!(dna[k].charAt(l) == dna[i].charAt(l) || dna[k].charAt(l) == dna[j].charAt(l))) {
                            isValid = false;
                            break;
                        }
                    }
                    if (isValid) count++;
                }
                sb.append(count).append(" ");
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}
