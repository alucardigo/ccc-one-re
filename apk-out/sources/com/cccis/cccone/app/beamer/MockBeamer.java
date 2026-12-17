package com.cccis.cccone.app.beamer;

import com.cccis.cccone.services.beamer.BeamerFeedResponse;
import com.cccis.cccone.services.beamer.IBeamerFeedService;
import com.cccis.framework.core.android.configuration.SettingsChangedListener;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0002\u0007\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/beamer/MockBeamer;", "", "<init>", "()V", "FEED_URL", "", "svc", "com/cccis/cccone/app/beamer/MockBeamer$svc$1", "Lcom/cccis/cccone/app/beamer/MockBeamer$svc$1;", "mockSettingService", "com/cccis/cccone/app/beamer/MockBeamer$mockSettingService$1", "Lcom/cccis/cccone/app/beamer/MockBeamer$mockSettingService$1;", "networkConnectivitySvc", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getMockVM", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockBeamer {
    public static final String FEED_URL = "https://app.getbeamer.com/news?app_id=alaBsILi38024&language=en&api=true&filterByUrl=false";
    public static final MockBeamer INSTANCE = new MockBeamer();
    private static final MockBeamer$svc$1 svc = new IBeamerFeedService() { // from class: com.cccis.cccone.app.beamer.MockBeamer$svc$1
        @Override // com.cccis.cccone.services.beamer.IBeamerFeedService
        public Object getNotificationsFeed(Continuation<? super BeamerFeedResponse> continuation) {
            return new BeamerFeedResponse(1, MockBeamer.FEED_URL);
        }
    };
    private static final MockBeamer$mockSettingService$1 mockSettingService = new UserSettingsService() { // from class: com.cccis.cccone.app.beamer.MockBeamer$mockSettingService$1
        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public void addSettingsChangedListener(SettingsChangedListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public <T> Void getSetting(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public void initialize() {
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public void reloadSettings() {
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public void removeSetting(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public void removeSettingsChangedListener(SettingsChangedListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public void saveSettings() {
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public <T> void setSetting(String key, T value) {
            Intrinsics.checkNotNullParameter(key, "key");
        }

        @Override // com.cccis.framework.core.android.configuration.UserSettingsService
        public void updateUserID(long userID) {
        }

        @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsService
        public <T> Void getSetting(String key, T defaultValue) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            throw new NotImplementedError("An operation is not implemented: Not implemented");
        }
    };
    private static final NetworkConnectivityService networkConnectivitySvc = new NetworkConnectivityService() { // from class: com.cccis.cccone.app.beamer.MockBeamer$$ExternalSyntheticLambda0
        @Override // com.cccis.framework.core.android.net.NetworkConnectivityService
        public final boolean isDeviceOnline() {
            return MockBeamer.networkConnectivitySvc$lambda$0();
        }
    };
    public static final int $stable = 8;

    static final boolean networkConnectivitySvc$lambda$0() {
        return true;
    }

    private MockBeamer() {
    }

    public final BeamerFeedViewModel getMockVM() {
        return new BeamerFeedViewModel(svc, mockSettingService, networkConnectivitySvc);
    }
}
