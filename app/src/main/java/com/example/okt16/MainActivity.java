package com.example.okt16;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView mTv;
    private Button mBtn;
    private int mCounter = 0;

    final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
           result->{
                if(result.getResultCode()==RESULT_OK){
                    Intent data = result.getData();
                    mCounter = data.getIntExtra("counter", 0);
                    mTv.setText(String.valueOf(mCounter));
                }
           }
    );



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mTv = findViewById(R.id.textview);
        mBtn = findViewById(R.id.button);

        mBtn.setOnClickListener(v->{
            Intent intent = new Intent(this, SecondActivity2.class);
            intent.putExtra("counter", mCounter);
            launcher.launch(intent);
        });



    }
}