package com.cccis.cccone.services.feedback;

import com.cccis.framework.core.android.configuration.UserSettingsService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDateTime;

/* JADX INFO: compiled from: AppReviewService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/feedback/AppReviewService;", "Lcom/cccis/cccone/services/feedback/IAppReviewService;", "settings", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "getSettings", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getNextAppReviewDate", "Lorg/threeten/bp/LocalDateTime;", "setNextAppReviewDate", "", "daysFromToday", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppReviewService implements IAppReviewService {
    public static final int $stable = 8;
    private final UserSettingsService settings;

    public AppReviewService(UserSettingsService settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.settings = settings;
    }

    public final UserSettingsService getSettings() {
        return this.settings;
    }

    @Override // com.cccis.cccone.services.feedback.IAppReviewService
    public LocalDateTime getNextAppReviewDate() {
        return (LocalDateTime) this.settings.getSetting("AppReviewDate.userSettingKey");
    }

    @Override // com.cccis.cccone.services.feedback.IAppReviewService
    public void setNextAppReviewDate(long daysFromToday) {
        this.settings.setSetting("AppReviewDate.userSettingKey", LocalDateTime.now().plusDays(daysFromToday));
    }
}
