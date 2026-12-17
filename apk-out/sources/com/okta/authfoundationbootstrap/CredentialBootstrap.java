package com.okta.authfoundationbootstrap;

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

/* JADX INFO: compiled from: CredentialBootstrap.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0012\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nJ\u0011\u0010\u0017\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\b\u0010\u0018\u001a\u00020\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/okta/authfoundationbootstrap/CredentialBootstrap;", "", "()V", "CREDENTIAL_NAME_TAG_KEY", "", "DEFAULT_CREDENTIAL_NAME_TAG_VALUE", "credentialCoalescingOrchestrator", "Lcom/okta/authfoundation/util/CoalescingOrchestrator;", "Lcom/okta/authfoundation/credential/Credential;", "credentialDataSource", "Lcom/okta/authfoundation/credential/CredentialDataSource;", "getCredentialDataSource", "()Lcom/okta/authfoundation/credential/CredentialDataSource;", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "getOidcClient", "()Lcom/okta/authfoundation/client/OidcClient;", "privateCredentialDataSource", "createDefaultCredential", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultCredential", "initialize", "", "realFetchCredential", "reset", "auth-foundation-bootstrap_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CredentialBootstrap {
    private static final String CREDENTIAL_NAME_TAG_KEY = "com.okta.kotlin.credential.name";
    private static final String DEFAULT_CREDENTIAL_NAME_TAG_VALUE = "Default";
    public static final CredentialBootstrap INSTANCE;
    private static final CoalescingOrchestrator<Credential> credentialCoalescingOrchestrator;
    private static volatile CredentialDataSource privateCredentialDataSource;

    /* JADX INFO: renamed from: com.okta.authfoundationbootstrap.CredentialBootstrap$createDefaultCredential$1, reason: invalid class name */
    /* JADX INFO: compiled from: CredentialBootstrap.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundationbootstrap.CredentialBootstrap", f = "CredentialBootstrap.kt", i = {1}, l = {87, 88}, m = "createDefaultCredential", n = {"credential"}, s = {"L$0"})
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
            return CredentialBootstrap.this.createDefaultCredential(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundationbootstrap.CredentialBootstrap$realFetchCredential$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CredentialBootstrap.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundationbootstrap.CredentialBootstrap", f = "CredentialBootstrap.kt", i = {0}, l = {81, 83}, m = "realFetchCredential", n = {"this"}, s = {"L$0"})
    static final class C13161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13161(Continuation<? super C13161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialBootstrap.this.realFetchCredential(this);
        }
    }

    private CredentialBootstrap() {
    }

    static {
        CredentialBootstrap credentialBootstrap = new CredentialBootstrap();
        INSTANCE = credentialBootstrap;
        credentialCoalescingOrchestrator = new CoalescingOrchestrator<>(new CredentialBootstrap$credentialCoalescingOrchestrator$1(credentialBootstrap), new Function1<Credential, Boolean>() { // from class: com.okta.authfoundationbootstrap.CredentialBootstrap$credentialCoalescingOrchestrator$2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Credential it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return false;
            }
        }, null, 4, null);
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
        C13161 c13161;
        Object next;
        if (continuation instanceof C13161) {
            c13161 = (C13161) continuation;
            if ((c13161.label & Integer.MIN_VALUE) != 0) {
                c13161.label -= Integer.MIN_VALUE;
            } else {
                c13161 = new C13161(continuation);
            }
        } else {
            c13161 = new C13161(continuation);
        }
        Object objListCredentials = c13161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13161.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objListCredentials);
            CredentialDataSource credentialDataSource = getCredentialDataSource();
            c13161.L$0 = this;
            c13161.label = 1;
            objListCredentials = credentialDataSource.listCredentials(c13161);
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
        this = (CredentialBootstrap) c13161.L$0;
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
        c13161.L$0 = null;
        c13161.label = 2;
        Object objCreateDefaultCredential = this.createDefaultCredential(c13161);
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

    public final void reset() {
        privateCredentialDataSource = null;
    }
}
