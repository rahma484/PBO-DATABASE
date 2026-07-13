package model;

public class Member extends Person {

    private String alamat;

    public Member() {

    }

    public Member(int id, String nama, String alamat) {
        super(id, nama);
        this.alamat = alamat;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Alamat : " + alamat);
    }
}