package com.example.actionsendtolab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtPhone, edtMessage;
    Button btnSendSms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Fixed typo: remove space in "findViewById"
        edtPhone = findViewById(R.id.edtPhone);
        edtMessage = findViewById(R.id.edtMessage);
        btnSendSms = findViewById(R.id.btnSendSms);

        btnSendSms.setOnClickListener(v -> {
            // 2. Fixed syntax: .trim(); instead of .trim);
            String phone = edtPhone.getText().toString().trim();
            String message = edtMessage.getText().toString().trim();

            // 3. Fixed Logic: The Toast and return must be INSIDE the braces
            if (phone.isEmpty()) {
                Toast.makeText(this, "Please enter a phone number.",
                        Toast.LENGTH_SHORT).show();
                return; // Stop here if empty
            }

            // 4. Intent logic continues here (still inside the listener)
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:" + phone));

            // Add message body (optional)
            intent.putExtra("sms_body", message);

            // Safety check: ensure there is an app that can handle this intent
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "No SMS app found on this device.",
                        Toast.LENGTH_SHORT).show();
            }
        }); // 5. Listener closes here
    }
}