package com.vu.datastorage.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vu.datastorage.R;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class InternalStorageActivity extends AppCompatActivity {

    private Button storeBtn,retrieveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internal_storage);
        storeBtn = findViewById(R.id.storeBtn);
        retrieveBtn = findViewById(R.id.retrieveBtn);

        storeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                storeData();

            }
        });
        retrieveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
    }

    private  void  storeData(){
     //   getFilesDir();///Files directory -> com/vu/data-storage/files
       // getCacheDir();/// cache  -> com/vu/data-storage/cache
        File file = new File(getFilesDir(), "AppData.txt"); /// -> com/vu/data-storage/files/AppData.txt
        try {
            FileOutputStream fileOutputStream = openFileOutput("AppData.txt",MODE_PRIVATE);
            String text = "My name is vikash";
            fileOutputStream.write(text.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();

            }catch (IOException e){
            throw new RuntimeException(e);

        }

    }
    private void readData(){
   try {
       FileInputStream fileInputStream = openFileInput("AppData.txt");
       BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
       StringBuilder sb = new StringBuilder();
       String line;
       while ((line = bufferedReader.readLine()) != null) {
           sb.append(line);
       }
       fileInputStream.close();
       bufferedReader.close();
       Toast.makeText(this, sb.toString(), Toast.LENGTH_SHORT).show();
   }catch (IOException e){
       throw  new RuntimeException(e);
      }
    }
}