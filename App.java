public class App {
    public static void main(String[] args) throws Exception {
        
        int a[] = { 12, 35, 1, 10, 34, 1 };
        int n = a.length;

        int answer = findSecondLargest(a, n);
        System.out.println("The second largest element in the array is: " + answer);

    }

    public static int findSecondLargest(int[] arr, int n) {

		int find = 0;
		int second = -1;

		for (int i = 0; i < n; i++){
			if(arr[i] > arr[find]){
				second = find;
				find = i;
			}
            else if(arr[i] < arr[find]){
                if(second == -1 || arr[second] < arr[i]){
                    second = i;
                }
            }
		}
		return arr[second];
	}
}
