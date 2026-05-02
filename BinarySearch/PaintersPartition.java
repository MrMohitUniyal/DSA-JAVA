// Time Complexity = O(N * log(range))
class Solution {
    public int minTime(int[] arr, int k) {
    //First we have to find min and max time to paint the boards
    //  min time = max element of an array i.e. 30
    // max time = sum of array = 80
    
    // consider min as start and max as end;
    
      int max = arr[0];
      int n = arr.length;
      
      for(int i = 1; i < n; i++){
          if(arr[i] > max) max = arr[i];
      }
        
    
       int arrSum = 0;
       for(int i = 0; i < n; i++){
           arrSum += arr[i];
       }
       
       int start = max; int end = arrSum; int ans = -1;
       
       while(start <= end){
           int mid = start + (end - start) / 2;
           
           if(isPosibleAns(arr, n , k , mid)){
               ans = arr[mid];
               end = mid - 1;
           }else{
               start = mid + 1;
           }
       }
       return ans;
    }
    
    public boolean isPosibleAns(int arr[], int n, int k, int maxTimeAllowed){
        
        int painters = 1; int time = 0;
        
        for(int i = 0 ; i < n; i++){
            if(time + arr[i] <= maxTimeAllowed){
                time += arr[i];
            }else{
                painters++;
                time = arr[i];
            }
        }
        return painters <= k;
    }
}
