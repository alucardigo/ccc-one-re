package com.okta.authfoundation.client;

import com.okta.authfoundation.jwt.Jwt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.ByteString;

/* JADX INFO: compiled from: DeviceSecretValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/client/DefaultDeviceSecretValidator;", "Lcom/okta/authfoundation/client/DeviceSecretValidator;", "()V", "validate", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "deviceSecret", "", "idToken", "Lcom/okta/authfoundation/jwt/Jwt;", "(Lcom/okta/authfoundation/client/OidcClient;Ljava/lang/String;Lcom/okta/authfoundation/jwt/Jwt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultDeviceSecretValidator implements DeviceSecretValidator {
    @Override // com.okta.authfoundation.client.DeviceSecretValidator
    public Object validate(OidcClient oidcClient, String str, Jwt jwt, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(jwt.getAlgorithm(), "RS256")) {
            throw new DeviceSecretValidator.Error("Unsupported algorithm");
        }
        String dsHash = ((IdTokenDsHash) jwt.deserializeClaims(IdTokenDsHash.INSTANCE.serializer())).getDsHash();
        if (dsHash == null) {
            return Unit.INSTANCE;
        }
        ByteString.Companion companion = ByteString.INSTANCE;
        byte[] bytes = str.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        ByteString byteStringSha256 = ByteString.Companion.of$default(companion, bytes, 0, 0, 3, null).sha256();
        if (!Intrinsics.areEqual(StringsKt.trimEnd(byteStringSha256.substring(0, byteStringSha256.size() / 2).base64Url(), '='), dsHash)) {
            throw new DeviceSecretValidator.Error("ID Token ds_hash didn't match the device secret.");
        }
        return Unit.INSTANCE;
    }
}
