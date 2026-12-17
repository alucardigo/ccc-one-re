package com.okta.webauthenticationui.events;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomizeBrowserEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB!\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/okta/webauthenticationui/events/CustomizeBrowserEvent;", "", "queryIntentServicesFlags", "", "preferredBrowsers", "", "", "(ILjava/util/List;)V", "getPreferredBrowsers", "()Ljava/util/List;", "getQueryIntentServicesFlags", "()I", "setQueryIntentServicesFlags", "(I)V", "Companion", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CustomizeBrowserEvent {

    @Deprecated
    private static final String CHROME_BETA = "com.android.chrome.beta";

    @Deprecated
    private static final String CHROME_STABLE = "com.android.chrome";

    @Deprecated
    private static final String CHROME_SYSTEM = "com.google.android.apps.chrome";
    private static final Companion Companion = new Companion(null);
    private final List<String> preferredBrowsers;
    private int queryIntentServicesFlags;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomizeBrowserEvent() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public CustomizeBrowserEvent(int i, List<String> preferredBrowsers) {
        Intrinsics.checkNotNullParameter(preferredBrowsers, "preferredBrowsers");
        this.queryIntentServicesFlags = i;
        this.preferredBrowsers = preferredBrowsers;
    }

    public final int getQueryIntentServicesFlags() {
        return this.queryIntentServicesFlags;
    }

    public final void setQueryIntentServicesFlags(int i) {
        this.queryIntentServicesFlags = i;
    }

    public /* synthetic */ CustomizeBrowserEvent(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? CollectionsKt.mutableListOf(CHROME_STABLE, CHROME_SYSTEM, CHROME_BETA) : list);
    }

    public final List<String> getPreferredBrowsers() {
        return this.preferredBrowsers;
    }

    /* JADX INFO: compiled from: CustomizeBrowserEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/okta/webauthenticationui/events/CustomizeBrowserEvent$Companion;", "", "()V", "CHROME_BETA", "", "CHROME_STABLE", "CHROME_SYSTEM", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
