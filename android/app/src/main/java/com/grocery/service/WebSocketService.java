package com.grocery.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.grocery.BuildConfig;
import com.grocery.utils.SessionManager;
import ua.naiksoftware.stomp.Stomp;
import ua.naiksoftware.stomp.StompClient;
import io.reactivex.disposables.CompositeDisposable;

/**
 * Maintains a persistent WebSocket / STOMP connection for real-time chat
 * and live order-status updates.
 */
public class WebSocketService extends Service {

    private StompClient          stompClient;
    private CompositeDisposable  disposables;

    public static final String ACTION_CONNECT    = "ACTION_CONNECT";
    public static final String ACTION_DISCONNECT = "ACTION_DISCONNECT";
    public static final String ACTION_SUBSCRIBE  = "ACTION_SUBSCRIBE";

    public static final String BROADCAST_MESSAGE = "com.grocery.CHAT_MESSAGE";
    public static final String BROADCAST_ORDER   = "com.grocery.ORDER_UPDATE";

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) return START_STICKY;

        switch (intent.getAction() == null ? "" : intent.getAction()) {
            case ACTION_CONNECT:
                connect();
                break;
            case ACTION_DISCONNECT:
                disconnect();
                break;
        }
        return START_STICKY;
    }

    private void connect() {
        if (stompClient != null && stompClient.isConnected()) return;
        disposables = new CompositeDisposable();

        stompClient = Stomp.over(Stomp.ConnectionProvider.OKHTTP, BuildConfig.WS_URL);
        stompClient.connect();

        // Subscribe to personal queue: order updates
        disposables.add(
            stompClient.topic("/user/queue/orders")
                .subscribe(msg -> {
                    Intent broadcast = new Intent(BROADCAST_ORDER);
                    broadcast.putExtra("payload", msg.getPayload());
                    sendBroadcast(broadcast);
                }, Throwable::printStackTrace)
        );
    }

    public void subscribeToRoom(String roomId) {
        if (stompClient == null || !stompClient.isConnected()) return;
        disposables.add(
            stompClient.topic("/topic/chat/" + roomId)
                .subscribe(msg -> {
                    Intent broadcast = new Intent(BROADCAST_MESSAGE);
                    broadcast.putExtra("roomId", roomId);
                    broadcast.putExtra("payload", msg.getPayload());
                    sendBroadcast(broadcast);
                }, Throwable::printStackTrace)
        );
    }

    public void sendMessage(String roomId, String json) {
        if (stompClient != null && stompClient.isConnected()) {
            stompClient.send("/app/chat/" + roomId, json).subscribe();
        }
    }

    private void disconnect() {
        if (disposables != null) disposables.clear();
        if (stompClient != null) stompClient.disconnect();
    }

    @Override
    public void onDestroy() {
        disconnect();
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) { return null; }
}
