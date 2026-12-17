package com.cccis.cccone.app.okta;

import android.content.SharedPreferences;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.okta.authfoundation.credential.TokenStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: CredentialTokenStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0007H\u0087@¢\u0006\u0002\u0010\u0019J.\u0010\u001a\u001a\u00020\u000f2\u001e\u0010\u001b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u001cH\u0082@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/app/okta/CredentialTokenStorage;", "Lcom/okta/authfoundation/credential/TokenStorage;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "credentialSharedPrefs", "Landroid/content/SharedPreferences;", "sharedPrefsMutex", "Lkotlinx/coroutines/sync/Mutex;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/okta/authfoundation/credential/TokenStorage$Entry;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProductAction.ACTION_ADD, "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProductAction.ACTION_REMOVE, "replace", "updatedEntry", "(Lcom/okta/authfoundation/credential/TokenStorage$Entry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSharedPreferences", "sharedPreferences", "(Landroid/content/SharedPreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accessStorage", "block", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CredentialTokenStorage implements TokenStorage {
    private static final String PREFERENCE_KEY = "com.okta.sample.storage_entries";
    private SharedPreferences credentialSharedPrefs;
    private final CoroutineDispatcher ioDispatcher;
    private final Mutex sharedPrefsMutex;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.app.okta.CredentialTokenStorage$entries$1, reason: invalid class name */
    /* JADX INFO: compiled from: CredentialTokenStorage.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.okta.CredentialTokenStorage", f = "CredentialTokenStorage.kt", i = {0}, l = {26}, m = RemoteConfigConstants.ResponseFieldKey.ENTRIES, n = {RemoteConfigConstants.ResponseFieldKey.ENTRIES}, nl = {30}, s = {"L$0"}, v = 2)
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
            return CredentialTokenStorage.this.entries(this);
        }
    }

    public CredentialTokenStorage(CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.ioDispatcher = ioDispatcher;
        this.sharedPrefsMutex = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.List] */
    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object entries(Continuation<? super List<TokenStorage.Entry>> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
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
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = CollectionsKt.emptyList();
            Function1<? super List<TokenStorage.Entry>, ? extends List<TokenStorage.Entry>> function1 = new Function1() { // from class: com.cccis.cccone.app.okta.CredentialTokenStorage$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CredentialTokenStorage.entries$lambda$0(objectRef2, (List) obj2);
                }
            };
            anonymousClass1.L$0 = objectRef2;
            anonymousClass1.label = 1;
            if (accessStorage(function1, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final List entries$lambda$0(Ref.ObjectRef objectRef, List existingEntries) {
        Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
        objectRef.element = existingEntries;
        return existingEntries;
    }

    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object add(final String str, Continuation<? super Unit> continuation) {
        Object objAccessStorage = accessStorage(new Function1() { // from class: com.cccis.cccone.app.okta.CredentialTokenStorage$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CredentialTokenStorage.add$lambda$0(str, (List) obj);
            }
        }, continuation);
        return objAccessStorage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccessStorage : Unit.INSTANCE;
    }

    static final List add$lambda$0(String str, List existingEntries) {
        Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
        existingEntries.add(new TokenStorage.Entry(str, null, MapsKt.emptyMap()));
        return existingEntries;
    }

    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object remove(final String str, Continuation<? super Unit> continuation) {
        Object objAccessStorage = accessStorage(new Function1() { // from class: com.cccis.cccone.app.okta.CredentialTokenStorage$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CredentialTokenStorage.remove$lambda$0(str, (List) obj);
            }
        }, continuation);
        return objAccessStorage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccessStorage : Unit.INSTANCE;
    }

    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object replace(final TokenStorage.Entry entry, Continuation<? super Unit> continuation) {
        Object objAccessStorage = accessStorage(new Function1() { // from class: com.cccis.cccone.app.okta.CredentialTokenStorage$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CredentialTokenStorage.replace$lambda$0(entry, (List) obj);
            }
        }, continuation);
        return objAccessStorage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccessStorage : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.okta.CredentialTokenStorage$setSharedPreferences$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CredentialTokenStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.okta.CredentialTokenStorage$setSharedPreferences$2", f = "CredentialTokenStorage.kt", i = {0, 0}, l = {141}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {142}, s = {"L$0", "I$0"}, v = 2)
    static final class C08432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedPreferences $sharedPreferences;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08432(SharedPreferences sharedPreferences, Continuation<? super C08432> continuation) {
            super(2, continuation);
            this.$sharedPreferences = sharedPreferences;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CredentialTokenStorage.this.new C08432(this.$sharedPreferences, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CredentialTokenStorage credentialTokenStorage;
            Mutex mutex;
            SharedPreferences sharedPreferences;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = CredentialTokenStorage.this.sharedPrefsMutex;
                credentialTokenStorage = CredentialTokenStorage.this;
                SharedPreferences sharedPreferences2 = this.$sharedPreferences;
                this.L$0 = mutex2;
                this.L$1 = credentialTokenStorage;
                this.L$2 = sharedPreferences2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                sharedPreferences = sharedPreferences2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sharedPreferences = (SharedPreferences) this.L$2;
                credentialTokenStorage = (CredentialTokenStorage) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                SharedPreferences sharedPreferences3 = credentialTokenStorage.credentialSharedPrefs;
                if (sharedPreferences3 != null) {
                    String string = sharedPreferences3.getString(CredentialTokenStorage.PREFERENCE_KEY, null);
                    sharedPreferences3.edit().clear().commit();
                    Boxing.boxBoolean(sharedPreferences.edit().putString(CredentialTokenStorage.PREFERENCE_KEY, string).commit());
                }
                credentialTokenStorage.credentialSharedPrefs = sharedPreferences;
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    public final Object setSharedPreferences(SharedPreferences sharedPreferences, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.ioDispatcher, new C08432(sharedPreferences, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.okta.CredentialTokenStorage$accessStorage$2, reason: invalid class name */
    /* JADX INFO: compiled from: CredentialTokenStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.okta.CredentialTokenStorage$accessStorage$2", f = "CredentialTokenStorage.kt", i = {0, 0}, l = {141}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {142}, s = {"L$0", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<List<TokenStorage.Entry>, List<TokenStorage.Entry>> $block;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super List<TokenStorage.Entry>, ? extends List<TokenStorage.Entry>> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CredentialTokenStorage.this.new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CredentialTokenStorage credentialTokenStorage;
            Mutex mutex;
            Function1<List<TokenStorage.Entry>, List<TokenStorage.Entry>> function1;
            ArrayList tokenStorageEntries;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = CredentialTokenStorage.this.sharedPrefsMutex;
                credentialTokenStorage = CredentialTokenStorage.this;
                Function1<List<TokenStorage.Entry>, List<TokenStorage.Entry>> function2 = this.$block;
                this.L$0 = mutex2;
                this.L$1 = credentialTokenStorage;
                this.L$2 = function2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                function1 = function2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.L$2;
                credentialTokenStorage = (CredentialTokenStorage) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (credentialTokenStorage.credentialSharedPrefs != null) {
                    SharedPreferences sharedPreferences = credentialTokenStorage.credentialSharedPrefs;
                    Intrinsics.checkNotNull(sharedPreferences);
                    String string = sharedPreferences.getString(CredentialTokenStorage.PREFERENCE_KEY, null);
                    if (string == null) {
                        tokenStorageEntries = new ArrayList();
                    } else {
                        tokenStorageEntries = ((StoredTokens) Json.INSTANCE.decodeFromString(StoredTokens.INSTANCE.serializer(), string)).toTokenStorageEntries();
                    }
                    String strEncodeToString = Json.INSTANCE.encodeToString(StoredTokens.INSTANCE.serializer(), StoredTokens.INSTANCE.from(function1.invoke(tokenStorageEntries)));
                    SharedPreferences sharedPreferences2 = credentialTokenStorage.credentialSharedPrefs;
                    Intrinsics.checkNotNull(sharedPreferences2);
                    SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                    editorEdit.putString(CredentialTokenStorage.PREFERENCE_KEY, strEncodeToString);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(editorEdit.commit());
                    mutex.unlock(null);
                    return boolBoxBoolean;
                }
                throw new IllegalStateException("Attempted accessing credential storage before calling setSharedPreferences");
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object accessStorage(Function1<? super List<TokenStorage.Entry>, ? extends List<TokenStorage.Entry>> function1, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.ioDispatcher, new AnonymousClass2(function1, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    static final List remove$lambda$0(String str, List existingEntries) {
        Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
        Iterator it = existingEntries.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((TokenStorage.Entry) it.next()).getIdentifier(), str)) {
                existingEntries.remove(i);
                return existingEntries;
            }
            i++;
        }
        i = -1;
        existingEntries.remove(i);
        return existingEntries;
    }

    static final List replace$lambda$0(TokenStorage.Entry entry, List existingEntries) {
        Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
        Iterator it = existingEntries.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((TokenStorage.Entry) it.next()).getIdentifier(), entry.getIdentifier())) {
                existingEntries.set(i, entry);
                return existingEntries;
            }
            i++;
        }
        i = -1;
        existingEntries.set(i, entry);
        return existingEntries;
    }
}
