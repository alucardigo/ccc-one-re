package com.okta.authfoundation.client.internal;

import android.os.Build;
import io.ktor.sse.ServerSentEventKt;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkVersionsRegistry.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005J\r\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/okta/authfoundation/client/internal/SdkVersionsRegistry;", "", "()V", "sdkVersions", "", "", "<set-?>", "userAgent", "getUserAgent$auth_foundation_release", "()Ljava/lang/String;", "regenerateUserAgent", "", "register", "sdkVersion", "reset", "reset$auth_foundation_release", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SdkVersionsRegistry {
    public static final SdkVersionsRegistry INSTANCE;
    private static final Set<String> sdkVersions;
    private static volatile String userAgent;

    private SdkVersionsRegistry() {
    }

    static {
        SdkVersionsRegistry sdkVersionsRegistry = new SdkVersionsRegistry();
        INSTANCE = sdkVersionsRegistry;
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(mutableSetOf<String>())");
        sdkVersions = setSynchronizedSet;
        userAgent = "";
        sdkVersionsRegistry.reset$auth_foundation_release();
    }

    public final String getUserAgent$auth_foundation_release() {
        return userAgent;
    }

    public final void register(String sdkVersion) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        if (sdkVersions.add(sdkVersion)) {
            regenerateUserAgent();
        }
    }

    private final void regenerateUserAgent() {
        userAgent = CollectionsKt.joinToString$default(CollectionsKt.sorted(sdkVersions), ServerSentEventKt.SPACE, null, null, 0, null, null, 62, null) + " Android/" + Build.VERSION.SDK_INT;
    }

    public final void reset$auth_foundation_release() {
        Set<String> set = sdkVersions;
        set.clear();
        set.add(_InternalVersionKt.SDK_VERSION);
        regenerateUserAgent();
    }
}
