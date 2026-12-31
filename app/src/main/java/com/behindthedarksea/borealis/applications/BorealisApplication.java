package com.behindthedarksea.borealis.applications;

import androidx.annotation.NonNull;
import com.behindthedarksea.borealis.R;
import candybar.lib.applications.CandyBarApplication;

public class BorealisApplication extends CandyBarApplication {
    @NonNull
    @Override
    public Class<?> getDrawableClass() {
        return R.drawable.class;
    }

    @NonNull
    @Override
    public Configuration onInit() {
        Configuration configuration = new Configuration();
        configuration.setGenerateAppFilter(true);
        configuration.setGenerateAppMap(true);
        configuration.setGenerateThemeResources(true);
        return configuration;
    }
}
