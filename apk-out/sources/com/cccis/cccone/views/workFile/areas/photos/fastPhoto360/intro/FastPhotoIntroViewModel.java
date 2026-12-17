package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoIntroViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroViewModel;", "Landroidx/lifecycle/ViewModel;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "workFileId", "", "getWorkFileId$androidApp", "()J", "setWorkFileId$androidApp", "(J)V", "timesShown", "", "plusOneIntroShown", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoIntroViewModel extends ViewModel {
    public static final int $stable = 8;
    private int timesShown;
    private final UserSettingsService userSettingsService;
    private long workFileId;

    public FastPhotoIntroViewModel(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        this.userSettingsService = userSettingsService;
        Object setting = userSettingsService.getSetting(SettingKeys.User.times360PhotoCaptureIntroShown, 0);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        this.timesShown = ((Number) setting).intValue();
    }

    /* JADX INFO: renamed from: getWorkFileId$androidApp, reason: from getter */
    public final long getWorkFileId() {
        return this.workFileId;
    }

    public final void setWorkFileId$androidApp(long j) {
        this.workFileId = j;
    }

    public final void plusOneIntroShown() {
        int i = this.timesShown + 1;
        this.timesShown = i;
        this.userSettingsService.setSetting(SettingKeys.User.times360PhotoCaptureIntroShown, Integer.valueOf(i));
    }
}
