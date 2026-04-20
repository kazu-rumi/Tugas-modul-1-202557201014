package percobaan_array;
import javax.swing.JOptionPane;

public class Percobaan_array {

    public static void main(String[] args) {
        int data[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10},
            {4, 6, 4, 2, 8, 4, 2, 10}
        };
        int total = 0;
        int jumlah = 0;
        for (int a = 0; a < data.length;a++) {
            for (int b = 0; b < data[a].length; b++){
                System.out.print(data[a][b] + " "); // menampilkan semua elemen array
                total += data[a][b]; //menjumlahkan elemen
                jumlah++; //menghitung elemen
            }
            System.out.println();//membuat baris baru jika elemen pertama selesai
        }
        System.out.println("Total\t : " + total + "\nJumlah\t : " + jumlah + "\nRata-rata : " + total/jumlah);
        //menampilkan hasil dari proses sebelumnya
        
        String angka = JOptionPane.showInputDialog("Elemen mana yang ingin dicari & diganti ?");
        int cari = Integer.parseInt(angka);
        
        String code = "";
        jumlah = 0;
        for(int c = 0; c < data.length; c++) {
            for(int d = 0; d < data[c].length; d++) {
                if(data[c][d] == cari)
                code += "[" + c + "]" + "[" + d + "]\n";
                jumlah++;
            }
        }
        if(jumlah>1){//kondisi untuk mencari letak angka yang dicari
            JOptionPane.showMessageDialog(null, "Angka "+cari+" ada pada :\n"+code);
            String AngkaBaru = JOptionPane.showInputDialog("Diganti dengan angka berapa?");
            int baru = Integer.parseInt(AngkaBaru);
            
        for(int c=0;c<data.length;c++){
            for(int d=0;d<data[c].length;d++)
                if(data[c][d]==cari){
                    data[c][d]=baru;
                }
        }
        }else{//kondisi jika angka yang dicari tidak ada dalam array
            JOptionPane.showMessageDialog(null, "Angka"+cari+"tidak tersedia dalam array");
         }
        total =0;//menjumlahkan angka yang berada pada index ganjil
        for(int a=0;a<data.length;a++){
            for(int b=0;b<data[a].length;b++){
                if(b%2==1){
                   total += data[a][b];
                }
            }
        }
        for(int c=0;c<data.length;c++){//menampilkan array yang sudah diubah
            for(int d=0;d<data[c].length;d++){
                System.out.print(data[c][d]+" ");
            }
            System.out.println();
        }
        System.out.println("Total pada bilangan ganjil : "+total);
    }
}