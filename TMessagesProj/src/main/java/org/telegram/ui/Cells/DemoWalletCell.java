package org.telegram.ui.Cells;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

/**
 * Local visual-only demo panel. Values are supplied by ProfileActivity and never
 * represent Telegram, TON, Stars, Premium, or payment state.
 */
public class DemoWalletCell extends LinearLayout {
    private final TextView titleView;
    private final TextView badgeView;
    private final TextView balancesView;
    private final TextView giftsView;
    private final TextView shopButton;

    public DemoWalletCell(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        setOrientation(VERTICAL);
        setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(14), AndroidUtilities.dp(16), AndroidUtilities.dp(14));
        GradientDrawable background = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xff39265f, 0xff1d4770});
        background.setCornerRadius(AndroidUtilities.dp(18));
        setBackground(background);
        setClickable(true);
        setFocusable(true);

        LinearLayout header = new LinearLayout(context);
        header.setGravity(Gravity.CENTER_VERTICAL);
        titleView = label(context, "🎁  Demo Wallet & Gifts", 16, Color.WHITE);
        header.addView(titleView, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f));
        badgeView = label(context, "SCAM/DEMO", 11, 0xffffd6d6);
        badgeView.setGravity(Gravity.CENTER);
        badgeView.setPadding(AndroidUtilities.dp(8), AndroidUtilities.dp(4), AndroidUtilities.dp(8), AndroidUtilities.dp(4));
        GradientDrawable badgeBackground = new GradientDrawable();
        badgeBackground.setColor(0xff9f2438);
        badgeBackground.setCornerRadius(AndroidUtilities.dp(9));
        badgeView.setBackground(badgeBackground);
        header.addView(badgeView, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));
        addView(header, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        balancesView = label(context, "TON (DEMO) 0.0000   •   Stars (DEMO) 0", 14, 0xfff3eaff);
        addView(balancesView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 10, 0, 0));
        giftsView = label(context, "Gifts (DEMO): 🎁 0   ✨ 0   🪙 0", 13, 0xffd7e8ff);
        addView(giftsView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 5, 0, 0));
        TextView hint = label(context, "Нажмите, чтобы изменить локальные demo-значения", 12, 0xffb9c9dd);
        addView(hint, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 8, 0, 0));
        shopButton = label(context, "🛍  Открыть SCAM/DEMO-магазин", 13, 0xffffffff);
        shopButton.setGravity(Gravity.CENTER);
        shopButton.setPadding(AndroidUtilities.dp(10), AndroidUtilities.dp(9), AndroidUtilities.dp(10), AndroidUtilities.dp(9));
        GradientDrawable shopBackground = new GradientDrawable();
        shopBackground.setColor(0x553f8cff);
        shopBackground.setCornerRadius(AndroidUtilities.dp(12));
        shopButton.setBackground(shopBackground);
        shopButton.setClickable(true);
        shopButton.setFocusable(true);
        addView(shopButton, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 10, 0, 0));
    }

    private static TextView label(Context context, String text, float size, int color) {
        TextView view = new TextView(context);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    public void setShopClickListener(OnClickListener listener) {
        shopButton.setOnClickListener(listener);
    }

    public void bind(String ton, String stars, String gifts) {
        balancesView.setText("TON (DEMO) " + ton + "   •   Stars (DEMO) " + stars);
        giftsView.setText("Gifts (DEMO): " + gifts);
        setContentDescription("SCAM/DEMO. TON demo " + ton + ". Stars demo " + stars + ". Gifts demo " + gifts);
    }
}
