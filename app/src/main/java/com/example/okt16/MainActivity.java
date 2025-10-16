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
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private TextView mTv;
    private Button mBtn;

    private Okt16ViewModel viewModel;

    final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
           result->{
                if(result.getResultCode()==RESULT_OK){
                    Intent data = result.getData();
                    viewModel.setCounter(data.getIntExtra("counter", 0));
                    //mTv.setText(String.valueOf(viewModel.getCounter()));
                }
           }
    );



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel=new ViewModelProvider(this).get(Okt16ViewModel.class);


        mTv = findViewById(R.id.textview);
        mBtn = findViewById(R.id.button);

        mTv.setText(String.valueOf(viewModel.getCounter()));

        mBtn.setOnClickListener(v->{
            Intent intent = new Intent(this, SecondActivity2.class);
            intent.putExtra("counter", viewModel.getCounter().getValue());
            launcher.launch(intent);
        });

        Observer<Integer> mObs = new Observer<Integer>() {
            @Override
            public void onChanged(Integer integer) {
                mTv.setText(String.valueOf(integer));
            }
        };

        viewModel.getCounter().observe(this, mObs);


    }
}