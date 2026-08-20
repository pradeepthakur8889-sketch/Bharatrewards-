package com.bharatreward.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import java.util.Locale;

public class ReferralActivity extends Activity {

    int PURPLE = Color.rgb(25, 5, 70);
    int GOLD = Color.rgb(255, 193, 7);
    int GREEN = Color.rgb(35, 150, 75);

    SharedPreferences prefs;

    TextView totalReferrals;
    TextView referralEarning;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences(
                "BharatReward",
                MODE_PRIVATE
        );

        showReferralScreen();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (prefs != null && totalReferrals != null) {
            updateReferralData();
        }
    }

    private void showReferralScreen() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);

        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.rgb(25, 5, 75),
                        Color.rgb(55, 15, 105),
                        Color.rgb(105, 50, 45)
                }
        );

        root.setBackground(background);

        // TOP BAR
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(15, 10, 15, 10);

        TextView back = new TextView(this);
        back.setText("<");
        back.setTextSize(32);
        back.setTextColor(Color.WHITE);
        back.setGravity(Gravity.CENTER);

        topBar.addView(
                back,
                new LinearLayout.LayoutParams(60, 60)
        );

        TextView title = new TextView(this);
        title.setText("Refer & Earn");
        title.setTextSize(22);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);

        topBar.addView(title);

        root.addView(topBar);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // SCROLL
        ScrollView scroll = new ScrollView(this);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(20, 20, 20, 30);

        // CARD
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(25, 30, 25, 30);

        GradientDrawable cardBackground = new GradientDrawable();
        cardBackground.setColor(Color.WHITE);
        cardBackground.setCornerRadius(30);

        card.setBackground(cardBackground);

        // HEADING
        TextView heading = new TextView(this);
        heading.setText("Invite Friends");
        heading.setTextSize(27);
        heading.setTextColor(PURPLE);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        heading.setGravity(Gravity.CENTER);

        card.addView(heading);

        // DESCRIPTION
        TextView description = new TextView(this);
        description.setText(
                "Share your referral code with friends and earn rewards."
        );
        description.setTextSize(16);
        description.setTextColor(Color.DKGRAY);
        description.setGravity(Gravity.CENTER);
        description.setPadding(10, 15, 10, 25);

        card.addView(description);

        // CODE LABEL
        TextView codeLabel = new TextView(this);
        codeLabel.setText("YOUR REFERRAL CODE");
        codeLabel.setTextSize(14);
        codeLabel.setTextColor(Color.GRAY);
        codeLabel.setGravity(Gravity.CENTER);

        card.addView(codeLabel);

        // CODE
        TextView code = new TextView(this);
        code.setText("BR2026");
        code.setTextSize(30);
        code.setTextColor(PURPLE);
        code.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        code.setGravity(Gravity.CENTER);
        code.setPadding(0, 15, 0, 20);

        card.addView(code);

        // COPY
        Button copy = new Button(this);
        copy.setText("COPY CODE");
        copy.setTextSize(15);
        copy.setTextColor(PURPLE);
        copy.setTypeface(Typeface.DEFAULT, Typeface.BOLD);

        GradientDrawable copyBackground = new GradientDrawable();
        copyBackground.setColor(GOLD);
        copyBackground.setCornerRadius(35);

        copy.setBackground(copyBackground);

        card.addView(
                copy,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        65
                )
        );

        copy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ClipboardManager clipboard =
                        (ClipboardManager) getSystemService(
                                Context.CLIPBOARD_SERVICE
                        );

                ClipData clip = ClipData.newPlainText(
                        "Referral Code",
                        "BR2026"
                );

                clipboard.setPrimaryClip(clip);

                Toast.makeText(
                        ReferralActivity.this,
                        "Referral code copied",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // SHARE
        Button share = new Button(this);
        share.setText("SHARE WITH FRIENDS");
        share.setTextSize(15);
        share.setTextColor(Color.WHITE);
        share.setTypeface(Typeface.DEFAULT, Typeface.BOLD);

        GradientDrawable shareBackground = new GradientDrawable();
        shareBackground.setColor(GREEN);
        shareBackground.setCornerRadius(35);

        share.setBackground(shareBackground);

        LinearLayout.LayoutParams shareParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        65
                );

        shareParams.setMargins(0, 15, 0, 0);

        card.addView(share, shareParams);

        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");

                intent.putExtra(
                        Intent.EXTRA_TEXT,
                        "Join Bharat Reward and earn rewards. My referral code is BR2026"
                );

                startActivity(
                        Intent.createChooser(
                                intent,
                                "Share Referral Code"
                        )
                );
            }
        });

        // REFERRAL REWARD
        TextView reward = new TextView(this);
        reward.setText(
                "Referral Reward\n\n" +
                "Earn ₹10 for every successful referral."
        );
        reward.setTextSize(17);
        reward.setTextColor(PURPLE);
        reward.setGravity(Gravity.CENTER);
        reward.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        reward.setPadding(10, 30, 10, 20);

        card.addView(reward);

        // TOTAL REFERRALS
        totalReferrals = new TextView(this);
        totalReferrals.setTextSize(19);
        totalReferrals.setTextColor(GREEN);
        totalReferrals.setGravity(Gravity.CENTER);
        totalReferrals.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        totalReferrals.setPadding(10, 15, 10, 10);

        card.addView(totalReferrals);

        // REFERRAL EARNING
        referralEarning = new TextView(this);
        referralEarning.setTextSize(18);
        referralEarning.setTextColor(PURPLE);
        referralEarning.setGravity(Gravity.CENTER);
        referralEarning.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        referralEarning.setPadding(10, 5, 10, 10);

        card.addView(referralEarning);

        content.addView(
                card,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                )
        );

        scroll.addView(content);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0,
                        1
                )
        );

        setContentView(root);

        updateReferralData();
    }

    private void updateReferralData() {

        int count = prefs.getInt(
                "referral_count",
                0
        );

        float earning = prefs.getFloat(
                "referral_earnings",
                0.0f
        );

        totalReferrals.setText(
                "Total Referrals\n" + count
        );

        referralEarning.setText(
                "Referral Earnings\n₹" +
                String.format(
                        Locale.getDefault(),
                        "%.2f",
                        earning
                )
        );
    }

    // CALL THIS WHEN A REAL SUCCESSFUL REFERRAL IS CONFIRMED
    public static void addSuccessfulReferral(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(
                        "BharatReward",
                        Context.MODE_PRIVATE
                );

        int oldCount =
                prefs.getInt(
                        "referral_count",
                        0
                );

        float oldEarning =
                prefs.getFloat(
                        "referral_earnings",
                        0.0f
                );

        float reward = 10.0f;

        float newEarning =
                oldEarning + reward;

        // TODAY EARNING
        String today =
                new java.text.SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                ).format(
                        new java.util.Date()
                );

        String savedDate =
                prefs.getString(
                        "earning_date",
                        ""
                );

        float todayEarning = 0.0f;

        if (today.equals(savedDate)) {

            todayEarning =
                    prefs.getFloat(
                            "today_earnings",
                            0.0f
                    );
        }

        todayEarning += reward;

        prefs.edit()
                .putInt(
                        "referral_count",
                        oldCount + 1
                )
                .putFloat(
                        "referral_earnings",
                        newEarning
                )
                .putString(
                        "earning_date",
                        today
                )
                .putFloat(
                        "today_earnings",
                        todayEarning
                )
                .apply();
    }
}