package ArrayPrac;

import java.util.*;

public class B2577 {
    public static void main(String[]arg) {


        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        int mul = A * B * C;
        int[]cnt = new int[10]; //1-10 의 숫자가 각각 몇 번 나오는지 기록
        String str = mul + "";
        int num = 0;

        for (int i = 0; i < str.length(); i++){
            num = str.charAt(i)-'0';
            cnt[num]++;
        }

        for(int j=0; j<cnt.length; j++){
            System.out.println(cnt[j]);
        }


    }
}
