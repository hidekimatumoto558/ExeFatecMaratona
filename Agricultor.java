package maratonafatec;
import java.util.Locale;
import java.util.Scanner;

public class Agricultor {
    public static void main(String[] args) {
       
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {

            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();

                for (int i = 0; i < n; i++) {
                    double temp = scanner.nextDouble();
                    double umi = scanner.nextDouble();
                    int prevChuva = scanner.nextInt();

                   
                    if (prevChuva == 1) {
                        System.out.println("NAO REGAR");
                    }
                    else {
                       
                        if (temp > 30.0 && umi < 50.0) {
                            System.out.println("REGAR");
                        }
                        
                        else {
                            System.out.println("NAO REGAR");
                        }
                    }
                }
            }
        }
    }
}