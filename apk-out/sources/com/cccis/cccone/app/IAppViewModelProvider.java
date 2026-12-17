package com.cccis.cccone.app;

/* JADX INFO: loaded from: classes6.dex */
public interface IAppViewModelProvider {
    void addAppViewModelChangedListener(OnAppViewModelChangedListener onAppViewModelChangedListener);

    AppViewModel getAppViewModel();

    void removeAppViewModelChangedListener(OnAppViewModelChangedListener onAppViewModelChangedListener);

    void setAppViewModel(AppViewModel appViewModel);
}
