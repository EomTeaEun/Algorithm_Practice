package GreedyPrac;

import java.util.*;

public class MinRooms {
    public static void main(String[] args) {
        int[][] meetings = {
                {0, 30},
                {5, 10},
                {15, 20}
        };

        int result = minRooms(meetings);
        System.out.println("필요한 최소 회의실 수: " + result);
    }

    public static int minRooms(int[][] meetings) {
        int n = meetings.length;
        int[] start = new int[n];
        int[] end = new int[n];

        for(int i=0; i<n; i++){
            start[i] = meetings[i][0]; //시작하는 시간들
            end[i] = meetings[i][1]; //끝나는 시간들
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int rooms = 0;
        int maxRooms = 0;
        int s=0;
        int e=0;
        while(s<n){ //미팅 개수보다 시작하는 시간수가 작을 시
            if(start[s]<=end[e]){ //강의실 잡아줌
                rooms++;
                s++;
            }else{ //미팅 끝난 방 하나 (재사용 가능) 한 방 있음 ㅇㅇ
                rooms--;
                e++;
            }
            maxRooms = Math.max(maxRooms, rooms);
        }
        return maxRooms;
    }
}
