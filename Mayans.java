package maratonafatec;

import java.util.Scanner;

public class Mayans {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      while (scanner.hasNextLine()) {
         String linha = scanner.nextLine().trim();
         if (linha.isEmpty()) continue;

         String[] digitos = linha.split(" ");

         if (digitos.length == 1 && digitos[0].equals("*")) {
            System.out.println(0);
            break;
         }

         long totalDecimal = 0;
         int n = digitos.length;

         for (int i = 0; i < n; i++) {
            int valueOfDigit = calculateMayanValue(digitos[i]);

            int expoente = n - 1 - i;
            totalDecimal += valueOfDigit * Math.pow(20, expoente);
         }

         System.out.println(totalDecimal);

        
         if (linha.equals("*")) break;
      }

      scanner.close();
   }

   private static int calculateMayanValue(String symbol) {
      if (symbol.equals("*")) return 0;

      int value = 0;
      for (char c : symbol.toCharArray()) {
         if (c == '-') value += 5;
         else if (c == '.') value += 1;
      }
      return value;
   }
}