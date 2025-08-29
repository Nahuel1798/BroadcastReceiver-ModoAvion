package com.example.broadcastreceivertp1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class ModoAvion extends BroadcastReceiver {

    public ModoAvion(){
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        boolean modoAvion = intent.getBooleanExtra("state", false);

        String mje = modoAvion ? "Modo avión activado" : "Modo avión desactivado";
        Toast.makeText(context, mje, Toast.LENGTH_LONG).show();

        if (!modoAvion) {
            Intent crear = new Intent(Intent.ACTION_DIAL);
            crear.setData(android.net.Uri.parse("tel:2664553747"));
            crear.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(crear);
        }
    }
}