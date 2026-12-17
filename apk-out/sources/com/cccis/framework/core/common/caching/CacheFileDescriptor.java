package com.cccis.framework.core.common.caching;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public final class CacheFileDescriptor {
    private final Date createDateTime = new Date();
    private final String key;

    public CacheFileDescriptor(String str) {
        this.key = str;
    }

    public String getKey() {
        return this.key;
    }

    public Date getCreateDateTime() {
        return this.createDateTime;
    }
}
