package com.shadowlink.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private boolean isConnected = false;
    private TextView statusText;
    private Button connectButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(28, 40, 28, 40);
        layout.setBackgroundColor(Color.rgb(10, 15, 28));

        TextView title = new TextView(this);
        title.setText("SHADOWLINK VPN");
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your privacy. Your connection.");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        statusText = new TextView(this);
        statusText.setText("● DISCONNECTED");
        statusText.setTextSize(20);
        statusText.setTextColor(Color.rgb(255, 90, 90));
        statusText.setGravity(Gravity.CENTER);
        statusText.setPadding(0, 65, 0, 35);

        connectButton = new Button(this);
        connectButton.setText("CONNECT");

        connectButton.setOnClickListener(v -> {
            isConnected = !isConnected;

            if (isConnected) {
                statusText.setText("● DEMO CONNECTED");
                statusText.setTextColor(Color.GREEN);
                connectButton.setText("DISCONNECT");
                Toast.makeText(this,
                    "Demo mode only - VPN not active",
                    Toast.LENGTH_LONG).show();
            } else {
                statusText.setText("● DISCONNECTED");
                statusText.setTextColor(Color.RED);
                connectButton.setText("CONNECT");
            }
        });

        TextView server = new TextView(this);
        server.setText("SERVER LOCATION\nAutomatic");
        server.setTextSize(17);
        server.setTextColor(Color.WHITE);
        server.setGravity(Gravity.CENTER);
        server.setPadding(0, 45, 0, 25);

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(statusText);
        layout.addView(connectButton);
        layout.addView(server);

        setContentView(layout);
    }
}
