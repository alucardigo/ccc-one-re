package com.okta.authfoundation.client;

import com.cccis.cccone.services.sso.OktaService;
import com.okta.authfoundation.client.events.ValidateIdTokenEvent;
import com.okta.authfoundation.jwt.Jwt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: IdTokenValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/client/DefaultIdTokenValidator;", "Lcom/okta/authfoundation/client/IdTokenValidator;", "()V", "validate", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "idToken", "Lcom/okta/authfoundation/jwt/Jwt;", "parameters", "Lcom/okta/authfoundation/client/IdTokenValidator$Parameters;", "(Lcom/okta/authfoundation/client/OidcClient;Lcom/okta/authfoundation/jwt/Jwt;Lcom/okta/authfoundation/client/IdTokenValidator$Parameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultIdTokenValidator implements IdTokenValidator {

    /* JADX INFO: renamed from: com.okta.authfoundation.client.DefaultIdTokenValidator$validate$1, reason: invalid class name */
    /* JADX INFO: compiled from: IdTokenValidator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.DefaultIdTokenValidator", f = "IdTokenValidator.kt", i = {0, 0, 0, 0, 0}, l = {102}, m = "validate", n = {"oidcClient", "idToken", "parameters", "idTokenPayload", "event"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultIdTokenValidator.this.validate(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.okta.authfoundation.client.IdTokenValidator
    public Object validate(OidcClient oidcClient, Jwt jwt, IdTokenValidator.Parameters parameters, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ValidateIdTokenEvent validateIdTokenEvent;
        IdTokenValidator.Parameters parameters2;
        IdTokenValidationPayload idTokenValidationPayload;
        OidcClient oidcClient2;
        HttpUrl httpUrl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IdTokenValidationPayload idTokenValidationPayload2 = (IdTokenValidationPayload) jwt.deserializeClaims(IdTokenValidationPayload.INSTANCE.serializer());
            validateIdTokenEvent = new ValidateIdTokenEvent(600);
            oidcClient.getConfiguration().getEventCoordinator().sendEvent(validateIdTokenEvent);
            HttpUrl httpUrl2 = HttpUrl.INSTANCE.get(idTokenValidationPayload2.getIss());
            anonymousClass1.L$0 = oidcClient;
            anonymousClass1.L$1 = jwt;
            anonymousClass1.L$2 = parameters;
            anonymousClass1.L$3 = idTokenValidationPayload2;
            anonymousClass1.L$4 = validateIdTokenEvent;
            anonymousClass1.L$5 = httpUrl2;
            anonymousClass1.label = 1;
            Object objEndpointsOrNull = oidcClient.endpointsOrNull(anonymousClass1);
            if (objEndpointsOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            parameters2 = parameters;
            idTokenValidationPayload = idTokenValidationPayload2;
            obj = objEndpointsOrNull;
            oidcClient2 = oidcClient;
            httpUrl = httpUrl2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpUrl = (HttpUrl) anonymousClass1.L$5;
            ValidateIdTokenEvent validateIdTokenEvent2 = (ValidateIdTokenEvent) anonymousClass1.L$4;
            idTokenValidationPayload = (IdTokenValidationPayload) anonymousClass1.L$3;
            parameters2 = (IdTokenValidator.Parameters) anonymousClass1.L$2;
            Jwt jwt2 = (Jwt) anonymousClass1.L$1;
            oidcClient2 = (OidcClient) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            validateIdTokenEvent = validateIdTokenEvent2;
            jwt = jwt2;
        }
        OidcEndpoints oidcEndpoints = (OidcEndpoints) obj;
        if (!Intrinsics.areEqual(httpUrl, oidcEndpoints != null ? oidcEndpoints.getIssuer() : null)) {
            throw new IdTokenValidator.Error("Invalid issuer.", IdTokenValidator.Error.INVALID_ISSUER);
        }
        if (!Intrinsics.areEqual(idTokenValidationPayload.getAud(), oidcClient2.getConfiguration().getClientId())) {
            throw new IdTokenValidator.Error("Invalid audience.", IdTokenValidator.Error.INVALID_AUDIENCE);
        }
        if (!StringsKt.startsWith$default(idTokenValidationPayload.getIss(), "https://", false, 2, (Object) null)) {
            throw new IdTokenValidator.Error("Issuer must use HTTPS.", IdTokenValidator.Error.ISSUER_NOT_HTTPS);
        }
        if (!Intrinsics.areEqual(jwt.getAlgorithm(), "RS256")) {
            throw new IdTokenValidator.Error("Invalid JWT algorithm.", IdTokenValidator.Error.INVALID_JWT_ALGORITHM);
        }
        if (idTokenValidationPayload.getExp() < oidcClient2.getConfiguration().getClock().currentTimeEpochSecond()) {
            throw new IdTokenValidator.Error(OktaService.OKTA_INVALID_DATE_TIME_ERROR, IdTokenValidator.Error.EXPIRED);
        }
        if (Math.abs(((long) idTokenValidationPayload.getIat()) - oidcClient2.getConfiguration().getClock().currentTimeEpochSecond()) > validateIdTokenEvent.getIssuedAtGracePeriodInSeconds()) {
            throw new IdTokenValidator.Error("Issued at time is not within the allowed threshold of now.", IdTokenValidator.Error.ISSUED_AT_THRESHOLD_NOT_SATISFIED);
        }
        if (!Intrinsics.areEqual(idTokenValidationPayload.getNonce(), parameters2.getNonce())) {
            throw new IdTokenValidator.Error("Nonce mismatch.", IdTokenValidator.Error.NONCE_MISMATCH);
        }
        if (parameters2.getMaxAge() != null) {
            Integer authTime = idTokenValidationPayload.getAuthTime();
            if (authTime == null) {
                throw new IdTokenValidator.Error("Auth time not available.", IdTokenValidator.Error.MAX_AGE_NOT_SATISFIED);
            }
            int iat = idTokenValidationPayload.getIat() - authTime.intValue();
            if (iat < 0 || iat > parameters2.getMaxAge().intValue()) {
                throw new IdTokenValidator.Error("Max age not satisfied.", IdTokenValidator.Error.MAX_AGE_NOT_SATISFIED);
            }
        }
        String sub = idTokenValidationPayload.getSub();
        if (sub == null || StringsKt.isBlank(sub)) {
            throw new IdTokenValidator.Error("A valid sub claim is required.", IdTokenValidator.Error.INVALID_SUBJECT);
        }
        return Unit.INSTANCE;
    }
}
