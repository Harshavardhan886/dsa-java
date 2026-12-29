class Try{
public static void main(String[] args) {
  int[] arr = {1,2,3,4,5};
  int start = 0;
  rev(arr, start);
  for(int num : arr){
     System.out.println(num);
  }

}
static void rev(int[] arr, int start){
  int n =arr.length;
  if(start >= n-start-1){
    return;
  }
   int temp = arr[start];
   arr[start] = arr[n-start-1];
   arr[n-start-1] = temp;

rev(arr, start+1);
}

}