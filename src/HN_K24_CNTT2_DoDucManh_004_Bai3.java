import java.util.Scanner;

public class HN_K24_CNTT2_DoDucManh_004_Bai3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so phan tu cho mang: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i<n; i++){
            System.out.print("Nhap phan tu thu" + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }
        System.out.println("Mang ban dau: ");
        for(int i = 0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nNhap so k: ");
        int K = sc.nextInt();
        int check = 0, num1 = 0, num2 = 0;
        for (int i = 0; i < n; i++){
            for(int j = 0; j<n; j++){
                if(arr[i] == arr[j]){
                    break;
                } else if (arr[i] + arr[j] == K) {
                    num1 = arr[i];
                    num2 = arr[j];
                    check++;
                    break;
                }
            }
            if(check==1){
                System.out.println("Cap so co tong bang " + K + " la: " + num1 + " va " + num2);
                break;
            }
        }
    }

}
