package com.okta.webauthenticationui;

import android.content.Context;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: WebAuthenticationProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "", "launch", "Ljava/lang/Exception;", "Lkotlin/Exception;", "context", "Landroid/content/Context;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface WebAuthenticationProvider {
    Exception launch(Context context, HttpUrl url);
}
