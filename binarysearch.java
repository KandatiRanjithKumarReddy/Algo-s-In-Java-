public class binarysearch{
    public static void main(String[] args){
        int [] arr = {-9,-4,-2,0,3,7,12,19,33,67};
        int target = 19;
        int ans = binary(arr, target);
        System.out.println(ans);
    }
    public static int binary(int [] arr,int target){
        int s=0;
        int e=arr.length-1;

        while(s<=e){
            int mid = s+(e-s)/2;

            if(target == arr[mid]){
                return mid;
            }
            else if(target < arr[mid]){
                e =mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return -1;
        
    }
}