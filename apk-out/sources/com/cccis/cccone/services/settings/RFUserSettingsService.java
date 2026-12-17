package com.cccis.cccone.services.settings;

import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFUserSettingsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \r2\u00020\u00012\u00020\u0002:\u0001\rB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/settings/RFUserSettingsService;", "Lcom/cccis/cccone/services/settings/RFApplicationSettingsService;", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "userID", "", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "<init>", "(JLcom/cccis/framework/core/common/caching/SecureFileSystemCache;)V", "getPersistenceKey", "", "updateUserID", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RFUserSettingsService extends RFApplicationSettingsService implements UserSettingsService {
    private static final String KEY = "userSettings";
    private long userID;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFUserSettingsService(long j, SecureFileSystemCache<?> fileSystemCache) {
        super(fileSystemCache);
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        this.userID = j;
    }

    @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsServiceImpl
    protected String getPersistenceKey() {
        return this.userID + "_userSettings";
    }

    @Override // com.cccis.framework.core.android.configuration.UserSettingsService
    public void updateUserID(long userID) {
        if (this.userID != userID) {
            this.userID = userID;
            reloadSettings();
        }
    }
}
