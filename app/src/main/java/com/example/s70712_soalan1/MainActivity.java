package com.example.s70712_soalan1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;





public class MainActivity extends AppCompatActivity {
    private static final String TAG = "LifecycleTest";
    private EditText editBill_amount;
    private RadioGroup radioTip_per;
    private RadioButton r5, r10, r15;

    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onStart: Activity Started");

        editBill_amount = findViewById(R.id.editBill_amount);
        radioTip_per = findViewById(R.id.radioTip_per);
        r5 = findViewById(R.id.r5);
        r10 = findViewById(R.id.r10);
        r15 = findViewById(R.id.r15);
        Button btnCalc = findViewById(R.id.btnCalc);

        btnCalc.setOnClickListener(new View.OnClickListener() {
        String bill_amount = editBill_amount.getText().toString().trim();
        if (bill_amount.isEmpty() || Double.parseDouble(bill_amount) <= 0 || selectedID == -1) {
            Toast.makeText(this, "Please enter valid input", Toast.LENGTH_SHORT).show();
            return;
            }
                editBill_amount.setError("Bill amount required");
                editBill_amount.requestFocus();
                return;
            }

            double bill = Double.parseDouble(bill_amount);
            double percentage = ( selectedID == R.id.r5) ? 0.05 : (selectedID == R.id.r10) ? 0.10 : 0.15;
            double tip = bill * percentage;
            String tip_amount = String.format("%.2f", tip);
            editBill_amount.setText(tip_amount);

            Toast.makeText(this,String.format("%.2f", tip), Toast.LENGTH_SHORT).show();
        });
    }
 Log.d(TAG, "onStart: Activity Created");
}

@Override
protected void onStart() {
    super.onStart();
    tvCurrentState.setText("Current State: onStart");
    Log.d(TAG, "onStart: Activity Started");
}

@Override
protected void onResume() {
    super.onResume();
    resumeCounter++;
    tvCurrentState.setText("Current State: onResume");
    updateUI();
    Log.d(TAG, "onResume: Activity Resumed (Count: " + resumeCounter + ")");
}

@Override
protected void onPause() {
    super.onPause();
    tvCurrentState.setText("Current State: onPause");
    Log.d(TAG, "onPause: Activity Paused");
}

@Override
protected void onRestart() {
    super.onRestart();
    restartCounter++;
    updateUI();
    Log.d(TAG, "onRestart: Activity Restarted (Count: " + restartCounter + ")");
}

@Override
protected void onStop() {
    super.onStop();
    Log.d(TAG, "onStop: Activity Stopped");
}

@Override
protected void onDestroy() {
    super.onDestroy();
    Log.d(TAG,
            "onDestroy: Activity Destroyed");
}

// Handle Configuration Changes (Task 2)
@Override
protected void onSaveInstanceState(@NonNull Bundle outState) {
    super.onSaveInstanceState(outState);
                            Log.d(Tag, "onSaveInstanceState called");

                    }
                }
