import java.util.Scanner;

public class HN_K24_CNTT2_DoDucManh_004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int checkNum = 0, checkStr = 0, checkChar = 0;
        System.out.print("Nhập chuỗi: ");
        String str = sc.nextLine();
//Bai 1
        for(int i = 0; i<str.length(); i++){
            if(str.charAt(i) >= '0' && str.charAt(i)<= '9'){
                checkNum++;
            }else if((str.charAt(i) >= 'a' && str.charAt(i)<= 'z') || (str.charAt(i) >= 'A' && str.charAt(i)<= 'Z')){
                checkStr++;
            }else{
                checkChar++;
            }
        }
        System.out.println("So ki tu so: "+ checkNum);
        System.out.println("So ki tu chu: "+ checkStr);
        System.out.println("So ki tu dac biet: "+ checkChar);

        // Chuoi doi xung
        String strReverse = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            strReverse += str.charAt(i);
        }
        if(str.equals(strReverse)) {
            System.out.println(str + "Khong la chuoi doi xung");
        } else {
            System.out.println(str+ "LA CHUOI DUOI XUNG");
        }
    }
}
