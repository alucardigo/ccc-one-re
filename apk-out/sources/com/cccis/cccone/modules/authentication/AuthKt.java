package com.cccis.cccone.modules.authentication;

import android.util.Base64;
import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Auth.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001¨\u0006\u0007"}, d2 = {"encodeCredentialsBasic", "", "userId", "", "sessionKey", "encodeCredentialsBearer", "accessToken", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AuthKt {
    public static final String encodeCredentialsBasic(long j, String sessionKey) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%d:%s", Arrays.copyOf(new Object[]{Long.valueOf(j), sessionKey}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Charset charsetForName = Charset.forName(Key.STRING_CHARSET_NAME);
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("Basic %s", Arrays.copyOf(new Object[]{strEncodeToString}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static final String encodeCredentialsBearer(String accessToken) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Bearer %s", Arrays.copyOf(new Object[]{accessToken}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
