package ArrayPrac;
import java.util.*;

//이진탐색
//정렬 된 배열에서 값 찾기
public class BinarySearch {
    public static void main(String[] args) {

            int[] arr = {1,3,4,5,7,9,11,13};
            Arrays.sort(arr);
            int idx = bs(arr,7);
            System.out.println(idx);
    }

    public static int bs(int[] arr, int target){
        int low =0;
        int high = arr.length-1; //배열 끝 칸

        while(low<=high){
            int mid = (low+high)/2; //계속 반 씩 쪼갬
            if(arr[mid]==target){return mid;}
            else if (arr[mid]<target){low = mid+1;}//중간 값이 타겟보다 작으면 타겟이 오른쪾에 있음
            else if (arr[mid]>target){high = mid-1;}
        }
        return -1;
    }
}

