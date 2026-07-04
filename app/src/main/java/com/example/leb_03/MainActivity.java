package com.example.leb_03;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note note1 = new Note();
        Note note2 = new Note();

        note1.tiTle = "Do lab3";
        note1.conTent = "ออกแบบไดอาแกรมมสร้าง class และ object";
        note1.creatDate = "3 july 2026";
        note1.getSummery();

        note2.tiTle = "เขียน";
        note2.creatDate = "4 july 2026";
        note2.getSummery();

        User user1 = new User();
        user1.userName = "News";
       user1.userId = "1212";
       user1.eMail = "gj@gmail.com";
       user1.passWord = "443322";
       user1.getUserdata();
       user1.logOUt();

    }
}