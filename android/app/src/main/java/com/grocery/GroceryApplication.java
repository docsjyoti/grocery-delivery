package com.grocery.app;

import android.app.Application;
import com.stripe.android.PaymentConfiguration;
import dagger.hilt.android.HiltAndroidApp;

/**
 * Application entry point.
 * Hilt DI is bootstrapped here.
 */
@HiltAndroidApp
public class GroceryApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        // Stripe init — replace with your publishable key
        PaymentConfiguration.init(getApplicationContext(), "pk_test_YOUR_STRIPE_KEY");
    }
}
