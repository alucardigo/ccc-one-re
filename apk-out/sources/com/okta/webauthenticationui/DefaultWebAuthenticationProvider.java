package com.okta.webauthenticationui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsService;
import com.google.android.gms.common.internal.ImagesContract;
import com.okta.authfoundation.events.EventCoordinator;
import com.okta.webauthenticationui.events.CustomizeBrowserEvent;
import com.okta.webauthenticationui.events.CustomizeCustomTabsEvent;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: WebAuthenticationProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J \u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/okta/webauthenticationui/DefaultWebAuthenticationProvider;", "Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "eventCoordinator", "Lcom/okta/authfoundation/events/EventCoordinator;", "(Lcom/okta/authfoundation/events/EventCoordinator;)V", "getBrowser", "", "context", "Landroid/content/Context;", "launch", "Ljava/lang/Exception;", "Lkotlin/Exception;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "Companion", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultWebAuthenticationProvider implements WebAuthenticationProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String USER_AGENT_HEADER = "web-authentication-ui/" + Build.VERSION.SDK_INT + " com.okta.webauthenticationui/2.0.0";
    public static final String X_OKTA_USER_AGENT = "X-Okta-User-Agent-Extended";
    private final EventCoordinator eventCoordinator;

    public DefaultWebAuthenticationProvider(EventCoordinator eventCoordinator) {
        Intrinsics.checkNotNullParameter(eventCoordinator, "eventCoordinator");
        this.eventCoordinator = eventCoordinator;
    }

    /* JADX INFO: compiled from: WebAuthenticationProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/okta/webauthenticationui/DefaultWebAuthenticationProvider$Companion;", "", "()V", "USER_AGENT_HEADER", "", "getUSER_AGENT_HEADER", "()Ljava/lang/String;", "X_OKTA_USER_AGENT", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getUSER_AGENT_HEADER() {
            return DefaultWebAuthenticationProvider.USER_AGENT_HEADER;
        }
    }

    @Override // com.okta.webauthenticationui.WebAuthenticationProvider
    public Exception launch(Context context, HttpUrl url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
        this.eventCoordinator.sendEvent(new CustomizeCustomTabsEvent(context, builder));
        CustomTabsIntent customTabsIntentBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "intentBuilder.build()");
        String browser = getBrowser(context);
        if (browser != null) {
            customTabsIntentBuild.intent.setPackage(browser);
        }
        Bundle bundle = new Bundle();
        bundle.putString(X_OKTA_USER_AGENT, USER_AGENT_HEADER);
        customTabsIntentBuild.intent.putExtra("com.android.browser.headers", bundle);
        try {
            customTabsIntentBuild.launchUrl(context, Uri.parse(url.getUrl()));
            return null;
        } catch (ActivityNotFoundException e) {
            return e;
        }
    }

    private final String getBrowser(Context context) {
        CustomizeBrowserEvent customizeBrowserEvent = new CustomizeBrowserEvent(0, null, 3, null);
        this.eventCoordinator.sendEvent(customizeBrowserEvent);
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
        Intent intent = new Intent();
        intent.setAction(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, customizeBrowserEvent.getQueryIntentServicesFlags());
        Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "pm.queryIntentServices(s…queryIntentServicesFlags)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            String str = it.next().serviceInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "info.serviceInfo.packageName");
            linkedHashSet.add(str);
        }
        for (String str2 : customizeBrowserEvent.getPreferredBrowsers()) {
            if (linkedHashSet.contains(str2)) {
                return str2;
            }
        }
        return (String) CollectionsKt.firstOrNull(linkedHashSet);
    }
}
