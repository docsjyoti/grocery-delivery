package com.grocery.service;

import android.app.*;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.*;
import com.grocery.R;
import com.grocery.ui.home.MainActivity;

/** Firebase Cloud Messaging — handles push notifications for orders and chat. */
public class GroceryFCMService extends FirebaseMessagingService {

    private static final String CHANNEL_ORDERS = "channel_orders";
    private static final String CHANNEL_CHAT   = "channel_chat";

    @Override
    public void onNewToken(String token) {
        super.onNewToken(token);
        // Send token to backend: PUT /users/me/fcm-token
    }

    @Override
    public void onMessageReceived(RemoteMessage message) {
        if (message.getData().isEmpty()) return;

        String type    = message.getData().get("type");    // ORDER_UPDATE | CHAT | PROMO
        String title   = message.getData().get("title");
        String body    = message.getData().get("body");
        String orderId = message.getData().get("orderId");

        String channelId = "CHAT".equals(type) ? CHANNEL_CHAT : CHANNEL_ORDERS;
        sendNotification(title, body, channelId, orderId);
    }

    private void sendNotification(String title, String body, String channelId, String orderId) {
        createChannels();

        Intent intent = new Intent(this, MainActivity.class);
        if (orderId != null) intent.putExtra("orderId", orderId);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pending = PendingIntent.getActivity(
                this, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(title)
                .setContentText(body)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pending);

        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        nm.notify((int) System.currentTimeMillis(), builder.build());
    }

    private void createChannels() {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        NotificationChannel orders = new NotificationChannel(
                CHANNEL_ORDERS, "Order Updates", NotificationManager.IMPORTANCE_HIGH);
        orders.setDescription("Order status changes, delivery updates");

        NotificationChannel chat = new NotificationChannel(
                CHANNEL_CHAT, "Chat Messages", NotificationManager.IMPORTANCE_DEFAULT);
        chat.setDescription("Messages from store and delivery agents");

        nm.createNotificationChannel(orders);
        nm.createNotificationChannel(chat);
    }
}
