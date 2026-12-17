package com.cccis.cccone.xrfmobile.core;

import android.os.Build;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Platform.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/AndroidPlatform;", "Lcom/cccis/cccone/xrfmobile/core/Platform;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "model", "getModel", "osVersion", "getOsVersion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidPlatform implements Platform {
    private final String osVersion;
    private final String name = "Android";
    private final String model = Build.MANUFACTURER + ServerSentEventKt.SPACE + Build.MODEL;

    public AndroidPlatform() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.osVersion = RELEASE;
    }

    @Override // com.cccis.cccone.xrfmobile.core.Platform
    public String getName() {
        return this.name;
    }

    @Override // com.cccis.cccone.xrfmobile.core.Platform
    public String getModel() {
        return this.model;
    }

    @Override // com.cccis.cccone.xrfmobile.core.Platform
    public String getOsVersion() {
        return this.osVersion;
    }
}
