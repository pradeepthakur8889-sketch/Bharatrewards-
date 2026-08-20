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
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

public class MainActivity extends Activity {

    int darkPurple = Color.rgb(25, 5, 70);
    int gold = Color.rgb(255, 193, 7);
    int green = Color.rgb(35, 150, 75);

    LinearLayout drawer;
    boolean drawerOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // CHECK REGISTRATION
        SharedPreferences prefs =
                getSharedPreferences(
                        "BharatReward",
                        MODE_PRIVATE
                );

        boolean isRegistered =
                prefs.getBoolean("is_registered", false);

        if (!isRegistered) {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            RegisterActivity.class
                    );

            startActivity(intent);
            finish();

            return;
        }

        showDashboard();
    }

    private void showDashboard() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);

        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.rgb(25, 5, 75),
                        Color.rgb(55, 15, 105),
                        Color.rgb(105, 50, 45)
                }
        );

        root.setBackground(bg);

        // TOP BAR
        LinearLayout topBar = new LinearLayout(this);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(15, 10, 15, 10);

        TextView menu = new TextView(this);
        menu.setText("☰");
        menu.setTextSize(32);
        menu.setTextColor(Color.WHITE);
        menu.setGravity(Gravity.CENTER);

        topBar.addView(
                menu,
                new LinearLayout.LayoutParams(60, 60)
        );

        TextView appName = new TextView(this);
        appName.setText("Bharat Reward");
        appName.setTextSize(22);
        appName.setTextColor(Color.WHITE);
        appName.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );

        topBar.addView(appName);
        root.addView(topBar);

        // SCROLL
        ScrollView scroll = new ScrollView(this);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(20, 15, 20, 30);

        TextView welcome = new TextView(this);
        welcome.setText("Welcome to Bharat Reward");
        welcome.setTextSize(27);
        welcome.setTextColor(Color.WHITE);
        welcome.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        welcome.setGravity(Gravity.CENTER);
        welcome.setPadding(0, 10, 0, 20);

        content.addView(welcome);

        // BALANCE CARD
        LinearLayout balanceCard = new LinearLayout(this);
        balanceCard.setOrientation(LinearLayout.VERTICAL);
        balanceCard.setGravity(Gravity.CENTER);
        balanceCard.setPadding(20, 20, 20, 20);

        GradientDrawable whiteBg = new GradientDrawable();
        whiteBg.setColor(Color.WHITE);
        whiteBg.setCornerRadius(30);
        balanceCard.setBackground(whiteBg);

        TextView balanceTitle = new TextView(this);
        balanceTitle.setText("Total Balance");
        balanceTitle.setTextSize(18);
        balanceTitle.setTextColor(darkPurple);
        balanceTitle.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        balanceTitle.setGravity(Gravity.CENTER);

        TextView balance = new TextView(this);
        balance.setText("₹ 0.00");
        balance.setTextSize(36);
        balance.setTextColor(green);
        balance.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        balance.setGravity(Gravity.CENTER);

        TextView earning = new TextView(this);
        earning.setText("Reward ₹0  •  Earning ₹0");
        earning.setTextSize(14);
        earning.setTextColor(Color.DKGRAY);
        earning.setGravity(Gravity.CENTER);

        balanceCard.addView(balanceTitle);
        balanceCard.addView(balance);
        balanceCard.addView(earning);

        LinearLayout.LayoutParams balanceParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        balanceParams.setMargins(0, 0, 0, 20);

        content.addView(
                balanceCard,
                balanceParams
        );

        // QUICK ACTIONS
        TextView quickTitle = new TextView(this);
        quickTitle.setText("Quick Actions");
        quickTitle.setTextSize(22);
        quickTitle.setTextColor(Color.WHITE);
        quickTitle.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        quickTitle.setPadding(5, 5, 5, 12);

        content.addView(quickTitle);

        LinearLayout quickRow = new LinearLayout(this);
        quickRow.setOrientation(LinearLayout.HORIZONTAL);

        Button refer =
                createGoldButton("Refer & Earn");

        Button tasks =
                createGoldButton("Tasks");

        quickRow.addView(
                refer,
                new LinearLayout.LayoutParams(
                        0,
                        75,
                        1
                )
        );

        LinearLayout.LayoutParams taskParams =
                new LinearLayout.LayoutParams(
                        0,
                        75,
                        1
                );

        taskParams.setMargins(10, 0, 0, 0);

        quickRow.addView(
                tasks,
                taskParams
        );

        content.addView(quickRow);

        // REFER
        refer.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        try {

                            startActivity(
                                    new Intent(
                                            MainActivity.this,
                                            ReferralActivity.class
                                    )
                            );

                        } catch (Exception e) {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Referral screen error",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );

        // TASKS
        tasks.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        try {

                            startActivity(
                                    new Intent(
                                            MainActivity.this,
                                            TasksActivity.class
                                    )
                            );

                        } catch (Exception e) {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Tasks screen error",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );

        // AVAILABLE TASKS
        TextView taskHeading = new TextView(this);
        taskHeading.setText("Available Tasks");
        taskHeading.setTextSize(23);
        taskHeading.setTextColor(Color.WHITE);
        taskHeading.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        taskHeading.setPadding(5, 25, 5, 12);

        content.addView(taskHeading);

        addTask(
                content,
                "Install & Try App",
                "Complete the task and earn reward",
                "₹ 10"
        );

        addTask(
                content,
                "Play & Earn",
                "Play the featured game",
                "₹ 15"
        );

        addTask(
                content,
                "Shopping Offer",
                "Complete shopping offer",
                "₹ 20"
        );

        addTask(
                content,
                "Watch & Earn",
                "Watch video and earn",
                "₹ 5"
        );

        TextView footer = new TextView(this);
        footer.setText(
                "More exciting rewards coming soon!"
        );
        footer.setTextSize(14);
        footer.setTextColor(Color.WHITE);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 20, 0, 20);

        content.addView(footer);

        scroll.addView(content);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0,
                        1
                )
        );

        // DRAWER
        drawer = createDrawer();

        root.addView(
                drawer,
                new LinearLayout.LayoutParams(
                        310,
                        LinearLayout.LayoutParams.MATCH_PARENT
                )
        );

        drawer.setVisibility(View.GONE);

        setContentView(root);

        // MENU
        menu.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        if (drawerOpen) {

                            drawer.setVisibility(
                                    View.GONE
                            );

                            drawerOpen = false;

                        } else {

                            drawer.setVisibility(
                                    View.VISIBLE
                            );

                            drawerOpen = true;
                        }
                    }
                }
        );
    }

    private LinearLayout createDrawer() {

        LinearLayout d =
                new LinearLayout(this);

        d.setOrientation(
                LinearLayout.VERTICAL
        );

        d.setPadding(
                20,
                45,
                20,
                20
        );

        GradientDrawable drawerBg =
                new GradientDrawable(
                        GradientDrawable.Orientation.TOP_BOTTOM,
                        new int[]{
                                Color.rgb(35, 10, 90),
                                Color.rgb(70, 20, 110)
                        }
                );

        d.setBackground(drawerBg);

        TextView logo =
                new TextView(this);

        logo.setText("Bharat Reward");
        logo.setTextSize(27);
        logo.setTextColor(Color.WHITE);
        logo.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );
        logo.setPadding(
                10,
                10,
                10,
                30
        );

        d.addView(logo);

        addMenuItem(d, "Dashboard", 0);
        addMenuItem(d, "Refer & Earn", 1);
        addMenuItem(d, "All Tasks", 2);
        addMenuItem(d, "My Earnings", 3);
        addMenuItem(d, "Withdraw", 4);
        addMenuItem(d, "My Profile", 5);
        addMenuItem(d, "Transactions", 6);
        addMenuItem(d, "Settings", 7);

        return d;
    }

    private void addMenuItem(
            LinearLayout d,
            String text,
            final int type
    ) {

        TextView item =
                new TextView(this);

        item.setText(text);
        item.setTextSize(18);
        item.setTextColor(Color.WHITE);
        item.setGravity(
                Gravity.CENTER_VERTICAL
        );
        item.setPadding(
                15,
                17,
                10,
                17
        );

        d.addView(item);

        item.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        drawer.setVisibility(
                                View.GONE
                        );

                        drawerOpen = false;

                        if (type == 0) {

                            showDashboard();

                        } else if (type == 1) {

                            startActivity(
                                    new Intent(
                                            MainActivity.this,
                                            ReferralActivity.class
                                    )
                            );

                        } else if (type == 2) {

                            startActivity(
                                    new Intent(
                                            MainActivity.this,
                                            TasksActivity.class
                                    )
                            );

                        } else if (type == 3) {

                            startActivity(
                                    new Intent(
                                            MainActivity.this,
                                            EarningsActivity.class
                                    )
                            );

                        } else {

                            Toast.makeText(
                                    MainActivity.this,
                                    "This section will be added next",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );
    }

    private Button createGoldButton(
            String text
    ) {

        Button b =
                new Button(this);

        b.setText(text);
        b.setTextSize(14);
        b.setTextColor(darkPurple);
        b.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );

        GradientDrawable bg =
                new GradientDrawable();

        bg.setColor(gold);
        bg.setCornerRadius(35);

        b.setBackground(bg);

        return b;
    }

    private void addTask(
            LinearLayout content,
            String name,
            String description,
            String rewardAmount
    ) {

        LinearLayout card =
                new LinearLayout(this);

        card.setOrientation(
                LinearLayout.VERTICAL
        );

        card.setPadding(
                18,
                15,
                18,
                15
        );

        GradientDrawable cardBg =
                new GradientDrawable();

        cardBg.setColor(Color.WHITE);
        cardBg.setCornerRadius(25);

        card.setBackground(cardBg);

        TextView nameView =
                new TextView(this);

        nameView.setText(name);
        nameView.setTextSize(18);
        nameView.setTextColor(darkPurple);
        nameView.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );

        TextView desc =
                new TextView(this);

        desc.setText(description);
        desc.setTextSize(13);
        desc.setTextColor(Color.DKGRAY);
        desc.setPadding(
                0,
                4,
                0,
                5
        );

        TextView rewardView =
                new TextView(this);

        rewardView.setText(
                "Reward: " + rewardAmount
        );

        rewardView.setTextSize(17);
        rewardView.setTextColor(green);
        rewardView.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );

        Button get =
                new Button(this);

        get.setText("GET REWARD");
        get.setTextColor(darkPurple);
        get.setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
        );

        GradientDrawable getBg =
                new GradientDrawable();

        getBg.setColor(gold);
        getBg.setCornerRadius(35);

        get.setBackground(getBg);

        card.addView(nameView);
        card.addView(desc);
        card.addView(rewardView);
        card.addView(get);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(
                0,
                0,
                0,
                15
        );

        content.addView(
                card,
                params
        );

        get.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        try {

                            startActivity(
                                    new Intent(
                                            MainActivity.this,
                                            TasksActivity.class
                                    )
                            );

                        } catch (Exception e) {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Tasks screen error",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );
    }
}