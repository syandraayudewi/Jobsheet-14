import java.util.Scanner;

public class Tugas {

    
    static int totalIteratif(int[] data, int n) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += data[i];
        }
        return total;
    }

   
    static int totalRekursif(int[] data, int index) {
        if (index < 0) { 
            return 0;            
        } else {
            return data[index] + totalRekursif(data, index - 1); // recursion call
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int n = sc.nextInt();

        int[] angka = new int[n];

        
        for (int i = n - 1; i >= 0; i--) {
            System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
            angka[i] = sc.nextInt();
        }

       
        int hasilIteratif = totalIteratif(angka, n);
        int hasilRekursif = totalRekursif(angka, n - 1);

        System.out.println("Total dari " + n + " angka (iteratif): " + hasilIteratif);
        System.out.println("Total dari " + n + " angka (rekursif): " + hasilRekursif);
    }
}
