package com.okta.webauthenticationui;

import com.cccis.cccone.constants.EventNames;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: RedirectInitializationResult.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/okta/webauthenticationui/RedirectInitializationResult;", "T", "", "()V", EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, "Success", "Lcom/okta/webauthenticationui/RedirectInitializationResult$Error;", "Lcom/okta/webauthenticationui/RedirectInitializationResult$Success;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class RedirectInitializationResult<T> {
    public /* synthetic */ RedirectInitializationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: RedirectInitializationResult.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0005\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/okta/webauthenticationui/RedirectInitializationResult$Success;", "T", "Lcom/okta/webauthenticationui/RedirectInitializationResult;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "flowContext", "(Lokhttp3/HttpUrl;Ljava/lang/Object;)V", "getFlowContext", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getUrl", "()Lokhttp3/HttpUrl;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Success<T> extends RedirectInitializationResult<T> {
        private final T flowContext;
        private final HttpUrl url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(HttpUrl url, T t) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.flowContext = t;
        }

        public final T getFlowContext() {
            return this.flowContext;
        }

        public final HttpUrl getUrl() {
            return this.url;
        }
    }

    private RedirectInitializationResult() {
    }

    /* JADX INFO: compiled from: RedirectInitializationResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0002\u0010\u0006R\u0015\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/okta/webauthenticationui/RedirectInitializationResult$Error;", "T", "Lcom/okta/webauthenticationui/RedirectInitializationResult;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Error<T> extends RedirectInitializationResult<T> {
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Exception exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public final Exception getException() {
            return this.exception;
        }
    }
}
