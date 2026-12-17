package com.okta.authfoundation.credential;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import androidx.security.crypto.MasterKeys;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.credential.events.CredentialCreatedEvent;
import com.okta.authfoundation.util.CoalescingOrchestrator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CredentialDataSource.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u000f\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/okta/authfoundation/credential/CredentialDataSource;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "storage", "Lcom/okta/authfoundation/credential/TokenStorage;", "(Lcom/okta/authfoundation/client/OidcClient;Lcom/okta/authfoundation/credential/TokenStorage;)V", "credentials", "Lcom/okta/authfoundation/util/CoalescingOrchestrator;", "", "Lcom/okta/authfoundation/credential/Credential;", "getOidcClient$annotations", "()V", "getOidcClient", "()Lcom/okta/authfoundation/client/OidcClient;", "createCredential", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCredentialsFromStorage", "listCredentials", "", ProductAction.ACTION_REMOVE, "", "credential", "remove$auth_foundation_release", "(Lcom/okta/authfoundation/credential/Credential;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CredentialDataSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CoalescingOrchestrator<List<Credential>> credentials;
    private final OidcClient oidcClient;
    private final TokenStorage storage;

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.CredentialDataSource$createCredential$1, reason: invalid class name */
    /* JADX INFO: compiled from: CredentialDataSource.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.CredentialDataSource", f = "CredentialDataSource.kt", i = {0, 0, 0, 1, 1}, l = {96, 97}, m = "createCredential", n = {"this", "storageIdentifier", "credential", "this", "credential"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialDataSource.this.createCredential(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.CredentialDataSource$fetchCredentialsFromStorage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CredentialDataSource.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.CredentialDataSource", f = "CredentialDataSource.kt", i = {0}, l = {83}, m = "fetchCredentialsFromStorage", n = {"this"}, s = {"L$0"})
    static final class C13101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13101(Continuation<? super C13101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialDataSource.this.fetchCredentialsFromStorage(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.CredentialDataSource$listCredentials$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CredentialDataSource.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.CredentialDataSource", f = "CredentialDataSource.kt", i = {}, l = {106}, m = "listCredentials", n = {}, s = {})
    static final class C13111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13111(Continuation<? super C13111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CredentialDataSource.this.listCredentials(this);
        }
    }

    public static /* synthetic */ void getOidcClient$annotations() {
    }

    public CredentialDataSource(OidcClient oidcClient, TokenStorage storage) {
        Intrinsics.checkNotNullParameter(oidcClient, "oidcClient");
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.oidcClient = oidcClient;
        this.storage = storage;
        this.credentials = new CoalescingOrchestrator<>(new CredentialDataSource$credentials$1(this), new Function1<List<Credential>, Boolean>() { // from class: com.okta.authfoundation.credential.CredentialDataSource$credentials$2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(List<Credential> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return true;
            }
        }, null, 4, null);
    }

    public final OidcClient getOidcClient() {
        return this.oidcClient;
    }

    /* JADX INFO: compiled from: CredentialDataSource.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/credential/CredentialDataSource$Companion;", "", "()V", "createCredentialDataSource", "Lcom/okta/authfoundation/credential/CredentialDataSource;", "Lcom/okta/authfoundation/client/OidcClient;", "context", "Landroid/content/Context;", "keyGenParameterSpec", "Landroid/security/keystore/KeyGenParameterSpec;", "storage", "Lcom/okta/authfoundation/credential/TokenStorage;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CredentialDataSource createCredentialDataSource(OidcClient oidcClient, Context context) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            return createCredentialDataSource$default(this, oidcClient, context, null, 2, null);
        }

        private Companion() {
        }

        public final CredentialDataSource createCredentialDataSource(OidcClient oidcClient, TokenStorage storage) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            Intrinsics.checkNotNullParameter(storage, "storage");
            return new CredentialDataSource(oidcClient, storage);
        }

        public static /* synthetic */ CredentialDataSource createCredentialDataSource$default(Companion companion, OidcClient oidcClient, Context context, KeyGenParameterSpec AES256_GCM_SPEC, int i, Object obj) {
            if ((i & 2) != 0) {
                AES256_GCM_SPEC = MasterKeys.AES256_GCM_SPEC;
                Intrinsics.checkNotNullExpressionValue(AES256_GCM_SPEC, "AES256_GCM_SPEC");
            }
            return companion.createCredentialDataSource(oidcClient, context, AES256_GCM_SPEC);
        }

        public final CredentialDataSource createCredentialDataSource(OidcClient oidcClient, Context context, KeyGenParameterSpec keyGenParameterSpec) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(keyGenParameterSpec, "keyGenParameterSpec");
            return new CredentialDataSource(oidcClient, new SharedPreferencesTokenStorage(oidcClient.getConfiguration().getJson(), oidcClient.getConfiguration().getIoDispatcher(), oidcClient.getConfiguration().getEventCoordinator(), context, keyGenParameterSpec));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchCredentialsFromStorage(Continuation<? super List<Credential>> continuation) {
        C13101 c13101;
        if (continuation instanceof C13101) {
            c13101 = (C13101) continuation;
            if ((c13101.label & Integer.MIN_VALUE) != 0) {
                c13101.label -= Integer.MIN_VALUE;
            } else {
                c13101 = new C13101(continuation);
            }
        } else {
            c13101 = new C13101(continuation);
        }
        Object objEntries = c13101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13101.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEntries);
            TokenStorage tokenStorage = this.storage;
            c13101.L$0 = this;
            c13101.label = 1;
            objEntries = tokenStorage.entries(c13101);
            if (objEntries == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (CredentialDataSource) c13101.L$0;
            ResultKt.throwOnFailure(objEntries);
        }
        CredentialDataSource credentialDataSource = this;
        Iterable<TokenStorage.Entry> iterable = (Iterable) objEntries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (TokenStorage.Entry entry : iterable) {
            arrayList.add(new Credential(credentialDataSource.oidcClient, credentialDataSource.storage, credentialDataSource, entry.getIdentifier(), entry.getToken(), MapsKt.toMap(entry.getTags())));
        }
        List listSynchronizedList = Collections.synchronizedList(CollectionsKt.toMutableList((Collection) arrayList));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(\n      …toMutableList()\n        )");
        return listSynchronizedList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object createCredential(Continuation<? super Credential> continuation) {
        AnonymousClass1 anonymousClass1;
        Credential credential;
        CredentialDataSource credentialDataSource;
        String str;
        CredentialDataSource credentialDataSource2;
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
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            Credential credential2 = new Credential(this.oidcClient, this.storage, this, string, null, null, 48, null);
            CoalescingOrchestrator<List<Credential>> coalescingOrchestrator = this.credentials;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = string;
            anonymousClass1.L$2 = credential2;
            anonymousClass1.label = 1;
            obj = coalescingOrchestrator.get(anonymousClass1);
            if (obj != coroutine_suspended) {
                credential = credential2;
                credentialDataSource = this;
                str = string;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            credential = (Credential) anonymousClass1.L$2;
            str = (String) anonymousClass1.L$1;
            credentialDataSource = (CredentialDataSource) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            credential = (Credential) anonymousClass1.L$1;
            credentialDataSource2 = (CredentialDataSource) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        credentialDataSource2.oidcClient.getConfiguration().getEventCoordinator().sendEvent(new CredentialCreatedEvent(credential));
        return credential;
        ((List) obj).add(credential);
        TokenStorage tokenStorage = credentialDataSource.storage;
        anonymousClass1.L$0 = credentialDataSource;
        anonymousClass1.L$1 = credential;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        if (tokenStorage.add(str, anonymousClass1) != coroutine_suspended) {
            credentialDataSource2 = credentialDataSource;
            credentialDataSource2.oidcClient.getConfiguration().getEventCoordinator().sendEvent(new CredentialCreatedEvent(credential));
            return credential;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object listCredentials(Continuation<? super List<Credential>> continuation) {
        C13111 c13111;
        if (continuation instanceof C13111) {
            c13111 = (C13111) continuation;
            if ((c13111.label & Integer.MIN_VALUE) != 0) {
                c13111.label -= Integer.MIN_VALUE;
            } else {
                c13111 = new C13111(continuation);
            }
        } else {
            c13111 = new C13111(continuation);
        }
        Object obj = c13111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13111.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoalescingOrchestrator<List<Credential>> coalescingOrchestrator = this.credentials;
            c13111.label = 1;
            obj = coalescingOrchestrator.get(c13111);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return CollectionsKt.toMutableList((Collection) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object remove$auth_foundation_release(Credential credential, Continuation<? super Unit> continuation) {
        CredentialDataSource$remove$1 credentialDataSource$remove$1;
        if (continuation instanceof CredentialDataSource$remove$1) {
            credentialDataSource$remove$1 = (CredentialDataSource$remove$1) continuation;
            if ((credentialDataSource$remove$1.label & Integer.MIN_VALUE) != 0) {
                credentialDataSource$remove$1.label -= Integer.MIN_VALUE;
            } else {
                credentialDataSource$remove$1 = new CredentialDataSource$remove$1(this, continuation);
            }
        } else {
            credentialDataSource$remove$1 = new CredentialDataSource$remove$1(this, continuation);
        }
        Object obj = credentialDataSource$remove$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = credentialDataSource$remove$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoalescingOrchestrator<List<Credential>> coalescingOrchestrator = this.credentials;
            credentialDataSource$remove$1.L$0 = credential;
            credentialDataSource$remove$1.label = 1;
            obj = coalescingOrchestrator.get(credentialDataSource$remove$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            credential = (Credential) credentialDataSource$remove$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ((List) obj).remove(credential);
        return Unit.INSTANCE;
    }
}
