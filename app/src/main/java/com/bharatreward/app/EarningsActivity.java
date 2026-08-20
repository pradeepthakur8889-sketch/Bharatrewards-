package com.bharatreward.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class EarningsActivity extends Activity {

    int BLUE = Color.rgb(18, 166, 230);
    int DARK = Color.rgb(30, 30, 30);
    int GREEN = Color.rgb(20, 170, 90);
    int LIGHT = Color.rgb(245, 248, 250);

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences(
                "BharatReward",
                MODE_PRIVATE
        );

        loadEarningsScreen();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (prefs != null) {
            loadEarningsScreen();
        }
    }

    private void loadEarningsScreen() {

        // REFERRAL EARNINGS
        float referralEarnings =
                prefs.getFloat(
                        "referral_earnings",
                        0.0f
                );

        // TASK EARNINGS
        float taskEarnings =
                prefs.getFloat(
                        "task_earnings",
                        0.0f
                );

        // TOTAL
        float totalEarnings =
                referralEarnings + taskEarnings;

        // TODAY
        String today =
                new SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                ).format(new Date());

        String savedDate =
                prefs.getString(
                        "earning_date",
                        ""
                );

        float todayEarnings = 0.0f;

        if (today.equals(savedDate)) {

            todayEarnings =
                    prefs.getFloat(
                            "today_earnings",
                            0.0f
                    );
        }

        // MAIN SCROLL
        ScrollView scrollView =
                new ScrollView(this);

        scrollView.setBackgroundColor(LIGHT);

        LinearLayout main =
                new LinearLayout(this);

        main.setOrientation(
                LinearLayout.VERTICAL
        );

        // HEADER
        LinearLayout header =
                new LinearLayout(this);

        header.setOrientation(
                LinearLayout.VERTICAL
        );

        header.setPadding(
                25,
                35,
                25,
                35
        );

        header.setBackgroundColor(BLUE);

        TextView title =
                new TextView(this);

        title.setText("My Earnings");
        title.setTextColor(Color.WHITE);
        title.setTextSize(26);
        title.setTypeface(
                null,
                Typeface.BOLD
        );

        TextView subtitle =
                new TextView(this);

        subtitle.setText(
                "Track your Bharat Reward earnings"
        );

        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(15);
        subtitle.setPadding(
                0,
                8,
                0,
                0
        );

        header.addView(title);
        header.addView(subtitle);

        main.addView(header);

        // TOTAL
        LinearLayout totalCard =
                createCard();

        TextView totalLabel =
                new TextView(this);

        totalLabel.setText(
                "TOTAL EARNINGS"
        );

        totalLabel.setTextColor(Color.GRAY);
        totalLabel.setTextSize(14);
        totalLabel.setTypeface(
                null,
                Typeface.BOLD
        );

        TextView totalAmount =
                new TextView(this);

        totalAmount.setText(
                formatMoney(totalEarnings)
        );

        totalAmount.setTextColor(GREEN);
        totalAmount.setTextSize(34);
        totalAmount.setTypeface(
                null,
                Typeface.BOLD
        );

        totalAmount.setPadding(
                0,
                8,
                0,
                5
        );

        TextView totalInfo =
                new TextView(this);

        totalInfo.setText(
                "Your total rewards earned"
        );

        totalInfo.setTextColor(Color.GRAY);
        totalInfo.setTextSize(14);

        totalCard.addView(totalLabel);
        totalCard.addView(totalAmount);
        totalCard.addView(totalInfo);

        main.addView(totalCard);

        // TODAY
        LinearLayout todayCard =
                createCard();

        TextView todayTitle =
                new TextView(this);

        todayTitle.setText(
                "Today's Earnings"
        );

        todayTitle.setTextColor(DARK);
        todayTitle.setTextSize(18);
        todayTitle.setTypeface(
                null,
                Typeface.BOLD
        );

        TextView todayAmount =
                new TextView(this);

        todayAmount.setText(
                formatMoney(todayEarnings)
        );

        todayAmount.setTextColor(BLUE);
        todayAmount.setTextSize(26);
        todayAmount.setTypeface(
                null,
                Typeface.BOLD
        );

        todayAmount.setPadding(
                0,
                10,
                0,
                0
        );

        todayCard.addView(todayTitle);
        todayCard.addView(todayAmount);

        main.addView(todayCard);

        // REFERRAL
        LinearLayout referralCard =
                createCard();

        TextView referralTitle =
                new TextView(this);

        referralTitle.setText(
                "Referral Earnings"
        );

        referralTitle.setTextColor(DARK);
        referralTitle.setTextSize(18);
        referralTitle.setTypeface(
                null,
                Typeface.BOLD
        );

        TextView referralAmount =
                new TextView(this);

        referralAmount.setText(
                formatMoney(referralEarnings)
        );

        referralAmount.setTextColor(GREEN);
        referralAmount.setTextSize(25);
        referralAmount.setTypeface(
                null,
                Typeface.BOLD
        );

        referralAmount.setPadding(
                0,
                10,
                0,
                0
        );

        TextView referralInfo =
                new TextView(this);

        referralInfo.setText(
                "Earn by inviting your friends"
        );

        referralInfo.setTextColor(Color.GRAY);
        referralInfo.setTextSize(14);
        referralInfo.setPadding(
                0,
                5,
                0,
                0
        );

        referralCard.addView(referralTitle);
        referralCard.addView(referralAmount);
        referralCard.addView(referralInfo);

        main.addView(referralCard);

        // TASK
        LinearLayout taskCard =
                createCard();

        TextView taskTitle =
                new TextView(this);

        taskTitle.setText(
                "Task Earnings"
        );

        taskTitle.setTextColor(DARK);
        taskTitle.setTextSize(18);
        taskTitle.setTypeface(
                null,
                Typeface.BOLD
        );

        TextView taskAmount =
                new TextView(this);

        taskAmount.setText(
                formatMoney(taskEarnings)
        );

        taskAmount.setTextColor(BLUE);
        taskAmount.setTextSize(25);
        taskAmount.setTypeface(
                null,
                Typeface.BOLD
        );

        taskAmount.setPadding(
                0,
                10,
                0,
                0
        );

        TextView taskInfo =
                new TextView(this);

        taskInfo.setText(
                "Complete tasks and earn rewards"
        );

        taskInfo.setTextColor(Color.GRAY);
        taskInfo.setTextSize(14);
        taskInfo.setPadding(
                0,
                5,
                0,
                0
        );

        taskCard.addView(taskTitle);
        taskCard.addView(taskAmount);
        taskCard.addView(taskInfo);

        main.addView(taskCard);

        // HISTORY
        LinearLayout historyCard =
                createCard();

        TextView historyTitle =
                new TextView(this);

        historyTitle.setText(
                "Transaction History"
        );

        historyTitle.setTextColor(DARK);
        historyTitle.setTextSize(19);
        historyTitle.setTypeface(
                null,
                Typeface.BOLD
        );

        TextView historyText =
                new TextView(this);

        String history =
                prefs.getString(
                        "transaction_history",
                        ""
                );

        if (history.equals("")) {

            historyText.setText(
                    "No transactions yet"
            );

        } else {

            historyText.setText(history);
        }

        historyText.setTextColor(Color.GRAY);
        historyText.setTextSize(15);
        historyText.setGravity(
                Gravity.CENTER
        );

        historyText.setPadding(
                0,
                25,
                0,
                25
        );

        historyCard.addView(historyTitle);
        historyCard.addView(historyText);

        main.addView(historyCard);

        scrollView.addView(main);

        setContentView(scrollView);
    }

    private LinearLayout createCard() {

        LinearLayout card =
                new LinearLayout(this);

        card.setOrientation(
                LinearLayout.VERTICAL
        );

        card.setPadding(
                25,
                22,
                25,
                22
        );

        GradientDrawable background =
                new GradientDrawable();

        background.setColor(Color.WHITE);
        background.setCornerRadius(25);

        card.setBackground(background);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(
                20,
                15,
                20,
                5
        );

        card.setLayoutParams(params);

        return card;
    }

    private String formatMoney(float amount) {

        return String.format(
                Locale.getDefault(),
                "₹%.2f",
                amount
        );
    }
}