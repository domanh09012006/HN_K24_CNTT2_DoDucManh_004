import java.util.Scanner;

public class HN_K24_CNTT2_DoDucManh_004_Bai2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so phan tu cho mang: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            System.out.println("Nhap phan tu thu " + (i + 1) + ":");
            arr[i] = sc.nextInt();
        }
        System.out.println("Mang ban dau: ");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
        // Mang doi xung
        boolean checkArr = true;
        for(int i = 0; i < n / 2; i++) {
            if (arr[i] != arr[n - 1 - i]) {
                checkArr = false;
                break;
            }
        }
        if(checkArr) {
            System.out.println("Mang doi xung");
        } else {
            System.out.println("Mang khong doi xung");
        }
        //So lan xuat hien
        int count = 0, countMax = 0, num = 0;
        for(int i = 0; i<n; i++){
            count = 0;
            for(int j = 0; j<n; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count > countMax){
                countMax = count;
                num = arr[i];
            }
        }
        System.out.println("So co so lan xuat hien nhieu nhat la so " + num + " voi" + countMax +"an");
    }
}
