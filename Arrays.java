//1.  Array Declare + Initialize
// Way 1
// int[] arr = {1, 2, 3, 4, 5};

// Way 2
// int[] arr = new int[5];   // default 0 values


//2. Input Lena (Scanner)

// import java.util.*;

// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();

// int[] arr = new int[n];

// for(int i = 0; i < n; i++){
//     arr[i] = sc.nextInt();
// }


// 3. Print Array
// System.out.println(Arrays.toString(arr));

// //4. Traverse
// for(int i = 0; i < arr.length; i++){
//     System.out.println(arr[i]);
// }


// 4. Enhanced for:

// for(int num : arr){
//     System.out.println(num);
// }

// 5. Reverse
// int left = 0;
// int right = arr.length - 1;

// while(left < right){
//     int temp = arr[left];
//     arr[left] = arr[right];
//     arr[right] = temp;
//     left++;
//     right--;
// }

// 6. Sort
// Arrays.sort(arr);

// 7. Find Max
// int max = Integer.MIN_VALUE;

// for(int num : arr){
//     max = Math.max(max, num);
// }

// 8. Complete Array Template
// import java.util.*;

// public class Main {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int[] arr = new int[n];

//         for(int i = 0; i < n; i++){
//             arr[i] = sc.nextInt();
//         }

//         Arrays.sort(arr);

//         for(int num : arr){
//             System.out.print(num + " ");
//         }
//     }
// }

