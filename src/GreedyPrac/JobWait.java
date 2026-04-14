package GreedyPrac;

import java.util.Arrays;

public class JobWait {
    public static void main(String[] args) {
        int[] tasks = {3,1,4,1,5};
        Arrays.sort(tasks);

        int totalWait=0;
        int currentTime=0;

        for(int t : tasks){
            totalWait+=currentTime;
            currentTime+=t;
        }
    }
}
