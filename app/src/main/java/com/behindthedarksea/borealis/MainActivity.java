package com.behindthedarksea.borealis;

import androidx.annotation.NonNull;
import candybar.lib.activities.CandyBarMainActivity;

public class MainActivity extends CandyBarMainActivity {
    @NonNull
    @Override
    public ActivityConfiguration onInit() {
        return new ActivityConfiguration()
                .setLicenseCheckerEnabled(false)
                .setDonationProductsId(new String[0])
                .setPremiumRequestProducts(new String[0], new int[0]);
    }
}
