package com.example.taskmate;

import android.annotation.SuppressLint;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {

    EditText etJudul, etDeskripsi, etDeadline;
    Button btnSave;

    DaftarTugasManager tugasManager;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        // Inisialisasi Manager
        tugasManager = new DaftarTugasManager(this);

        etJudul = findViewById(R.id.etTitle);
        etDeskripsi = findViewById(R.id.etDesc);
        etDeadline = findViewById(R.id.etDesc);
        btnSave = findViewById(R.id.btnSave);


        etDeadline.setFocusable(false);
        etDeadline.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int hour = c.get(Calendar.HOUR_OF_DAY);
            int minute = c.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                    (view, hourOfDay, minuteOfHour) -> {
                        etDeadline.setText(hourOfDay + ":" + minuteOfHour);
                    }, hour, minute, true);
            timePickerDialog.show();
        });

        btnSave.setOnClickListener(v -> {
            String judul = etJudul.getText().toString();
            String desc = etDeskripsi.getText().toString();
            String deadline = etDeadline.getText().toString();

            // 1. LOGIKA VALIDASI
            if (judul.isEmpty() || desc.isEmpty() || deadline.isEmpty()) {

                Toast.makeText(this, "Validasi Gagal: Isi Semua Form!", Toast.LENGTH_SHORT).show();
            } else {
                // 2. VALID
                boolean isSuccess = tugasManager.createTask(judul, desc, deadline);

                if (isSuccess) {
                    // 3. Setting Alarm

                    tugasManager.updateTaskAlarm(judul, deadline);

                    Toast.makeText(this, "Tugas Berhasil Disimpan!", Toast.LENGTH_SHORT).show();

                    // 4. Selesai (Selesai -> Kembali ke Main Screen)
                    finish();
                } else {
                    Toast.makeText(this, "Gagal menyimpan ke Database", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}