import java.util.Scanner;

public class catatanbelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        System.out.print("Masukkan Barang : ");//saya pakai print tanpa In supaya inputan nya sebaris
        String barang = input.nextLine();

        System.out.print("Masukkan harga "+barang+" : ");
        int harga = input.nextInt();
        
        System.out.print("Jumlah "+barang+" yang dibeli : ");
        int jumlahBarang = input.nextInt();
        

        int total = harga*jumlahBarang;
        System.out.println("Total : "+total);

        System.out.print("Pembayaran : ");
        int bayar = input.nextInt();

        int kembalian = bayar-total;
        System.out.println("Kembalian : "+kembalian);
        







    }
}
