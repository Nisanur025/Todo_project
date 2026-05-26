package com.example.todo_project;

import static com.example.todo_project.VeriTabani.Task_Info;
import static com.example.todo_project.VeriTabani.Task_User_Email;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class VTHelper extends SQLiteOpenHelper {
    public VTHelper(@Nullable Context context) {
        super(context, VeriTabani.DATABASE_NAME, null, VeriTabani.DATABASE_Version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        try {
            db.execSQL(VeriTabani.Create_Table_Task_Info);
            db.execSQL(VeriTabani.Create_Table_User_Info);
            db.execSQL(VeriTabani.Create_Table_Motivation);
        } catch (SQLiteException e) {
            System.out.println("Tablo Oluşturma Hatası " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Test İçindi
//        db.execSQL("DROP TABLE IF EXISTS " + VeriTabani.User_Info);
//        db.execSQL("DROP TABLE IF EXISTS " + VeriTabani.Task_Info);
//        db.execSQL("DROP TABLE IF EXISTS " + VeriTabani.Motivation_Info);
//
//        onCreate(db);
    }

    //KULLANICI KONTORLÜ (GİRİS SAYFASI)
    public boolean GirisKontrol(String Email, String Sifre) {
        SQLiteDatabase sqLiteDatabase = this.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery("SELECT * FROM "
                + VeriTabani.User_Info
                + " WHERE " + VeriTabani.User_Email
                + " = ? AND " + VeriTabani.User_Password
                + " = ?", new String[]{Email, Sifre});
        if (cursor.getCount() > 0) {
            cursor.close();
            return true;
        }
        else{
            cursor.close();
            return false;
        }
    }



    // KULLANICI TABLOSUNA VERİ EKLE
    public boolean KullaniciEkle(String ad, String soyad, String email, String kulAdi, String sifre) {

        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();
        ContentValues Kul_degerler = new ContentValues();

        Kul_degerler.put(VeriTabani.User_Name, ad);
        Kul_degerler.put(VeriTabani.User_Surname, soyad);
        Kul_degerler.put(VeriTabani.User_Email, email);
        Kul_degerler.put(VeriTabani.User_UserName, kulAdi);
        Kul_degerler.put(VeriTabani.User_Password, sifre);

        long sonuc = sqLiteDatabase.insert(VeriTabani.User_Info, null, Kul_degerler);

        sqLiteDatabase.close();

        if (sonuc == -1) {
            return false;
        } else {
            return true;
        }
    }



    // KULLANICI BİLGİLERİNİ GUNCELLE
    public boolean updateUserData(String currentEmail, String fullName, String newUsername, String newEmail) {
        SQLiteDatabase db = this.getWritableDatabase();


        String ad = "";
        String soyad = "";
        if (fullName != null && fullName.contains(" ")) {
            String[] parts = fullName.trim().split(" ", 2);
            ad = parts[0];
            soyad = parts[1];
        } else {
            ad = fullName;
        }

        // tabloyu güncelle
        ContentValues taskValues = new ContentValues();
        taskValues.put(VeriTabani.Task_User_Email, newEmail);
        db.update(VeriTabani.Task_Info, taskValues, VeriTabani.Task_User_Email + " = ?", new String[]{currentEmail});



        ContentValues userValues = new ContentValues();
        userValues.put(VeriTabani.User_Name, ad);
        userValues.put(VeriTabani.User_Surname, soyad);
        userValues.put(VeriTabani.User_UserName, newUsername);
        userValues.put(VeriTabani.User_Email, newEmail);

        int result = db.update(VeriTabani.User_Info, userValues, VeriTabani.User_Email + " = ?", new String[]{currentEmail});

        return result > 0;
    }



    // KULLANICI BİLGİLERİNİ GETİR
    public String[] getKullaniciInfo(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] info = {"", "", "",""}; // [Ad, Soyad, KullanıcıAdı,email]

        Cursor cursor = db.rawQuery(
                "SELECT " + VeriTabani.User_Name + ", "
                        + VeriTabani.User_Surname + ", "
                        + VeriTabani.User_UserName+ ", "
                        + VeriTabani.User_Email
                        + " FROM " + VeriTabani.User_Info
                        + " WHERE " + VeriTabani.User_Email + " = ?",
                new String[]{email}
        );

        if (cursor.moveToFirst()) {
            info[0] = cursor.getString(0); // Ad
            info[1] = cursor.getString(1); // Soyad
            info[2] = cursor.getString(2); // Kullanıcı Adı
            info[3] = cursor.getString(3); // Email
        }

        cursor.close();
        return info;
    }



    // GÖREV EKLEME
    public long taskEkle(TaskModel task) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(VeriTabani.Task_Title, task.getTitle());
        values.put(VeriTabani.Task_Detail, task.getDetail());
        values.put(VeriTabani.Task_User_Email, task.getUserEmail());
        values.put(VeriTabani.Task_Status, 0);

        return db.insert(Task_Info, null, values);
    }



    // GÖREV DURUMUNU GÜNCELLE (YAPILDI / DEVAM EDİYOR

    public boolean gorevDurumGuncelle(int id, int yeniDurum) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(VeriTabani.Task_Status, yeniDurum);

        int sonuc = db.update(VeriTabani.Task_Info, values, "id = ?", new String[]{String.valueOf(id)});
        db.close();
        return sonuc > 0;
    }


    // AKTİF GÖREVLERİ GETİR
    public List<TaskModel> aktifGorevleriGetir(String userEmail) {
        List<TaskModel> liste = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + VeriTabani.Task_Info +
                " WHERE " + VeriTabani.Task_User_Email + " = ? AND " + VeriTabani.Task_Status + " = 0", new String[]{userEmail});

        if (cursor.moveToFirst()) {
            do {
                TaskModel model = new TaskModel();
                model.setId(cursor.getInt(0));
                model.setUserEmail(cursor.getString(1));
                model.setTitle(cursor.getString(2));
                model.setDetail(cursor.getString(3));
                model.setStatus(cursor.getInt(4));
                liste.add(model);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return liste;
    }



    // TAMAMLANAN GÖREVLERİ GETİR
    public List<TaskModel> tamamlananGorevleriGetir(String userEmail) {
        List<TaskModel> liste = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + Task_Info +
                        " WHERE " + Task_User_Email + " = ? AND " + VeriTabani.Task_Status + " = 1",
                new String[]{userEmail});

        if (cursor.moveToFirst()) {
            do {
                TaskModel model = new TaskModel();
                model.setId(cursor.getInt(0));
                model.setUserEmail(cursor.getString(1));
                model.setTitle(cursor.getString(2));
                model.setDetail(cursor.getString(3));
                model.setStatus(cursor.getInt(4));
                liste.add(model);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return liste;
    }



    // GÖREVLERİ SİL
    public boolean goreviSil(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            int sonuc = db.delete(Task_Info, "id = ?", new String[]{String.valueOf(id)});
            db.close();
            return sonuc > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    //  MOTİVASYON CÜMLESİNİ KAYDET VEYA GÜNCELLE
    public void saveOrUpdateMotivation(String userEmail, String message) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(VeriTabani.Motivation_User_Email, userEmail);
        values.put(VeriTabani.Motivation_Text, message);

        Cursor cursor = db.rawQuery("SELECT * FROM " + VeriTabani.Motivation_Info +
                " WHERE " + VeriTabani.Motivation_User_Email + " = ?", new String[]{userEmail});

        if (cursor.getCount() > 0) {
            db.update(VeriTabani.Motivation_Info, values, VeriTabani.Motivation_User_Email + " = ?", new String[]{userEmail});
        } else {
            db.insert(VeriTabani.Motivation_Info, null, values);
        }
        cursor.close();
    }



    // KAYDEDİLEN MOTİVASYON CÜMLESİNİ GETİR
    public String getMotivation(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
        String message = "";
        Cursor cursor = db.rawQuery("SELECT " + VeriTabani.Motivation_Text + " FROM " + VeriTabani.Motivation_Info +
                " WHERE " + VeriTabani.Motivation_User_Email + " = ?", new String[]{userEmail});
        if (cursor.moveToFirst()) {
            message = cursor.getString(0);
        }
        cursor.close();
        return message;
    }

    // KULLANICNIN HESABINI SİL
    public boolean kullaniciSil(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            // Motivasyon tablosundan kullanıcının verisini sil
            int deletedMotivation = db.delete(
                    VeriTabani.Motivation_Info,
                    VeriTabani.Motivation_User_Email + " = ?",
                    new String[]{email}
            );

            // Görevler tablosundan kullanıcının tüm görevlerini sil
            int deletedTasks = db.delete(
                    VeriTabani.Task_Info,
                    VeriTabani.Task_User_Email + " = ?",
                    new String[]{email}
            );

            // Kullanıcı tablosundan sil
            int deletedUser = db.delete(
                    VeriTabani.User_Info,
                    VeriTabani.User_Email + " = ?",
                    new String[]{email}
            );

            // En az bir veri silinmişse başarılı
            return deletedUser > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


}