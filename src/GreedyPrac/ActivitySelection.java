package GreedyPrac;

import java.util.Arrays;

public class ActivitySelection {
    public static void main(String[] args) {

        int[][] jobs = {{1,4},{3,5},{0,6},{5,7},{3,9},{6,10},{8,11}}; //시작,종료 쌍

        Arrays.sort(jobs, (a, b)-> a[1]-b[1]);

        int count = 1;
        int lastEnd = jobs[0][1]; //4

        for (int i = 1; i < jobs.length; i++){
            if (jobs[i][0] > lastEnd){//시작 시간이 담긴 열 [i][0]
                count++;
                lastEnd = jobs[i][1]; //갱신
            }
        }
        System.out.println(count); //가능한 작업 개수 (if 문을 만족 시키는 개수)
    }
}
