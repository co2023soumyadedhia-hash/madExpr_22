package com.example.mad_22;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnCheck;
    TextView tvStatus;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       setContentView(R.layout.activity_main);
        btnCheck = findViewById(R.id.btntnCheck);
        tvStatus = findViewById(R.id.tvStatus);
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ConnectivityManager cm = (ConnectivityManager)                       getSystemService(Context.CONNECTIVITY_SERVICE);
                NetworkInfo wifi = cm.getNetworkInfo(ConnectivityManager.TYPE_WIFI);

                if (wifi != null && wifi.isConnected()) {
                    tvStatus.setText("Wi-Fi is Connected");
                } else {
                    tvStatus.setText("Wi-Fi is Not Connected");
                }
            }
        });
    }
}