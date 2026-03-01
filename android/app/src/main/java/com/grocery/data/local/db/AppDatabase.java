package com.grocery.data.local.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.grocery.data.local.dao.*;
import com.grocery.data.model.*;

@Database(
    entities  = { User.class, Product.class, CartItem.class, Order.class },
    version   = 1,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {
    public static final String DATABASE_NAME = "grocery_db";

    public abstract ProductDao productDao();
    public abstract CartDao    cartDao();
    public abstract OrderDao   orderDao();
}
