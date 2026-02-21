//852
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int first = 0;
        int end = arr.length-1;
        while(first< end){
           int mid =first+(end - first)/2;
           if(arr[mid] < arr[mid+1]){
            first= mid+1;
           }else{
            end = mid;
           }
        }
        return end;
    }
}
