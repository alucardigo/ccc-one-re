package com.okta.authfoundation.client;

import com.cccis.cccone.constants.EventNames;
import com.okta.authfoundation.jwt.Jwt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdTokenValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0002\u000b\fJ)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/okta/authfoundation/client/IdTokenValidator;", "", "validate", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "idToken", "Lcom/okta/authfoundation/jwt/Jwt;", "parameters", "Lcom/okta/authfoundation/client/IdTokenValidator$Parameters;", "(Lcom/okta/authfoundation/client/OidcClient;Lcom/okta/authfoundation/jwt/Jwt;Lcom/okta/authfoundation/client/IdTokenValidator$Parameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, "Parameters", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface IdTokenValidator {
    Object validate(OidcClient oidcClient, Jwt jwt, Parameters parameters, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: IdTokenValidator.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \t2\u00060\u0001j\u0002`\u0002:\u0001\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/okta/authfoundation/client/IdTokenValidator$Error;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "message", "", "identifier", "(Ljava/lang/String;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Error extends IllegalStateException {
        public static final String EXPIRED = "expired";
        public static final String INVALID_AUDIENCE = "invalid_audience";
        public static final String INVALID_ISSUER = "invalid_issuer";
        public static final String INVALID_JWT_ALGORITHM = "invalid_jwt_algorithm";
        public static final String INVALID_JWT_SIGNATURE = "invalid_jwt_signature";
        public static final String INVALID_SUBJECT = "invalid_subject";
        public static final String ISSUED_AT_THRESHOLD_NOT_SATISFIED = "issued_at_threshold_not_satisfied";
        public static final String ISSUER_NOT_HTTPS = "issuer_not_https";
        public static final String MAX_AGE_NOT_SATISFIED = "max_age_not_satisfied";
        public static final String NONCE_MISMATCH = "nonce_mismatch";
        private final String identifier;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Error(String message) {
            this(message, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ Error(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2);
        }

        public final String getIdentifier() {
            return this.identifier;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message, String identifier) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            this.identifier = identifier;
        }
    }

    /* JADX INFO: compiled from: IdTokenValidator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/client/IdTokenValidator$Parameters;", "", "nonce", "", "maxAge", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getMaxAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNonce", "()Ljava/lang/String;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Parameters {
        private final Integer maxAge;
        private final String nonce;

        public Parameters(String str, Integer num) {
            this.nonce = str;
            this.maxAge = num;
        }

        public final String getNonce() {
            return this.nonce;
        }

        public final Integer getMaxAge() {
            return this.maxAge;
        }
    }
}
