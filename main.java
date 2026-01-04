import java.util.Scanner;
public class hesapmakinesi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int select;

        String menu = "1- toplama / 2 - çıkarma / 3 - çarpma / 4- bölme / 5- çıkış";

        while(true){
            System.out.println(menu);
            System.out.print("işlem seçiniz");
            select = input.nextInt();

            if(select == 0)break;
            if(select < 0 || select > 4){
                System.out.println("geçersiz işlem seçtiniz!");
                continue;
            }
            System.out.print("kaç adet sayı giriceksiniz : ");
            int count = input.nextInt();
            double result = 0;

            for(int i = 0; i <= count; i++){
                System.out.print(i + "sayi :");
                double num = input.nextDouble();

                if(i == 1){
                    result += num;
                }else{
                    switch(select){
                        case 1: result += num;break;
                        case 2: result -= num;break;
                        case 3: result *= num;break;
                        case 4:
                            if(num == 0){
                                System.out.println("hata :  sıfıra bölünemez" );
                                i--;
                            }else{
                                result /= num;
                            }
                            break;
                    }
                }
            }
            System.out.println("Sonuç : "+ result);
        }

    }
}
