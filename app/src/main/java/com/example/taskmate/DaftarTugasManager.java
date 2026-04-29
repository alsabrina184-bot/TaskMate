package com.example.taskmate;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;

public class DaftarTugasManager {
    private Context context;
    private DatabaseHelper dbHelper;

    public DaftarTugasManager(Context context) {
        this.context = context;
        this.dbHelper = new DatabaseHelper(context);
    }

    // Method Simpan
    public boolean createTask(String judul, String desc, String deadline) {
        return dbHelper.insertTask(judul, desc, deadline);
    }

    // Method Set Alarm
    public void updateTaskAlarm(String judul, String deadline) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        Intent intent = new Intent(context, AlarmReceiver.class);
        intent.putExtra("judul", judul);


        int requestCode = (int) System.currentTimeMillis();
        PendingIntent pendingIntent = PendingIntent.getBroadcast(context, requestCode, intent, PendingIntent.FLAG_IMMUTABLE);

        long triggerTime = System.currentTimeMillis() + 10000;

        if (alarmManager != null) {
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
        }
    }

    public android.database.Cursor getTasks() {
        return dbHelper.queryAllTasks();
    }
}