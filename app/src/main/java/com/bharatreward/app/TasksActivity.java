package com.bharatreward.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.content.SharedPreferences;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TasksActivity extends Activity {

    int BLUE = Color.rgb(18, 166, 230);
    int DARK = Color.rgb(30, 30, 30);
    int GREEN = Color.rgb(20, 170, 90);
    int LIGHT = Color.rgb(245, 248, 250);

    LinearLayout main;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("BharatReward", MODE_PRIVATE);

        showTasks();
    }

    private void showTasks() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(LIGHT);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(15, 15, 15, 20);

        // HEADER
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setPadding(25, 30, 25, 30);
        header.setBackgroundColor(BLUE);

        TextView title = new TextView(this);
        title.setText("Daily Tasks");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);

        TextView subtitle = new TextView(this);
        subtitle.setText("Complete tasks and earn rewards");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(15);
        subtitle.setPadding(0, 7, 0, 0);

        header.addView(title);
        header.addView(subtitle);

        main.addView(header);

        // TASK 1
        addTask(
                "Task 1",
                "Visit our website",
                "₹5",
                5,
                "https://www.google.com"
        );

        // TASK 2
        addTask(
                "Task 2",
                "Open our social page",
                "₹10",
                10,
                "https://www.youtube.com"
        );

        // TASK 3
        addTask(
                "Task 3",
                "Check today's offer",
                "₹15",
                15,
                "https://www.google.com"
        );

        scroll.addView(main);

        setContentView(scroll);
    }

    private void addTask(
            String name,
            String desc,
            String reward,
            final float rewardAmount,
            final String url
    ) {

        final LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(25, 22, 25, 22);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.WHITE);
        bg.setCornerRadius(25);
        card.setBackground(bg);

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        cardParams.setMargins(5, 15, 5, 5);

        card.setLayoutParams(cardParams);

        TextView nameView = new TextView(this);
        nameView.setText(name);
        nameView.setTextColor(DARK);
        nameView.setTextSize(20);
        nameView.setTypeface(null, Typeface.BOLD);

        TextView descView = new TextView(this);
        descView.setText(desc);
        descView.setTextColor(Color.GRAY);
        descView.setTextSize(15);
        descView.setPadding(0, 7, 0, 7);

        TextView rewardView = new TextView(this);
        rewardView.setText("Reward: " + reward);
        rewardView.setTextColor(GREEN);
        rewardView.setTextSize(17);
        rewardView.setTypeface(null, Typeface.BOLD);

        final Button start = new Button(this);
        start.setText("Start Task");

        final Button claim = new Button(this);
        claim.setText("Claim Reward");
        claim.setEnabled(false);

        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    Intent intent =
                            new Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(url)
                            );

                    startActivity(intent);

                    claim.setEnabled(true);
                    start.setText("Task Started ✓");

                    Toast.makeText(
                            TasksActivity.this,
                            "Complete the task, then claim your reward.",
                            Toast.LENGTH_LONG
                    ).show();

                } catch (Exception e) {

                    Toast.makeText(
                            TasksActivity.this,
                            "Unable to open task.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        claim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                addTaskReward(rewardAmount);

                claim.setEnabled(false);
                claim.setText("Reward Claimed ✓");

                Toast.makeText(
                        TasksActivity.this,
                        "₹" + rewardAmount + " task reward added.",
                        Toast.LENGTH_LONG
                ).show();
            }
        });

        card.addView(nameView);
        card.addView(descView);
        card.addView(rewardView);
        card.addView(start);
        card.addView(claim);

        main.addView(card);
    }

    private void addTaskReward(float rewardAmount) {

        // OLD TASK EARNINGS
        float oldTaskEarnings =
                prefs.getFloat("task_earnings", 0.0f);

        // NEW TASK EARNINGS
        float newTaskEarnings =
                oldTaskEarnings + rewardAmount;

        // SAVE TASK EARNINGS
        prefs.edit()
                .putFloat("task_earnings", newTaskEarnings)
                .apply();

        // TODAY DATE
        String today =
                new SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                ).format(new Date());

        String savedDate =
                prefs.getString("earning_date", "");

        float todayEarnings;

        if (today.equals(savedDate)) {

            todayEarnings =
                    prefs.getFloat(
                            "today_earnings",
                            0.0f
                    );

        } else {

            todayEarnings = 0.0f;
        }

        todayEarnings =
                todayEarnings + rewardAmount;

        // SAVE TODAY EARNING
        prefs.edit()
                .putString("earning_date", today)
                .putFloat("today_earnings", todayEarnings)
                .apply();

        // TRANSACTION HISTORY
        String oldHistory =
                prefs.getString(
                        "transaction_history",
                        ""
                );

        String time =
                new SimpleDateFormat(
                        "dd MMM yyyy, hh:mm a",
                        Locale.getDefault()
                ).format(new Date());

        String newTransaction =
                "Task Reward +₹"
                        + rewardAmount
                        + " • "
                        + time;

        String newHistory;

        if (oldHistory.equals("")) {

            newHistory = newTransaction;

        } else {

            newHistory =
                    newTransaction
                            + "\n\n"
                            + oldHistory;
        }

        // SAVE HISTORY
        prefs.edit()
                .putString(
                        "transaction_history",
                        newHistory
                )
                .apply();
    }
}