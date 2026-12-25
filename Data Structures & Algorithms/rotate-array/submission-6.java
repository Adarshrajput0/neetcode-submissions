class Solution {
    public void rotate(int[] arr, int d) {
        int n = arr.length;
        d %= n;
       
        rot(arr , 0, n - 1);
        rot(arr, 0, d-1);
        rot(arr, d , n - 1);

    }
    public static void rot( int [] arr, int start, int end){
        while(start <= end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}