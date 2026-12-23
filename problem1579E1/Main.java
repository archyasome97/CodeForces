package problem1579E1;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(
                new BufferedReader(new InputStreamReader(System.in)));
        StringBuilder sb = new StringBuilder();

        in.nextToken();
        int t = (int) in.nval;

        while (t-- > 0) {
            in.nextToken();
            int n = (int) in.nval;

            Deque<Integer> dq = new ArrayDeque<>();
            for (int i = 0; i < n; i++) {
                in.nextToken();
                int x = (int) in.nval;

                if (dq.isEmpty() || x < dq.peekFirst()) dq.addFirst(x);
                else dq.addLast(x);
            }

            for (int x : dq) sb.append(x).append(' ');
            sb.append('\n');
        }

        System.out.print(sb);
    }
}