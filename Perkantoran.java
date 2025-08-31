import java.util.Scanner;
import java.util.ArrayList;

public class Perkantoran{
    private static int deptCounter = 0;
    private static int karyawanCounter = 0;
        
        public static class Karyawan{

            private int id;
            private String nama;
            private int umur;
            private String jabatan;
            private int gaji;
            
            public Karyawan(String nama, int umur, String jabatan, int gaji){
                karyawanCounter++;
                this.id = karyawanCounter;
                this.nama = nama;
                this.umur = umur;
                this.jabatan = jabatan;
                this.gaji = gaji;

            }
            
            public int getId(){
                return id;
            }

            public String getNama(){
                return nama;
            }

            public int getUmur(){
                return umur;
            }

            public String getJabatan(){
                return jabatan;
            }

            public int getGaji(){
                return gaji;
            }

            public void setNama(String newNama){
                nama = newNama;
            }

            public void setUmur(int newUmur){
                umur = newUmur;
            }

            public void setJabatan(String newJabatan){
                jabatan = newJabatan;
            }

            public void setGaji(int newGaji){
                gaji = newGaji;
            }
            
        }
        
        public static class Departement{
            private int deptId;
            private String deptName;

            public Departement(String deptName){
                deptCounter++;
                this.deptId = deptCounter;
                this.deptName = deptName;

            }
            
            public int getDeptId(){
                return deptId;
            }

            public String getDeptName(){
                return deptName;
            }

            public void setDepartement(String newDeptName){
                deptName = newDeptName;
            }

        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            ArrayList<Karyawan> listKaryawan = new ArrayList<>(); 
            ArrayList<Departement> listDept = new ArrayList<>(); 
            int pilihan;

            
            do {
                System.out.println("|= Manajemen Perkantoran =|");
                System.out.println("  |===  MENU UTAMA  ====|");
                System.out.println("1. Tambah Departemen");
                System.out.println("2. Tambah Karyawan");
                System.out.println("3. Lihat Departemen");
                System.out.println("4. Lihat Karyawan");
                System.out.println("0. Keluar");
                System.out.print("Pilih menu: ");
                pilihan = sc.nextInt();
                sc.nextLine(); 

                switch (pilihan) {
                    case 1:
                        // Tambah Departemen
                        System.out.print("Masukkan Nama Departemen: ");
                        String namaDept = sc.nextLine();
                        listDept.add(new Departement(namaDept));
                        System.out.println("Departemen berhasil ditambahkan!");
                        break;

                    case 2:
                        // Tambah Karyawan
                        System.out.print("Nama: ");
                        String nama = sc.nextLine();
                        System.out.print("Umur: ");
                        int umur = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Jabatan: ");
                        String jabatan = sc.nextLine();
                        System.out.print("Gaji: ");
                        int gaji = sc.nextInt();
                        sc.nextLine();

                        listKaryawan.add(new Karyawan(nama, umur, jabatan, gaji));
                        System.out.println("Karyawan berhasil ditambahkan!");
                        break;

                    case 3:
                        // Lihat Departemen
                        System.out.println("\n=== Data Departemen ===");
                        if (listDept.isEmpty()) {
                            System.out.println("Departemen kosong.");
                        } else {
                            for (Departement d : listDept) {
                                System.out.println(d.getDeptId() + ". " + d.getDeptName());
                            }
                        }
                        break;

                    case 4:
                        // Lihat Karyawan
                        System.out.println("\n=== Data Karyawan ===");
                        if (listKaryawan.isEmpty()) {
                            System.out.println("Belum ada data karyawan.");
                        } else {
                            for (Karyawan k : listKaryawan) {
                                System.out.println("ID: " + k.getId() +
                                        " | Nama: " + k.getNama() +
                                        " | Umur: " + k.getUmur() +
                                        " | Jabatan: " + k.getJabatan() +
                                        " | Gaji: " + k.getGaji());
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Terima kasih, program selesai.");
                        break;

                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } while (pilihan != 0);

            sc.close();
        
        }


}
