package com.grocery.ui.auth;

import androidx.lifecycle.*;
import com.grocery.data.model.User;
import com.grocery.data.remote.api.GroceryApiService;
import com.grocery.data.remote.dto.*;
import com.grocery.utils.SessionManager;
import javax.inject.Inject;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

@HiltViewModel
public class AuthViewModel extends ViewModel {

    private final GroceryApiService apiService;
    private final SessionManager    sessionManager;

    private final MutableLiveData<AuthState> authState = new MutableLiveData<>();

    @Inject
    public AuthViewModel(GroceryApiService apiService, SessionManager sessionManager) {
        this.apiService     = apiService;
        this.sessionManager = sessionManager;
    }

    public LiveData<AuthState> getAuthState() { return authState; }

    public void login(String email, String password) {
        authState.setValue(AuthState.LOADING);
        apiService.login(new LoginRequest(email, password))
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                response -> {
                    sessionManager.saveTokens(response.getAccessToken(), response.getRefreshToken());
                    sessionManager.saveUser(response.getUser());
                    authState.setValue(AuthState.SUCCESS);
                },
                error -> authState.setValue(AuthState.ERROR)
            );
    }

    public void register(String username, String email, String password, String fullName, String phone) {
        authState.setValue(AuthState.LOADING);
        apiService.register(new RegisterRequest(username, email, password, fullName, phone))
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                response -> {
                    sessionManager.saveTokens(response.getAccessToken(), response.getRefreshToken());
                    sessionManager.saveUser(response.getUser());
                    authState.setValue(AuthState.SUCCESS);
                },
                error -> authState.setValue(AuthState.ERROR)
            );
    }

    public enum AuthState { LOADING, SUCCESS, ERROR }
}
