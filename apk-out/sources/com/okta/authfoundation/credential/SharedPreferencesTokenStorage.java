package com.okta.authfoundation.credential;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.okta.authfoundation.credential.events.TokenStorageAccessErrorEvent;
import com.okta.authfoundation.events.EventCoordinator;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: SharedPreferencesTokenStorage.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u0000 (2\u00020\u0001:\u0001(B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ1\u0010\u0016\u001a\u00020\u00172\u001e\u0010\u0018\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001c0\u0019H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001cH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J\u0019\u0010$\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J\u0019\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/okta/authfoundation/credential/SharedPreferencesTokenStorage;", "Lcom/okta/authfoundation/credential/TokenStorage;", "json", "Lkotlinx/serialization/json/Json;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "eventCoordinator", "Lcom/okta/authfoundation/events/EventCoordinator;", "context", "Landroid/content/Context;", "keyGenParameterSpec", "Landroid/security/keystore/KeyGenParameterSpec;", "(Lkotlinx/serialization/json/Json;Lkotlin/coroutines/CoroutineContext;Lcom/okta/authfoundation/events/EventCoordinator;Landroid/content/Context;Landroid/security/keystore/KeyGenParameterSpec;)V", "accessLock", "", "applicationContext", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "Lkotlin/Lazy;", "accessStorage", "", "block", "Lkotlin/Function1;", "", "Lcom/okta/authfoundation/credential/TokenStorage$Entry;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProductAction.ACTION_ADD, "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProductAction.ACTION_REMOVE, "replace", "updatedEntry", "(Lcom/okta/authfoundation/credential/TokenStorage$Entry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SharedPreferencesTokenStorage implements TokenStorage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FILE_NAME = "com.okta.authfoundation.storage";
    private static final String PREFERENCE_KEY = "com.okta.authfoundation.storage_entries";
    private final Object accessLock;
    private final Context applicationContext;
    private final CoroutineContext dispatcher;
    private final Json json;

    /* JADX INFO: renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy sharedPreferences;

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.SharedPreferencesTokenStorage$entries$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesTokenStorage.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.SharedPreferencesTokenStorage", f = "SharedPreferencesTokenStorage.kt", i = {0}, l = {85}, m = RemoteConfigConstants.ResponseFieldKey.ENTRIES, n = {RemoteConfigConstants.ResponseFieldKey.ENTRIES}, s = {"L$0"})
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
            return SharedPreferencesTokenStorage.this.entries(this);
        }
    }

    public SharedPreferencesTokenStorage(Json json, CoroutineContext dispatcher, final EventCoordinator eventCoordinator, Context context, final KeyGenParameterSpec keyGenParameterSpec) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(eventCoordinator, "eventCoordinator");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keyGenParameterSpec, "keyGenParameterSpec");
        this.json = json;
        this.dispatcher = dispatcher;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
        this.accessLock = new Object();
        this.sharedPreferences = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.okta.authfoundation.credential.SharedPreferencesTokenStorage$sharedPreferences$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPreferences invoke() throws Exception {
                try {
                    return SharedPreferencesTokenStorage.INSTANCE.createSharedPreferences(this.this$0.applicationContext, keyGenParameterSpec);
                } catch (Exception e) {
                    TokenStorageAccessErrorEvent tokenStorageAccessErrorEvent = new TokenStorageAccessErrorEvent(e, true);
                    eventCoordinator.sendEvent(tokenStorageAccessErrorEvent);
                    if (tokenStorageAccessErrorEvent.getShouldClearStorageAndTryAgain()) {
                        this.this$0.applicationContext.getSharedPreferences(SharedPreferencesTokenStorage.FILE_NAME, 0).edit().clear().commit();
                        return SharedPreferencesTokenStorage.INSTANCE.createSharedPreferences(this.this$0.applicationContext, keyGenParameterSpec);
                    }
                    throw e;
                }
            }
        });
    }

    /* JADX INFO: compiled from: SharedPreferencesTokenStorage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/okta/authfoundation/credential/SharedPreferencesTokenStorage$Companion;", "", "()V", "FILE_NAME", "", "getFILE_NAME$auth_foundation_release$annotations", "PREFERENCE_KEY", "createSharedPreferences", "Landroid/content/SharedPreferences;", "applicationContext", "Landroid/content/Context;", "keyGenParameterSpec", "Landroid/security/keystore/KeyGenParameterSpec;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getFILE_NAME$auth_foundation_release$annotations() {
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SharedPreferences createSharedPreferences(Context applicationContext, KeyGenParameterSpec keyGenParameterSpec) throws GeneralSecurityException, IOException {
            String orCreate = MasterKeys.getOrCreate(keyGenParameterSpec);
            Intrinsics.checkNotNullExpressionValue(orCreate, "getOrCreate(keyGenParameterSpec)");
            SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(SharedPreferencesTokenStorage.FILE_NAME, orCreate, applicationContext, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(\n                ….AES256_GCM\n            )");
            return sharedPreferencesCreate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences.getValue();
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
            Function1<? super List<TokenStorage.Entry>, ? extends List<TokenStorage.Entry>> function1 = new Function1<List<TokenStorage.Entry>, List<? extends TokenStorage.Entry>>() { // from class: com.okta.authfoundation.credential.SharedPreferencesTokenStorage.entries.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final List<TokenStorage.Entry> invoke(List<TokenStorage.Entry> existingEntries) {
                    Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
                    objectRef2.element = existingEntries;
                    return existingEntries;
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

    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object add(final String str, Continuation<? super Unit> continuation) {
        Object objAccessStorage = accessStorage(new Function1<List<TokenStorage.Entry>, List<? extends TokenStorage.Entry>>() { // from class: com.okta.authfoundation.credential.SharedPreferencesTokenStorage.add.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final List<TokenStorage.Entry> invoke(List<TokenStorage.Entry> existingEntries) {
                Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
                existingEntries.add(new TokenStorage.Entry(str, null, MapsKt.emptyMap()));
                return existingEntries;
            }
        }, continuation);
        return objAccessStorage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccessStorage : Unit.INSTANCE;
    }

    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object remove(final String str, Continuation<? super Unit> continuation) {
        Object objAccessStorage = accessStorage(new Function1<List<TokenStorage.Entry>, List<? extends TokenStorage.Entry>>() { // from class: com.okta.authfoundation.credential.SharedPreferencesTokenStorage.remove.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final List<TokenStorage.Entry> invoke(List<TokenStorage.Entry> existingEntries) {
                Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
                String str2 = str;
                Iterator<TokenStorage.Entry> it = existingEntries.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getIdentifier(), str2)) {
                        break;
                    }
                    i++;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    existingEntries.remove(numValueOf.intValue());
                }
                return existingEntries;
            }
        }, continuation);
        return objAccessStorage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccessStorage : Unit.INSTANCE;
    }

    @Override // com.okta.authfoundation.credential.TokenStorage
    public Object replace(final TokenStorage.Entry entry, Continuation<? super Unit> continuation) {
        Object objAccessStorage = accessStorage(new Function1<List<TokenStorage.Entry>, List<? extends TokenStorage.Entry>>() { // from class: com.okta.authfoundation.credential.SharedPreferencesTokenStorage.replace.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final List<TokenStorage.Entry> invoke(List<TokenStorage.Entry> existingEntries) {
                Intrinsics.checkNotNullParameter(existingEntries, "existingEntries");
                TokenStorage.Entry entry2 = entry;
                Iterator<TokenStorage.Entry> it = existingEntries.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getIdentifier(), entry2.getIdentifier())) {
                        break;
                    }
                    i++;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    existingEntries.set(numValueOf.intValue(), entry);
                }
                return existingEntries;
            }
        }, continuation);
        return objAccessStorage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccessStorage : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.SharedPreferencesTokenStorage$accessStorage$2, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesTokenStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.SharedPreferencesTokenStorage$accessStorage$2", f = "SharedPreferencesTokenStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<List<TokenStorage.Entry>, List<TokenStorage.Entry>> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super List<TokenStorage.Entry>, ? extends List<TokenStorage.Entry>> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesTokenStorage.this.new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList tokenStorageEntries;
            Boolean boolBoxBoolean;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = SharedPreferencesTokenStorage.this.accessLock;
                SharedPreferencesTokenStorage sharedPreferencesTokenStorage = SharedPreferencesTokenStorage.this;
                Function1<List<TokenStorage.Entry>, List<TokenStorage.Entry>> function1 = this.$block;
                synchronized (obj2) {
                    String string = sharedPreferencesTokenStorage.getSharedPreferences().getString(SharedPreferencesTokenStorage.PREFERENCE_KEY, null);
                    if (string != null) {
                        tokenStorageEntries = ((StoredTokens) sharedPreferencesTokenStorage.json.decodeFromString(StoredTokens.INSTANCE.serializer(), string)).toTokenStorageEntries();
                    } else {
                        tokenStorageEntries = new ArrayList();
                    }
                    String strEncodeToString = sharedPreferencesTokenStorage.json.encodeToString(StoredTokens.INSTANCE.serializer(), StoredTokens.INSTANCE.from(function1.invoke(tokenStorageEntries)));
                    SharedPreferences.Editor editorEdit = sharedPreferencesTokenStorage.getSharedPreferences().edit();
                    editorEdit.putString(SharedPreferencesTokenStorage.PREFERENCE_KEY, strEncodeToString);
                    boolBoxBoolean = Boxing.boxBoolean(editorEdit.commit());
                }
                return boolBoxBoolean;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object accessStorage(Function1<? super List<TokenStorage.Entry>, ? extends List<TokenStorage.Entry>> function1, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new AnonymousClass2(function1, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
