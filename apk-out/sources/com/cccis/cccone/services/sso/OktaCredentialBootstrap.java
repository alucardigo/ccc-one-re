package com.cccis.cccone.services.sso;

import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.credential.Credential;
import com.okta.authfoundation.credential.CredentialDataSource;
import com.okta.authfoundation.util.CoalescingOrchestrator;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OktaCredentialBootstrap.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0018\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/services/sso/OktaCredentialBootstrap;", "", "<init>", "()V", "CREDENTIAL_NAME_TAG_KEY", "", "DEFAULT_CREDENTIAL_NAME_TAG_VALUE", "privateCredentialDataSource", "Lcom/okta/authfoundation/credential/CredentialDataSource;", "credentialCoalescingOrchestrator", "Lcom/okta/authfoundation/util/CoalescingOrchestrator;", "Lcom/okta/authfoundation/credential/Credential;", "credentialDataSource", "getCredentialDataSource", "()Lcom/okta/authfoundation/credential/CredentialDataSource;", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "getOidcClient", "()Lcom/okta/authfoundation/client/OidcClient;", "initialize", "", "defaultCredential", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realFetchCredential", "createDefaultCredential", "reset", "reset$androidApp", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OktaCredentialBootstrap {
    public static final int $stable;
    private static final String CREDENTIAL_NAME_TAG_KEY = "com.okta.kotlin.credential.name";
    private static final String DEFAULT_CREDENTIAL_NAME_TAG_VALUE = "Default";
    public static final OktaCredentialBootstrap INSTANCE;
    private static final CoalescingOrchestrator<Credential> credentialCoalescingOrchestrator;
    private static volatile CredentialDataSource privateCredentialDataSource;

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaCredentialBootstrap$createDefaultCredential$1, reason: invalid class name */
    /* JADX INFO: compiled from: OktaCredentialBootstrap.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaCredentialBootstrap", f = "OktaCredentialBootstrap.kt", i = {1}, l = {73, 74}, m = "createDefaultCredential", n = {"credential"}, nl = {74, 82}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaCredentialBootstrap.this.createDefaultCredential(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaCredentialBootstrap$realFetchCredential$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaCredentialBootstrap.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaCredentialBootstrap", f = "OktaCredentialBootstrap.kt", i = {}, l = {67, 69}, m = "realFetchCredential", n = {}, nl = {89, 70}, s = {}, v = 2)
    static final class C10181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10181(Continuation<? super C10181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaCredentialBootstrap.this.realFetchCredential(this);
        }
    }

    static final boolean credentialCoalescingOrchestrator$lambda$0(Credential it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    private OktaCredentialBootstrap() {
    }

    static {
        OktaCredentialBootstrap oktaCredentialBootstrap = new OktaCredentialBootstrap();
        INSTANCE = oktaCredentialBootstrap;
        credentialCoalescingOrchestrator = new CoalescingOrchestrator<>(new OktaCredentialBootstrap$credentialCoalescingOrchestrator$1(oktaCredentialBootstrap), new Function1() { // from class: com.cccis.cccone.services.sso.OktaCredentialBootstrap$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OktaCredentialBootstrap.credentialCoalescingOrchestrator$lambda$0((Credential) obj));
            }
        }, null, 4, null);
        $stable = 8;
    }

    public final CredentialDataSource getCredentialDataSource() {
        CredentialDataSource credentialDataSource = privateCredentialDataSource;
        if (credentialDataSource != null) {
            return credentialDataSource;
        }
        throw new IllegalStateException("CredentialBoostrap not initialized. Please call initialize before attempting to access properties and methods.");
    }

    public final OidcClient getOidcClient() {
        return getCredentialDataSource().getOidcClient();
    }

    public final void initialize(CredentialDataSource credentialDataSource) {
        Intrinsics.checkNotNullParameter(credentialDataSource, "credentialDataSource");
        if (privateCredentialDataSource != null) {
            throw new IllegalStateException("Credential bootstrap was already initialized.");
        }
        privateCredentialDataSource = credentialDataSource;
    }

    public final Object defaultCredential(Continuation<? super Credential> continuation) {
        return credentialCoalescingOrchestrator.get(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object realFetchCredential(Continuation<? super Credential> continuation) {
        C10181 c10181;
        Object next;
        if (continuation instanceof C10181) {
            c10181 = (C10181) continuation;
            if ((c10181.label & Integer.MIN_VALUE) != 0) {
                c10181.label -= Integer.MIN_VALUE;
            } else {
                c10181 = new C10181(continuation);
            }
        } else {
            c10181 = new C10181(continuation);
        }
        Object objListCredentials = c10181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10181.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objListCredentials);
            CredentialDataSource credentialDataSource = getCredentialDataSource();
            c10181.label = 1;
            objListCredentials = credentialDataSource.listCredentials(c10181);
            if (objListCredentials != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objListCredentials);
            return objListCredentials;
        }
        ResultKt.throwOnFailure(objListCredentials);
        Iterator it = ((Iterable) objListCredentials).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Credential) next).getTags().get(CREDENTIAL_NAME_TAG_KEY), "Default"));
        Credential credential = (Credential) next;
        if (credential != null) {
            return credential;
        }
        c10181.label = 2;
        Object objCreateDefaultCredential = createDefaultCredential(c10181);
        return objCreateDefaultCredential == coroutine_suspended ? coroutine_suspended : objCreateDefaultCredential;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object createDefaultCredential(Continuation<? super Credential> continuation) {
        AnonymousClass1 anonymousClass1;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objCreateCredential = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateCredential);
            CredentialDataSource credentialDataSource = getCredentialDataSource();
            anonymousClass2.label = 1;
            objCreateCredential = credentialDataSource.createCredential(anonymousClass2);
            if (objCreateCredential != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Credential credential = (Credential) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objCreateCredential);
            return credential;
        }
        ResultKt.throwOnFailure(objCreateCredential);
        Credential credential2 = (Credential) objCreateCredential;
        Map mapMapOf = MapsKt.mapOf(new Pair(CREDENTIAL_NAME_TAG_KEY, "Default"));
        anonymousClass2.L$0 = credential2;
        anonymousClass2.label = 2;
        return Credential.storeToken$default(credential2, null, mapMapOf, anonymousClass2, 1, null) == coroutine_suspended ? coroutine_suspended : credential2;
    }

    public final void reset$androidApp() {
        privateCredentialDataSource = null;
    }
}
