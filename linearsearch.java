public class linearsearch{
    public static void main(String[] args) {
        int [] arr = {-9,-7,3,0,5,2,-3};
		int k = 2;
		int ans = linear(arr,k);
		System.out.println(ans);
	}
	public static int linear(int [] arr,int k){
		int n = arr.length;
		if(n == 0){
			return 0;
		}
		for(int i=0;i<n;i++){
			if(arr[i] == k){
				return i;
			}
		}
		return -1;
    }
}