package com.okta.authfoundation.jwt;

import com.okta.authfoundation.AuthFoundationDefaults;
import com.okta.authfoundation.claims.DefaultClaimsProvider;
import com.okta.authfoundation.client.OidcConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;
import okio.ByteString;

/* JADX INFO: compiled from: JwtParser.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/okta/authfoundation/jwt/JwtParser;", "", "json", "Lkotlinx/serialization/json/Json;", "computeDispatcher", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlinx/serialization/json/Json;Lkotlin/coroutines/CoroutineContext;)V", "parse", "Lcom/okta/authfoundation/jwt/Jwt;", "rawValue", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JwtParser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CoroutineContext computeDispatcher;
    private final Json json;

    public JwtParser(Json json, CoroutineContext computeDispatcher) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(computeDispatcher, "computeDispatcher");
        this.json = json;
        this.computeDispatcher = computeDispatcher;
    }

    /* JADX INFO: compiled from: JwtParser.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/okta/authfoundation/jwt/JwtParser$Companion;", "", "()V", "create", "Lcom/okta/authfoundation/jwt/JwtParser;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JwtParser create() {
            return new JwtParser(OidcConfiguration.INSTANCE.defaultJson$auth_foundation_release(), AuthFoundationDefaults.INSTANCE.getComputeDispatcher());
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.jwt.JwtParser$parse$2, reason: invalid class name */
    /* JADX INFO: compiled from: JwtParser.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/jwt/Jwt;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.jwt.JwtParser$parse$2", f = "JwtParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Jwt>, Object> {
        final /* synthetic */ String $rawValue;
        int label;
        final /* synthetic */ JwtParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, JwtParser jwtParser, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$rawValue = str;
            this.this$0 = jwtParser;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$rawValue, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Jwt> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strUtf8;
            String strUtf9;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listSplit$default = StringsKt.split$default((CharSequence) this.$rawValue, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 3) {
                throw new IllegalArgumentException("Token doesn't contain 3 parts. Needs header, claims data, and signature.");
            }
            ByteString byteStringDecodeBase64 = ByteString.INSTANCE.decodeBase64((String) listSplit$default.get(0));
            if (byteStringDecodeBase64 != null && (strUtf8 = byteStringDecodeBase64.utf8()) != null) {
                Json json = this.this$0.json;
                KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(json.getSerializersModule(), Reflection.typeOf(JwtHeader.class));
                Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                JwtHeader jwtHeader = (JwtHeader) json.decodeFromString(kSerializerSerializer, strUtf8);
                ByteString byteStringDecodeBase65 = ByteString.INSTANCE.decodeBase64((String) listSplit$default.get(1));
                if (byteStringDecodeBase65 != null && (strUtf9 = byteStringDecodeBase65.utf8()) != null) {
                    Json json2 = this.this$0.json;
                    KSerializer<Object> kSerializerSerializer2 = SerializersKt.serializer(json2.getSerializersModule(), Reflection.typeOf(JsonObject.class));
                    Intrinsics.checkNotNull(kSerializerSerializer2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                    return new Jwt(jwtHeader.getAlg(), jwtHeader.getKid(), new DefaultClaimsProvider((JsonObject) json2.decodeFromString(kSerializerSerializer2, strUtf9), this.this$0.json), (String) listSplit$default.get(2), this.$rawValue, this.this$0.computeDispatcher);
                }
                throw new IllegalArgumentException("Claims aren't valid base64.");
            }
            throw new IllegalArgumentException("Header isn't valid base64.");
        }
    }

    public final Object parse(String str, Continuation<? super Jwt> continuation) {
        return BuildersKt.withContext(this.computeDispatcher, new AnonymousClass2(str, this, null), continuation);
    }
}
