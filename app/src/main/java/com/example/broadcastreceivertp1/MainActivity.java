package com.example.broadcastreceivertp1;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.broadcastreceivertp1.ModoAvion;
import com.example.broadcastreceivertp1.R;

public class MainActivity extends AppCompatActivity {

    private ModoAvion modoAvion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // broadcast dinamico
        IntentFilter a = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        registerReceiver(modoAvion, a);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //evitar fugas de memoria
        unregisterReceiver(modoAvion);
    }
}