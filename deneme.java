import java.util.Scanner;

public class deneme {

 public static void main(String[] args){

int bakiye = 1000;
Scanner scanner = new Scanner(System.in);
           // 1 - Bakiye Goruntule 
           // 2 - Para Yatir
           // 3 - Para Cek
           // 0 - Cikis

while(true){

 System.out.println("1 - Bakiye Goruntule") ;
 System.out.println("2 - Para Yatir") ;
 System.out.println("3 - Para Cek") ;
 System.out.println("0 - Cikis") ;

  
  int secim = scanner.nextInt();

 if(secim == 1){
    System.out.println(bakiye);

 }else if (secim == 2){
  System.out.println("Yatiralacak Para Miktarini Yaziniz");
  int yatirPara = scanner.nextInt();

  bakiye = bakiye + yatirPara ;
  System.out.println("Yeni Bakiye Miktariniz :" + bakiye);
 }else if(secim == 3){
  System.out.println("Cekilecek Para Miktarini Yaziniz");
 int cekPara = scanner.nextInt();
  if(cekPara > bakiye) {
        System.out.println("Yetersiz bakiye!");
    } else {
        bakiye = bakiye - cekPara;
        System.out.println("Yeni Bakiye Miktariniz: " + bakiye);
    }
 }else if(secim == 0){
    System.out.println("Iyi gunler!");
  break;
}else {
    System.out.println("Menudeki Sayilari Yaziniz");
}
}
 }
}