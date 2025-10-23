public class array {
    public static void main(String[] args) {
        String[] kota = {"Medan","Bekasi","Malang","Mojokerto","Jakarta","Bondowoso","Semarang"};
        System.out.println("Nama Kota:");
        for(int i = 0; i<kota.length; i++){
            System.out.println(kota[i]);
        }
        System.out.println();

        String[] mapel = {"Matematika", "Bahasa Indonesia", "Bahasa Inggris", "PJOK", "PPKN", "RPL"};
        System.out.println("Nama Mata Pelajaran:");
        for(int i = 0; i<mapel.length; i++){
            System.out.println((i+1)+". "+mapel[i]);
        }
        System.out.println();
        String[] hewan = {"Sapi", "Kucing", "Ayam", "Anjing", "Kumbang"};
        System.out.println("Nama Hewan:");
        for(int i = 0; i<hewan.length; i++){
            if (hewan[i].length() > 4) {
                System.out.println(hewan[i]);
            }
            
        }
    }
}
