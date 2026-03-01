package com.grocery.data.local.db;

import android.content.Context;
import androidx.room.*;
import com.grocery.data.local.dao.*;
import com.grocery.data.model.*;

/**
 * Room database — single-instance, version-controlled.
 * Handles offline caching for products, cart, orders, and chat.
 */
@Database(
    entities = {
        Product.class,
        User.class,
        Order.class,
        OrderItem.class,
        CartItem.class,
        ChatMessage.class
    },
    version = 1,
    exportSchema = false
)
public abstract class GroceryDatabase extends RoomDatabase {

    private static volatile GroceryDatabase INSTANCE;

    // ── DAOs ────────────────────────────────────────────────────
    public abstract ProductDao     productDao();
    public abstract CartDao        cartDao();
    public abstract OrderDao       orderDao();
    public abstract ChatMessageDao chatMessageDao();

    // ── Singleton ────────────────────────────────────────────────
    public static GroceryDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (GroceryDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            GroceryDatabase.class,
                            "grocery_local.db"
                        )
                        .fallbackToDestructiveMigration()
                        .build();
                }
            }
        }
        return INSTANCE;
    }
}
