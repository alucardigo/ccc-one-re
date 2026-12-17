package com.okta.webauthenticationui.events;

import android.content.Context;
import androidx.browser.customtabs.CustomTabsIntent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomizeCustomTabsEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/okta/webauthenticationui/events/CustomizeCustomTabsEvent;", "", "context", "Landroid/content/Context;", "intentBuilder", "Landroidx/browser/customtabs/CustomTabsIntent$Builder;", "(Landroid/content/Context;Landroidx/browser/customtabs/CustomTabsIntent$Builder;)V", "getContext", "()Landroid/content/Context;", "getIntentBuilder", "()Landroidx/browser/customtabs/CustomTabsIntent$Builder;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CustomizeCustomTabsEvent {
    private final Context context;
    private final CustomTabsIntent.Builder intentBuilder;

    public CustomizeCustomTabsEvent(Context context, CustomTabsIntent.Builder intentBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentBuilder, "intentBuilder");
        this.context = context;
        this.intentBuilder = intentBuilder;
    }

    public final Context getContext() {
        return this.context;
    }

    public final CustomTabsIntent.Builder getIntentBuilder() {
        return this.intentBuilder;
    }
}
