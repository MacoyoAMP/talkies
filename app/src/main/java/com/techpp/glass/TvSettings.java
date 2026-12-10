package com.techpp.glass;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.provider.Settings;

/** Opens the TV's own settings screen across Android TV and Fire TV. */
final class TvSettings {
    private static final String CATEGORY_LEANBACK_SETTINGS = "android.intent.category.LEANBACK_SETTINGS";

    private TvSettings() { }

    static Intent intent(Context context) {
        PackageManager pm = context.getPackageManager();
        Intent leanback = new Intent(Intent.ACTION_MAIN).addCategory(CATEGORY_LEANBACK_SETTINGS);
        if (pm.resolveActivity(leanback, 0) != null) return leanback;

        Intent standard = new Intent(Settings.ACTION_SETTINGS);
        if (pm.resolveActivity(standard, 0) != null) return standard;

        Intent androidTv = new Intent(Intent.ACTION_MAIN)
                .setClassName("com.android.tv.settings", "com.android.tv.settings.MainSettings");
        return androidTv;
    }
}
