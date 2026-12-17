package com.cccis.framework.core.android.configuration;

import com.cccis.framework.core.common.caching.ISecureFileSystemCache;

/* JADX INFO: loaded from: classes7.dex */
public class UserSettingsServiceImpl extends ApplicationSettingsServiceImpl implements UserSettingsService {
    private static final String KEY = "userSettings";
    private long userID;

    public UserSettingsServiceImpl(long j, ISecureFileSystemCache iSecureFileSystemCache) {
        super(iSecureFileSystemCache);
        this.userID = j;
    }

    @Override // com.cccis.framework.core.android.configuration.UserSettingsService
    public void updateUserID(long j) {
        if (this.userID != j) {
            this.userID = j;
            reloadSettings();
        }
    }

    @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsServiceImpl
    protected String getPersistenceKey() {
        return String.format("%d_%s", Long.valueOf(this.userID), KEY);
    }
}
