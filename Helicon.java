package maratonafatec;

import java.util.Scanner;

public class Helicon {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int C = sc.nextInt();
        
        long[] a = new long[C];
        for (int i = 0; i < C; i++) {
            a[i] = sc.nextLong();
        }

       
        long maxGlobal = Long.MIN_VALUE;

       
        for (int X = 1; X <= C / 2; X++) {
            
            for (int inicio = 0; inicio < X; inicio++) {
                
                long somAtual = 0;
                for (int Y = inicio; Y < C; Y += X ) {
                    somAtual += a[Y];
                    
                    
                    if (somAtual > maxGlobal) {
                        maxGlobal = somAtual;
                    }
                    if (somAtual < 0) {
                        somAtual = 0;
                    }
                }
            }
        }
        
        for (int i = 0; i < C; i++) {
            if (a[i] > maxGlobal) maxGlobal = a[i];
        }

        System.out.println(maxGlobal);
        sc.close();
    }
}
