package ArrayPrac;

public class CanMake {
    public static void main (String[] args) {

        long[] arr = {802, 743, 457, 539};
        int k = 11;

        long lo = 1, hi = 802; //가능한 길이 범위

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if(canMake(arr,mid,k)) {lo = mid+1; }
            else hi = mid - 1;
        }
        System.out.println(hi);
    }

    static boolean canMake(long[] arr, long len, int k){
        long count = 0;
        for (long l : arr) count += l/len;
        return count >= k;
    }
}
