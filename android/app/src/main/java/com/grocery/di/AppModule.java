package com.grocery.di;

import android.content.Context;
import androidx.room.Room;
import com.grocery.BuildConfig;
import com.grocery.data.local.dao.*;
import com.grocery.data.local.db.AppDatabase;
import com.grocery.data.remote.api.GroceryApiService;
import com.grocery.utils.SessionManager;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import okhttp3.*;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import javax.inject.Singleton;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides @Singleton
    public AppDatabase provideDatabase(@ApplicationContext Context ctx) {
        return Room.databaseBuilder(ctx, AppDatabase.class, AppDatabase.DATABASE_NAME)
            .fallbackToDestructiveMigration()
            .build();
    }

    @Provides @Singleton public ProductDao provideProductDao(AppDatabase db) { return db.productDao(); }
    @Provides @Singleton public CartDao    provideCartDao   (AppDatabase db) { return db.cartDao();    }
    @Provides @Singleton public OrderDao   provideOrderDao  (AppDatabase db) { return db.orderDao();   }

    @Provides @Singleton
    public OkHttpClient provideOkHttpClient(SessionManager sessionManager) {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(BuildConfig.DEBUG
            ? HttpLoggingInterceptor.Level.BODY
            : HttpLoggingInterceptor.Level.NONE);
        return new OkHttpClient.Builder()
            .addInterceptor(chain -> {
                Request original = chain.request();
                String token = sessionManager.getAccessToken();
                if (token != null && original.header("Authorization") == null) {
                    Request req = original.newBuilder()
                        .header("Authorization", "Bearer " + token).build();
                    return chain.proceed(req);
                }
                return chain.proceed(original);
            })
            .addInterceptor(logging)
            .build();
    }

    @Provides @Singleton
    public GroceryApiService provideApiService(OkHttpClient client) {
        return new Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .build()
            .create(GroceryApiService.class);
    }

    @Provides @Singleton
    public SessionManager provideSessionManager(@ApplicationContext Context ctx) {
        return new SessionManager(ctx);
    }
}
