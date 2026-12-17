package com.okta.authfoundation.jwt;

import com.okta.authfoundation.claims.ClaimsProvider;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.RSAPublicKeySpec;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.DeserializationStrategy;
import okio.ByteString;

/* JADX INFO: compiled from: Jwt.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001J,\u0010\u0012\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0096\u0001¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0096\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\u0019\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/okta/authfoundation/jwt/Jwt;", "Lcom/okta/authfoundation/claims/ClaimsProvider;", "algorithm", "", "keyId", "claimsProvider", "signature", "rawValue", "computeDispatcher", "Lkotlin/coroutines/CoroutineContext;", "(Ljava/lang/String;Ljava/lang/String;Lcom/okta/authfoundation/claims/ClaimsProvider;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/CoroutineContext;)V", "getAlgorithm", "()Ljava/lang/String;", "getKeyId", "getRawValue", "getSignature", "availableClaims", "", "deserializeClaim", "T", "claim", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "(Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "deserializeClaims", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "equals", "", "other", "", "hasValidSignature", "jwks", "Lcom/okta/authfoundation/jwt/Jwks;", "(Lcom/okta/authfoundation/jwt/Jwks;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hashCode", "", "toString", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Jwt implements ClaimsProvider {
    private final /* synthetic */ ClaimsProvider $$delegate_0;
    private final String algorithm;
    private final CoroutineContext computeDispatcher;
    private final String keyId;
    private final String rawValue;
    private final String signature;

    @Override // com.okta.authfoundation.claims.ClaimsProvider
    public Set<String> availableClaims() {
        return this.$$delegate_0.availableClaims();
    }

    @Override // com.okta.authfoundation.claims.ClaimsProvider
    public <T> T deserializeClaim(String claim, DeserializationStrategy<T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(claim, "claim");
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        return (T) this.$$delegate_0.deserializeClaim(claim, deserializationStrategy);
    }

    @Override // com.okta.authfoundation.claims.ClaimsProvider
    public <T> T deserializeClaims(DeserializationStrategy<T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        return (T) this.$$delegate_0.deserializeClaims(deserializationStrategy);
    }

    public Jwt(String algorithm, String keyId, ClaimsProvider claimsProvider, String signature, String rawValue, CoroutineContext computeDispatcher) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(claimsProvider, "claimsProvider");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        Intrinsics.checkNotNullParameter(computeDispatcher, "computeDispatcher");
        this.algorithm = algorithm;
        this.keyId = keyId;
        this.signature = signature;
        this.rawValue = rawValue;
        this.computeDispatcher = computeDispatcher;
        this.$$delegate_0 = claimsProvider;
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public boolean equals(Object other) {
        if (other instanceof Jwt) {
            return Intrinsics.areEqual(((Jwt) other).rawValue, this.rawValue);
        }
        return super.equals(other);
    }

    public int hashCode() {
        return this.rawValue.hashCode();
    }

    public String toString() {
        return this.rawValue;
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.jwt.Jwt$hasValidSignature$2, reason: invalid class name */
    /* JADX INFO: compiled from: Jwt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.jwt.Jwt$hasValidSignature$2", f = "Jwt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Jwks $jwks;
        int label;
        final /* synthetic */ Jwt this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Jwks jwks, Jwt jwt, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$jwks = jwks;
            this.this$0 = jwt;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$jwks, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            ByteString byteStringDecodeBase64;
            byte[] byteArray;
            ByteString byteStringDecodeBase65;
            byte[] byteArray2;
            byte[] byteArray3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Jwks.Key> keys$auth_foundation_release = this.$jwks.getKeys$auth_foundation_release();
            Jwt jwt = this.this$0;
            Iterator<T> it = keys$auth_foundation_release.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Jwks.Key) next).getKeyId(), jwt.getKeyId()));
            Jwks.Key key = (Jwks.Key) next;
            if (key != null && Intrinsics.areEqual(key.getUse(), "sig") && Intrinsics.areEqual(key.getKeyType(), "RSA") && Intrinsics.areEqual(key.getAlgorithm(), "RS256")) {
                String modulus = key.getModulus();
                if (modulus == null || (byteStringDecodeBase64 = ByteString.INSTANCE.decodeBase64(modulus)) == null || (byteArray = byteStringDecodeBase64.toByteArray()) == null) {
                    return Boxing.boxBoolean(false);
                }
                BigInteger bigInteger = new BigInteger(1, byteArray);
                String exponent = key.getExponent();
                if (exponent == null || (byteStringDecodeBase65 = ByteString.INSTANCE.decodeBase64(exponent)) == null || (byteArray2 = byteStringDecodeBase65.toByteArray()) == null) {
                    return Boxing.boxBoolean(false);
                }
                BigInteger bigInteger2 = new BigInteger(1, byteArray2);
                byte[] bytes = StringsKt.substringBeforeLast$default(this.this$0.getRawValue(), '.', (String) null, 2, (Object) null).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(bigInteger, bigInteger2));
                    Signature signature = Signature.getInstance("SHA256withRSA");
                    signature.initVerify(publicKeyGeneratePublic);
                    signature.update(bytes);
                    ByteString byteStringDecodeBase66 = ByteString.INSTANCE.decodeBase64(this.this$0.getSignature());
                    if (byteStringDecodeBase66 != null && (byteArray3 = byteStringDecodeBase66.toByteArray()) != null) {
                        return Boxing.boxBoolean(signature.verify(byteArray3));
                    }
                    return Boxing.boxBoolean(false);
                } catch (Exception unused) {
                    return Boxing.boxBoolean(false);
                }
            }
            return Boxing.boxBoolean(false);
        }
    }

    public final Object hasValidSignature(Jwks jwks, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(this.computeDispatcher, new AnonymousClass2(jwks, this, null), continuation);
    }
}
