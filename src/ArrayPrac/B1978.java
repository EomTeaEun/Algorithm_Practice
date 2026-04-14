package ArrayPrac;

import java.util.Scanner;

public class B1978 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int cnt = 0;

        for (int i = 0; i < N; i++) {
            int a = sc.nextInt();
            boolean isprime = true;

            if(a==1){
                isprime = false;
                continue;
            }

            for (int j = 2; j<a; j++) {
                if(a%j==0){
                    isprime = false;
                    break;
                }else{
                    isprime = true;
                }
            }

            if(isprime==true){
                cnt++;
            }

        }
        System.out.println(cnt);
    }
}
