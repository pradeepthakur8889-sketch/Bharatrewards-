package com.bharatreward.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.SharedPreferences;

public class RegisterActivity extends Activity {

    int PURPLE = Color.rgb(25, 5, 70);
    int GOLD = Color.rgb(255, 193, 7);

    EditText nameInput;
    EditText mobileInput;
    EditText referralInput;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences(
                "BharatReward",
                MODE_PRIVATE
        );

        showRegisterScreen();
    }

    private void showRegisterScreen() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 30, 25, 30);

        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.rgb(25, 5, 75),
                        Color.rgb(55, 15, 105),
                        Color.rgb(105, 50, 45)
                }
        );

        root.setBackground(bg);

        TextView title = new TextView(this);
        title.setText("Bharat Reward");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        title.setGravity(Gravity.CENTER);

        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Create Your Account");
        subtitle.setTextSize(18);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 10, 0, 25);

        root.addView(subtitle);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(25, 25, 25, 25);

        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(Color.WHITE);
        cardBg.setCornerRadius(30);

        card.setBackground(cardBg);

        nameInput = createInput("Full Name");
        mobileInput = createInput("Mobile Number");
        referralInput = createInput("Referral Code (Optional)");

        card.addView(nameInput);
        card.addView(mobileInput);
        card.addView(referralInput);

        Button register = new Button(this);
        register.setText("CREATE ACCOUNT");
        register.setTextSize(16);
        register.setTextColor(PURPLE);
        register.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );

        GradientDrawable buttonBg = new GradientDrawable();
        buttonBg.setColor(GOLD);
        buttonBg.setCornerRadius(35);

        register.setBackground(buttonBg);

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        -1,
                        65
                );

        buttonParams.setMargins(0, 15, 0, 0);

        card.addView(register, buttonParams);

        root.addView(
                card,
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                )
        );

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });

        setContentView(root);
    }

    private EditText createInput(String hint) {

        EditText input = new EditText(this);

        input.setHint(hint);
        input.setTextSize(16);
        input.setTextColor(Color.DKGRAY);
        input.setHintTextColor(Color.GRAY);
        input.setSingleLine(true);
        input.setPadding(20, 5, 20, 5);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1,
                        60
                );

        params.setMargins(0, 0, 0, 12);

        input.setLayoutParams(params);

        return input;
    }

    private void registerUser() {

        String name =
                nameInput.getText()
                        .toString()
                        .trim();

        String mobile =
                mobileInput.getText()
                        .toString()
                        .trim();

        String referralCode =
                referralInput.getText()
                        .toString()
                        .trim()
                        .toUpperCase();

        if (name.length() == 0) {
            nameInput.setError("Enter your name");
            return;
        }

        if (mobile.length() < 10) {
            mobileInput.setError(
                    "Enter valid mobile number"
            );
            return;
        }

        if (referralCode.length() > 0) {

            if (!referralCode.equals("BR2026")) {

                Toast.makeText(
                        this,
                        "Invalid referral code",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }
        }

        String myReferralCode =
                "BR" +
                String.valueOf(
                        System.currentTimeMillis()
                ).substring(7);

        prefs.edit()
                .putString("user_name", name)
                .putString("user_mobile", mobile)
                .putString(
                        "my_referral_code",
                        myReferralCode
                )
                .putBoolean(
                        "is_registered",
                        true
                )
                .apply();

        Toast.makeText(
                this,
                "Account created successfully!",
                Toast.LENGTH_SHORT
        ).show();

        Intent intent =
                new Intent(
                        RegisterActivity.this,
                        MainActivity.class
                );

        startActivity(intent);

        finish();
    }
}