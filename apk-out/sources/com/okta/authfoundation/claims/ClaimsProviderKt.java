package com.okta.authfoundation.claims;

import androidx.autofill.HintConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: ClaimsProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b%\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\n\u0010\b\"\u001d\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\b\"\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\b\"\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\b\"\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\b\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\b\"\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u0016*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\u0018\"\u0017\u0010!\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\b\"\u0017\u0010#\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\b\"\u0017\u0010%\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b&\u0010\b\"\u0017\u0010'\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010\b\"\u0017\u0010)\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\b\"\u0017\u0010+\u001a\u0004\u0018\u00010\u0016*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b,\u0010\u0018\"\u0017\u0010-\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b.\u0010\b\"\u0017\u0010/\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b0\u0010\b\"\u0017\u00101\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b2\u0010\b\"\u0017\u00103\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b4\u0010\b\"\u0017\u00105\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b6\u0010\b\"\u0017\u00107\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b8\u0010\b\"\u0017\u00109\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b:\u0010\b¨\u0006;"}, d2 = {AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "Lcom/okta/authfoundation/claims/ClaimsProvider;", "getActive", "(Lcom/okta/authfoundation/claims/ClaimsProvider;)Ljava/lang/Boolean;", "audience", "", "getAudience", "(Lcom/okta/authfoundation/claims/ClaimsProvider;)Ljava/lang/String;", "authContextClassReference", "getAuthContextClassReference", "authMethodsReference", "", "getAuthMethodsReference", "(Lcom/okta/authfoundation/claims/ClaimsProvider;)Ljava/util/List;", "clientId", "getClientId", "deviceId", "getDeviceId", "email", "getEmail", "expirationTime", "", "getExpirationTime", "(Lcom/okta/authfoundation/claims/ClaimsProvider;)Ljava/lang/Integer;", "familyName", "getFamilyName", HintConstants.AUTOFILL_HINT_GENDER, "getGender", "givenName", "getGivenName", "issuedAt", "getIssuedAt", "issuer", "getIssuer", "jwtId", "getJwtId", "middleName", "getMiddleName", "name", "getName", "nickname", "getNickname", "notBefore", "getNotBefore", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "preferredUsername", "getPreferredUsername", "scope", "getScope", "subject", "getSubject", "tokenType", "getTokenType", "userId", "getUserId", HintConstants.AUTOFILL_HINT_USERNAME, "getUsername", "auth-foundation_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ClaimsProviderKt {
    public static final String getSubject(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("sub", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getName(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("name", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getGivenName(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("given_name", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getFamilyName(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("family_name", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getMiddleName(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("middle_name", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getNickname(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("nickname", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getPreferredUsername(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("preferred_username", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getEmail(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("email", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getPhoneNumber(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("phone_number", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getGender(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim(HintConstants.AUTOFILL_HINT_GENDER, BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final Boolean getActive(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (Boolean) claimsProvider.deserializeClaim(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE));
    }

    public static final String getAudience(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("aud", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getClientId(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("client_id", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getDeviceId(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("device_id", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final Integer getExpirationTime(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (Integer) claimsProvider.deserializeClaim("exp", BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE));
    }

    public static final Integer getIssuedAt(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (Integer) claimsProvider.deserializeClaim("iat", BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE));
    }

    public static final String getIssuer(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("iss", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getJwtId(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("jti", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final Integer getNotBefore(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (Integer) claimsProvider.deserializeClaim("nbf", BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE));
    }

    public static final String getScope(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("scope", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getTokenType(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("token_type", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getUserId(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("uid", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final String getUsername(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim(HintConstants.AUTOFILL_HINT_USERNAME, BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }

    public static final List<String> getAuthMethodsReference(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (List) claimsProvider.deserializeClaim("amr", BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE)));
    }

    public static final String getAuthContextClassReference(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "<this>");
        return (String) claimsProvider.deserializeClaim("acr", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }
}
