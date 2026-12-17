package com.okta.oauth2;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.ByteString;

/* JADX INFO: compiled from: PkceGenerator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/okta/oauth2/PkceGenerator;", "", "()V", "CODE_CHALLENGE_METHOD", "", "base64Encode", "source", "", "codeChallenge", "codeVerifier", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PkceGenerator {
    public static final String CODE_CHALLENGE_METHOD = "S256";
    public static final PkceGenerator INSTANCE = new PkceGenerator();

    private PkceGenerator() {
    }

    public final String codeChallenge(String codeVerifier) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        byte[] bytes = codeVerifier.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(\"SHA-256\")");
        messageDigest.update(bytes, 0, bytes.length);
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "messageDigest.digest()");
        return base64Encode(bArrDigest);
    }

    public final String codeVerifier() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return base64Encode(bArr);
    }

    private final String base64Encode(byte[] source) {
        return StringsKt.trimEnd(ByteString.Companion.of$default(ByteString.INSTANCE, source, 0, 0, 3, null).base64Url(), '=');
    }
}
