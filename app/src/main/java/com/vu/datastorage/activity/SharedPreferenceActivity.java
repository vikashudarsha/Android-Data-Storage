package com.vu.datastorage.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vu.datastorage.R;

public class SharedPreferenceActivity extends AppCompatActivity {
    private  static final String APP_DATA = "my_app_data";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shared_preference);
        EditText emailInput = findViewById(R.id.emailinput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button submitBtn = findViewById(R.id.submitBtn);

        checkIsLoggedIn();

        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

                if (email.equals("works.vikash@gmail.com") && password.equals("1234@Ed")){
                    Toast.makeText(SharedPreferenceActivity.this,
                            "Login Succesful",
                            Toast.LENGTH_SHORT).show();
                SharedPreferences sharedPreferences = getSharedPreferences(APP_DATA,MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("isLoggedIn", true);
               // editor.commit();/// immediately
               editor.apply(); /// asynchronously background
                }else {
                    Toast.makeText(SharedPreferenceActivity.this,
                            "Please check your details!",
                            Toast.LENGTH_SHORT).show();
               }
            }
        });



    }

    private void checkIsLoggedIn(){
        SharedPreferences sharedPreferences = getSharedPreferences(APP_DATA, MODE_PRIVATE);
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);/// key, default_value

        if (isLoggedIn){
            Toast.makeText(this,"Already logged", Toast.LENGTH_SHORT).show();
        }else{

            Toast.makeText(this, "Please fill login data", Toast.LENGTH_SHORT).show();

        }



    }
}