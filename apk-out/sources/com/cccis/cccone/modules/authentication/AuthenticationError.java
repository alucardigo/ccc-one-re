package com.cccis.cccone.modules.authentication;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: AuthenticationError.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002:\f\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0014\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tJ\n\u0010\n\u001a\u00020\u0004H\u0096\u0080\u0004\u0082\u0001\f\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "innerError", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "EmptyUsername", "EmptyPassword", "Idm", "Oam", "Generic401", "Generic", "PasswordResetOrExpired", "SSOError", "InvalidRFUserError", "InvalidRoleError", "FeatureCodeMissingError", "UserAccountInactiveError", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$EmptyPassword;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$EmptyUsername;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$FeatureCodeMissingError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$Generic;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$Generic401;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$Idm;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$InvalidRFUserError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$InvalidRoleError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$Oam;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$PasswordResetOrExpired;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$SSOError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError$UserAccountInactiveError;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AuthenticationError extends Exception {
    public static final int $stable = 8;

    public /* synthetic */ AuthenticationError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    public /* synthetic */ AuthenticationError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private AuthenticationError(String str) {
        super(str);
    }

    private AuthenticationError(String str, Throwable th) {
        this(str, (DefaultConstructorMarker) null);
        if (th != null) {
            initCause(th);
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$EmptyUsername;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmptyUsername extends AuthenticationError {
        public static final int $stable = 8;

        public EmptyUsername() {
            super("Missing username", (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$EmptyPassword;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmptyPassword extends AuthenticationError {
        public static final int $stable = 8;

        public EmptyPassword() {
            super("Missing password", (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$Idm;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getCode", "getLocalizedMessage", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idm extends AuthenticationError {
        public static final int $stable = 8;
        private final String code;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Idm(String errorMessage, String code) {
            super(errorMessage, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(code, "code");
            this.errorMessage = errorMessage;
            this.code = code;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Override // java.lang.Throwable
        public String getLocalizedMessage() {
            return super.getLocalizedMessage() + ", IdmCode: " + this.code;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$Oam;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getCode", "getLocalizedMessage", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Oam extends AuthenticationError {
        public static final int $stable = 8;
        private final String code;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oam(String errorMessage, String code) {
            super(errorMessage, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(code, "code");
            this.errorMessage = errorMessage;
            this.code = code;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Override // java.lang.Throwable
        public String getLocalizedMessage() {
            return super.getLocalizedMessage() + ", OamCode: " + this.code;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$Generic401;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Generic401 extends AuthenticationError {
        public static final int $stable = 8;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Generic401(String errorMessage) {
            super(errorMessage, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$Generic;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Generic extends AuthenticationError {
        public static final int $stable = 8;
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Generic(Throwable error) {
            super("Generic Error", error, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final Throwable getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$PasswordResetOrExpired;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PasswordResetOrExpired extends AuthenticationError {
        public static final int $stable = 8;

        public PasswordResetOrExpired() {
            super("The password has been reset or is expired", (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$SSOError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "innerError", "Lcom/cccis/cccone/services/sso/SSOError;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/services/sso/SSOError;)V", "getErrorMessage", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SSOError extends AuthenticationError {
        public static final int $stable = 8;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SSOError(String errorMessage, com.cccis.cccone.services.sso.SSOError sSOError) {
            super(errorMessage, sSOError, null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public /* synthetic */ SSOError(String str, com.cccis.cccone.services.sso.SSOError sSOError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : sSOError);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$InvalidRFUserError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidRFUserError extends AuthenticationError {
        public static final int $stable = 8;

        public InvalidRFUserError() {
            super("An invalid RF user was used to authenticate", (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$InvalidRoleError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidRoleError extends AuthenticationError {
        public static final int $stable = 8;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidRoleError(String errorMessage) {
            super(errorMessage, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$FeatureCodeMissingError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FeatureCodeMissingError extends AuthenticationError {
        public static final int $stable = 8;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeatureCodeMissingError(String errorMessage) {
            super(errorMessage, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* JADX INFO: compiled from: AuthenticationError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationError$UserAccountInactiveError;", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserAccountInactiveError extends AuthenticationError {
        public static final int $stable = 8;
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserAccountInactiveError(String errorMessage) {
            super(errorMessage, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (this instanceof EmptyUsername) {
            return "Username is required.";
        }
        if (this instanceof EmptyPassword) {
            return "Password is required.";
        }
        if (this instanceof Generic) {
            String localizedMessage = ((Generic) this).getError().getLocalizedMessage();
            if (localizedMessage != null) {
                return localizedMessage;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (this instanceof Generic401) {
            return ((Generic401) this).getErrorMessage();
        }
        if (this instanceof Idm) {
            return ((Idm) this).getErrorMessage();
        }
        if (this instanceof Oam) {
            return ((Oam) this).getErrorMessage();
        }
        if (this instanceof PasswordResetOrExpired) {
            return "Password is expired or needs to be reset.";
        }
        if (this instanceof SSOError) {
            return ((SSOError) this).getErrorMessage();
        }
        if (this instanceof InvalidRFUserError) {
            return "Login not configured to use this app";
        }
        if (this instanceof InvalidRoleError) {
            return ((InvalidRoleError) this).getErrorMessage();
        }
        if (this instanceof FeatureCodeMissingError) {
            return ((FeatureCodeMissingError) this).getErrorMessage();
        }
        if (this instanceof UserAccountInactiveError) {
            return ((UserAccountInactiveError) this).getErrorMessage();
        }
        throw new NoWhenBranchMatchedException();
    }
}
