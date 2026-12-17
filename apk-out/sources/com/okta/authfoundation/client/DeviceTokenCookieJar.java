package com.okta.authfoundation.client;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: DeviceTokenCookieJar.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/okta/authfoundation/client/DeviceTokenCookieJar;", "Lokhttp3/CookieJar;", "oidcClock", "Lcom/okta/authfoundation/client/OidcClock;", "(Lcom/okta/authfoundation/client/OidcClock;)V", "deviceTokenCookieBuilder", "Lokhttp3/Cookie$Builder;", "savedCookiesCache", "", "", "", "Lokhttp3/Cookie;", "loadForRequest", ImagesContract.URL, "Lokhttp3/HttpUrl;", "saveFromResponse", "", "cookies", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceTokenCookieJar implements CookieJar {
    private final Cookie.Builder deviceTokenCookieBuilder;
    private final OidcClock oidcClock;
    private final Map<String, List<Cookie>> savedCookiesCache;

    public DeviceTokenCookieJar(OidcClock oidcClock) {
        Intrinsics.checkNotNullParameter(oidcClock, "oidcClock");
        this.oidcClock = oidcClock;
        this.savedCookiesCache = new LinkedHashMap();
        this.deviceTokenCookieBuilder = new Cookie.Builder().name("DT").value(DeviceTokenProvider.INSTANCE.getDeviceToken$auth_foundation_release()).secure();
    }

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl url) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(url, "url");
        Cookie cookieBuild = this.deviceTokenCookieBuilder.domain(url.host()).build();
        List<Cookie> list = this.savedCookiesCache.get(url.host());
        if (list == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                long jExpiresAt = ((Cookie) obj).expiresAt();
                Duration.Companion companion = Duration.INSTANCE;
                if (jExpiresAt > Duration.m13422getInWholeMillisecondsimpl(DurationKt.toDuration(this.oidcClock.currentTimeEpochSecond(), DurationUnit.SECONDS))) {
                    arrayList.add(obj);
                }
            }
            arrayListEmptyList = arrayList;
        }
        return CollectionsKt.plus((Collection) arrayListEmptyList, (Iterable) CollectionsKt.listOf(cookieBuild));
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        this.savedCookiesCache.put(url.host(), cookies);
    }
}
