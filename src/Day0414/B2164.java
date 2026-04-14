package Day0414;

import java.util.*;
import java.util.Scanner;

public class B2164 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();

            Queue<Integer> q = new LinkedList<>();
            int tmp = 0;

            for(int j = 0; j <n; j++){
                q.add(j);
            }

            while (q.size() > 1) {
                q.poll(); //버리기
                q.add(q.poll()); //버린 카드의 뒷장 맨 뒤로
            }

            System.out.println(q.poll());


    }
}
