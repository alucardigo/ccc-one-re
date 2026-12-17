package com.cccis.framework.core.common.system;

import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public final class Guid {
    public static final String newGuid() {
        return UUID.randomUUID().toString();
    }
}
