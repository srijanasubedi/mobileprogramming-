package com.example.studentapp;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;

public class CollegeCalendarActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private TextView tvEventDetail;
    private HashMap<String, String> collegeEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_college_calendar);

        calendarView = findViewById(R.id.collegeCalendar);
        tvEventDetail = findViewById(R.id.tvEventDetail);

        // Pre-load some sample college events (Format: Day-Month-Year)
        collegeEvents = new HashMap<>();
        collegeEvents.put("1-1-2026", "New Year's Day - College Closed");
        collegeEvents.put("17-1-2026", "Saturday Holiday - College Closed");
        collegeEvents.put("19-1-2026", "Sonam loshar - College Closed");
        collegeEvents.put("10-4-2026", "College Annual Sports Meet");
        collegeEvents.put("16-1-2026", "Sahid Dibash - College Closed");
        collegeEvents.put("26-1-2026", "Internal Exam ");
        collegeEvents.put("15-1-2026", "Magha Sanranti - College Closed");

        // Listener for date selection
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                // Months in CalendarView are 0-indexed (Jan = 0), so we add 1
                String selectedDate = dayOfMonth + "-" + (month + 1) + "-" + year;

                if (collegeEvents.containsKey(selectedDate)) {
                    tvEventDetail.setText("Event: " + collegeEvents.get(selectedDate));
                    tvEventDetail.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
                } else {
                    tvEventDetail.setText("No specific events for " + selectedDate);
                    tvEventDetail.setTextColor(getResources().getColor(android.R.color.darker_gray));
                }
            }
        });
    }
}