package fpoly;

public class ChuoiTienIch {

    // Dao nguoc chuoi
    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    // Kiem tra chuoi doi xung
    public boolean laDoiXung(String s) {
        String thuong = s.toLowerCase();
        return thuong.equals(daoNguoc(thuong));
    }

    // Dem so nguyen am
    public int demNguyenAm(String s) {
        int dem = 0;

        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiouy".indexOf(c) >= 0) {
                dem++;
            }
        }

        return dem;
    }
}