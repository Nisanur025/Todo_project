package com.example.todo_project;

public class GunModeli {
    private String gunAdi;
    private String gunNo;

    public GunModeli(String gunAdi, String gunNo) {
        this.gunAdi = gunAdi;
        this.gunNo = gunNo;
    }

    public String getGunAdi() {
        return gunAdi;
    }

    public String getGunNo() {
        return gunNo;
    }
}
