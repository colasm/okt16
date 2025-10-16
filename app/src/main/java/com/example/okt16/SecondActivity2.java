package com.example.okt16;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity2 extends AppCompatActivity {


    private TextView mTv;
    private Button mBtn;
    private int mCounter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second2);
        if(savedInstanceState!=null){
            mCounter = savedInstanceState.getInt("counter");
        }else{
            mCounter = getIntent().getIntExtra("counter", 0);
        }


        mBtn = findViewById(R.id.button2);
        mTv = findViewById(R.id.textview2);

        mTv.setText(String.valueOf(mCounter));
        mBtn.setOnClickListener(v -> {
            mCounter++;
            mTv.setText(String.valueOf(mCounter));
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent intent = new Intent();
                intent.putExtra("counter", mCounter);
                setResult(RESULT_OK, intent);
                finish();
            }

        });


    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("counter", mCounter);

    }
}