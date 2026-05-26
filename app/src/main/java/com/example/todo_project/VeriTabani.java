package com.example.todo_project;

public class VeriTabani {

    public static final String DATABASE_NAME = "todo_db";
    public static final int DATABASE_Version = 1;

    //KULLANICI TABLOSU DEĞİŞKEN TANIMI

    public static final String User_Info = "Kullanici_Bilgileri";
    public static final String Task_Info = "Gorev_Bilgileri";
    public static final String User_Id = "id";
    public static final String User_Name = "Ad";
    public static final String User_Surname = "Soyad";
    public static final String User_Email = "Email";
    public static final String User_UserName = "KulAdi";
    public static final String User_Password = "Sifre";


    //GÖREV TABLOSU DEĞİŞKEN TANIMI
    public static final String Task_Id = "id";
    public static final String Task_User_Email = "user_Email";
    public static final String Task_Title = "Baslik";
    public static final String Task_Detail = "Detay";
    public static final String Task_Date = "Tarih";
    public static final String Task_Status = "Durum";


   //MOTİVASYON TABLOSU DEĞİŞKEN TANIMI
    public static final String Motivation_Info = "Motivasyon_Tablosu";
    public static final String Motivation_Id = "m_id";
    public static final String Motivation_User_Email = "user_email";
    public static final String Motivation_Text = "Mesaj";


    // SQL KULLANICI TABLOSU OLUŞTURMA
    public static final String Create_Table_User_Info = "CREATE TABLE " + User_Info + " ("
            + User_Id + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + User_Name + " TEXT,"
            + User_Surname + " TEXT,"
            + User_Email + " TEXT UNIQUE,"
            + User_UserName + " TEXT UNIQUE,"
            + User_Password + " TEXT"
            +")";

    // SQL GÖREV TABLOSU OLUŞTURMA
    public static final String Create_Table_Task_Info = "CREATE TABLE " + Task_Info + " ("
            + Task_Id + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + Task_User_Email + " TEXT,"
            + Task_Title + " TEXT,"
            + Task_Detail + " TEXT,"
            + Task_Date + " TEXT,"
            + Task_Status + " INTEGER," // 0 ve 1 olarak tutulacak
            + "FOREIGN KEY(" + Task_User_Email + ") REFERENCES " + User_Info + "(" + User_Email + ")"
            +")";

    // SQL MOTİVASYON TABLOSU OLUŞTURMA
    public static final String Create_Table_Motivation = "CREATE TABLE " + Motivation_Info + " ("
            + Motivation_Id + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + Motivation_User_Email + " TEXT,"
            + Motivation_Text + " TEXT,"
            + "FOREIGN KEY(" + Motivation_User_Email + ") REFERENCES " + User_Info + "(" + User_Email + ")"
            + ")";
}
