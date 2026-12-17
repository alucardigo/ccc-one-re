package com.okta.authfoundation.client;

import com.cccis.cccone.constants.EventNames;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OidcClientResult.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0003J\u000b\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/okta/authfoundation/client/OidcClientResult;", "T", "", "()V", "getOrThrow", "()Ljava/lang/Object;", EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, "Success", "Lcom/okta/authfoundation/client/OidcClientResult$Error;", "Lcom/okta/authfoundation/client/OidcClientResult$Success;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class OidcClientResult<T> {
    public /* synthetic */ OidcClientResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OidcClientResult() {
    }

    /* JADX INFO: compiled from: OidcClientResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\t\nB\u0013\b\u0007\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0002\u0010\u0006R\u0015\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/okta/authfoundation/client/OidcClientResult$Error;", "T", "Lcom/okta/authfoundation/client/OidcClientResult;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "HttpResponseException", "OidcEndpointsNotAvailableException", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Error<T> extends OidcClientResult<T> {
        private final Exception exception;

        public final Exception getException() {
            return this.exception;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Exception exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        /* JADX INFO: compiled from: OidcClientResult.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/okta/authfoundation/client/OidcClientResult$Error$HttpResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "responseCode", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "errorDescription", "(ILjava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getErrorDescription", "getResponseCode", "()I", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class HttpResponseException extends Exception {
            private final String error;
            private final String errorDescription;
            private final int responseCode;

            public final int getResponseCode() {
                return this.responseCode;
            }

            public final String getError() {
                return this.error;
            }

            public final String getErrorDescription() {
                return this.errorDescription;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public HttpResponseException(int i, String str, String str2) {
                String str3;
                if (str2 != null) {
                    str3 = str2;
                } else if (str == null) {
                    str3 = "HTTP Error: status code - " + i;
                } else {
                    str3 = str;
                }
                super(str3);
                this.responseCode = i;
                this.error = str;
                this.errorDescription = str2;
            }
        }

        /* JADX INFO: compiled from: OidcClientResult.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0000¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/okta/authfoundation/client/OidcClientResult$Error$OidcEndpointsNotAvailableException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class OidcEndpointsNotAvailableException extends Exception {
            public OidcEndpointsNotAvailableException() {
                super("OIDC Endpoints not available.");
            }
        }
    }

    /* JADX INFO: compiled from: OidcClientResult.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/okta/authfoundation/client/OidcClientResult$Success;", "T", "Lcom/okta/authfoundation/client/OidcClientResult;", "result", "(Ljava/lang/Object;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Success<T> extends OidcClientResult<T> {
        private final T result;

        public final T getResult() {
            return this.result;
        }

        public Success(T t) {
            super(null);
            this.result = t;
        }
    }

    public final T getOrThrow() throws Exception {
        if (this instanceof Error) {
            throw ((Error) this).getException();
        }
        if (this instanceof Success) {
            return (T) ((Success) this).getResult();
        }
        throw new NoWhenBranchMatchedException();
    }
}
