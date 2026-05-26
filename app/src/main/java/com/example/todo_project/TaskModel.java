package com.example.todo_project;

public class TaskModel {

     // GÖREV DEĞİŞKENLERİ
    private int id;
    private String userEmail;
    private String title;
    private String detail;
    private int status;


    public TaskModel() {
    }


    public TaskModel(String userEmail, String title, String detail, int status) {
        this.userEmail = userEmail;
        this.title = title;
        this.detail = detail;
        this.status = status;
    }


    // GETTER SETTER METOTLARI
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }


    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }


    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }


    public void setStatus(int status) { this.status = status; }

}
