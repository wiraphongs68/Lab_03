package com.example.leb_03;

public class User {
    //attributes
    String userName;
    String userId;
    String passWord;
    String eMail;
    //method
    void logIn() {
        System.out.println("ชื่อผู้ใช้"+userName);
        System.out.println("LogIn");
    }
    void getUserdata() {
        System.out.println("ชื่อผู้ใช้ " + userName);
        System.out.println("ชื่อผู้ใช้ " + userId);
        System.out.println("รหัสผู้ใช้ " + passWord);
        System.out.println("อีเมลล์ผุ้ใช้ " + eMail);
    }
    void logOUt() {
        System.out.println("ชื่อผู้ใช้ " + userName);
        System.out.println("Logout ");
    }
}
