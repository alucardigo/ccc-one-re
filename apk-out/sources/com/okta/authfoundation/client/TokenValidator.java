package com.okta.authfoundation.client;

import com.okta.authfoundation.credential.Token;
import com.okta.authfoundation.jwt.Jwks;
import com.okta.authfoundation.jwt.JwtParser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\u0011\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/okta/authfoundation/client/TokenValidator;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "token", "Lcom/okta/authfoundation/credential/Token;", "nonce", "", "maxAge", "", "jwksResult", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/jwt/Jwks;", "(Lcom/okta/authfoundation/client/OidcClient;Lcom/okta/authfoundation/credential/Token;Ljava/lang/String;Ljava/lang/Integer;Lcom/okta/authfoundation/client/OidcClientResult;)V", "Ljava/lang/Integer;", "parser", "Lcom/okta/authfoundation/jwt/JwtParser;", "validate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TokenValidator {
    private final OidcClientResult<Jwks> jwksResult;
    private final Integer maxAge;
    private final String nonce;
    private final OidcClient oidcClient;
    private final JwtParser parser;
    private final Token token;

    /* JADX INFO: renamed from: com.okta.authfoundation.client.TokenValidator$validate$1, reason: invalid class name */
    /* JADX INFO: compiled from: TokenValidator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.TokenValidator", f = "TokenValidator.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {33, 35, 47, 57, 64}, m = "validate", n = {"this", "this", "idToken", "this", "idToken", "this", "idToken"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TokenValidator.this.validate(this);
        }
    }

    public TokenValidator(OidcClient oidcClient, Token token, String str, Integer num, OidcClientResult<Jwks> oidcClientResult) {
        Intrinsics.checkNotNullParameter(oidcClient, "oidcClient");
        Intrinsics.checkNotNullParameter(token, "token");
        this.oidcClient = oidcClient;
        this.token = token;
        this.nonce = str;
        this.maxAge = num;
        this.jwksResult = oidcClientResult;
        this.parser = new JwtParser(oidcClient.getConfiguration().getJson(), oidcClient.getConfiguration().getComputeDispatcher());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[PHI: r2 r11
  0x00ef: PHI (r2v9 com.okta.authfoundation.client.TokenValidator) = 
  (r2v8 com.okta.authfoundation.client.TokenValidator)
  (r2v8 com.okta.authfoundation.client.TokenValidator)
  (r2v10 com.okta.authfoundation.client.TokenValidator)
 binds: [B:32:0x00b5, B:44:0x00e5, B:39:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r11v5 com.okta.authfoundation.jwt.Jwt) = 
  (r11v3 com.okta.authfoundation.jwt.Jwt)
  (r11v3 com.okta.authfoundation.jwt.Jwt)
  (r11v6 com.okta.authfoundation.jwt.Jwt)
 binds: [B:32:0x00b5, B:44:0x00e5, B:39:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x010e A[PHI: r2 r11
  0x010e: PHI (r2v11 com.okta.authfoundation.client.TokenValidator) = (r2v9 com.okta.authfoundation.client.TokenValidator), (r2v18 com.okta.authfoundation.client.TokenValidator) binds: [B:49:0x010b, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x010e: PHI (r11v8 com.okta.authfoundation.jwt.Jwt) = (r11v5 com.okta.authfoundation.jwt.Jwt), (r11v18 com.okta.authfoundation.jwt.Jwt) binds: [B:49:0x010b, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cd, code lost:
    
        if (r12 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012d, code lost:
    
        if (r4.validate(r2, r12, r11, r0) == r1) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object validate(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okta.authfoundation.client.TokenValidator.validate(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
