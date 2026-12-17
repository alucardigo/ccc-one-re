package com.okta.oauth2;

import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.OidcEndpoints;
import com.okta.authfoundation.client.internal.NetworkUtilsKt;
import com.okta.authfoundation.client.internal.SdkVersionsRegistry;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0004\u001b\u001c\u001d\u001eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aR;\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0080\u000eø\u0001\u0000¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/okta/oauth2/DeviceAuthorizationFlow;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "(Lcom/okta/authfoundation/client/OidcClient;)V", "delayFunction", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "getDelayFunction$oauth2_release", "()Lkotlin/jvm/functions/Function2;", "setDelayFunction$oauth2_release", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "resume", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "flowContext", "Lcom/okta/oauth2/DeviceAuthorizationFlow$Context;", "(Lcom/okta/oauth2/DeviceAuthorizationFlow$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "extraRequestParameters", "", "", "scope", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Context", "SerializableResponse", "TimeoutException", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceAuthorizationFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> delayFunction;
    private final OidcClient oidcClient;

    /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/okta/oauth2/DeviceAuthorizationFlow$TimeoutException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TimeoutException extends Exception {
    }

    /* JADX INFO: renamed from: com.okta.oauth2.DeviceAuthorizationFlow$resume$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.DeviceAuthorizationFlow", f = "DeviceAuthorizationFlow.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {153, Token.TEMPLATE_CHARS, 174}, m = "resume", n = {"this", "flowContext", "this", "request", "timeLeft", "interval", "this", "request", "timeLeft", "interval"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return DeviceAuthorizationFlow.this.resume(null, this);
        }
    }

    /* JADX INFO: renamed from: com.okta.oauth2.DeviceAuthorizationFlow$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.DeviceAuthorizationFlow", f = "DeviceAuthorizationFlow.kt", i = {0, 0, 0}, l = {125, 142}, m = "start", n = {"this", "extraRequestParameters", "scope"}, s = {"L$0", "L$1", "L$2"})
    static final class C13171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13171(Continuation<? super C13171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAuthorizationFlow.this.start(null, null, this);
        }
    }

    public /* synthetic */ DeviceAuthorizationFlow(OidcClient oidcClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient);
    }

    private DeviceAuthorizationFlow(OidcClient oidcClient) {
        this.oidcClient = oidcClient;
        this.delayFunction = DeviceAuthorizationFlow$delayFunction$1.INSTANCE;
    }

    /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/DeviceAuthorizationFlow$Companion;", "", "()V", "createDeviceAuthorizationFlow", "Lcom/okta/oauth2/DeviceAuthorizationFlow;", "Lcom/okta/authfoundation/client/OidcClient;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeviceAuthorizationFlow createDeviceAuthorizationFlow(OidcClient oidcClient) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            return new DeviceAuthorizationFlow(oidcClient, null);
        }
    }

    static {
        SdkVersionsRegistry.INSTANCE.register(_InternalVersionKt.SDK_VERSION);
    }

    /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nR\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/okta/oauth2/DeviceAuthorizationFlow$Context;", "", "verificationUri", "", "verificationUriComplete", "userCode", "expiresIn", "", "deviceCode", "interval", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "getDeviceCode$oauth2_release", "()Ljava/lang/String;", "getExpiresIn", "()I", "getInterval$oauth2_release", "getUserCode", "getVerificationUri", "getVerificationUriComplete", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Context {
        private final String deviceCode;
        private final int expiresIn;
        private final int interval;
        private final String userCode;
        private final String verificationUri;
        private final String verificationUriComplete;

        public Context(String verificationUri, String str, String userCode, int i, String deviceCode, int i2) {
            Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
            Intrinsics.checkNotNullParameter(userCode, "userCode");
            Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
            this.verificationUri = verificationUri;
            this.verificationUriComplete = str;
            this.userCode = userCode;
            this.expiresIn = i;
            this.deviceCode = deviceCode;
            this.interval = i2;
        }

        public final String getVerificationUri() {
            return this.verificationUri;
        }

        public final String getVerificationUriComplete() {
            return this.verificationUriComplete;
        }

        public final String getUserCode() {
            return this.userCode;
        }

        public final int getExpiresIn() {
            return this.expiresIn;
        }

        /* JADX INFO: renamed from: getDeviceCode$oauth2_release, reason: from getter */
        public final String getDeviceCode() {
            return this.deviceCode;
        }

        /* JADX INFO: renamed from: getInterval$oauth2_release, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }
    }

    /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 (2\u00020\u0001:\u0002'(B]\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rB;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u001e\u001a\u00020\u001fJ!\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&HÇ\u0001R\u001c\u0010\u0007\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\u0012¨\u0006)"}, d2 = {"Lcom/okta/oauth2/DeviceAuthorizationFlow$SerializableResponse;", "", "seen1", "", "verificationUri", "", "verificationUriComplete", "deviceCode", "userCode", "interval", "expiresIn", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getDeviceCode$oauth2_release$annotations", "()V", "getDeviceCode$oauth2_release", "()Ljava/lang/String;", "getExpiresIn$annotations", "getExpiresIn", "()I", "getInterval$oauth2_release$annotations", "getInterval$oauth2_release", "getUserCode$annotations", "getUserCode", "getVerificationUri$annotations", "getVerificationUri", "getVerificationUriComplete$annotations", "getVerificationUriComplete", "asFlowContext", "Lcom/okta/oauth2/DeviceAuthorizationFlow$Context;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Serializable
    public static final class SerializableResponse {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String deviceCode;
        private final int expiresIn;
        private final int interval;
        private final String userCode;
        private final String verificationUri;
        private final String verificationUriComplete;

        @SerialName("device_code")
        public static /* synthetic */ void getDeviceCode$oauth2_release$annotations() {
        }

        @SerialName("expires_in")
        public static /* synthetic */ void getExpiresIn$annotations() {
        }

        @SerialName("interval")
        public static /* synthetic */ void getInterval$oauth2_release$annotations() {
        }

        @SerialName("user_code")
        public static /* synthetic */ void getUserCode$annotations() {
        }

        @SerialName("verification_uri")
        public static /* synthetic */ void getVerificationUri$annotations() {
        }

        @SerialName("verification_uri_complete")
        public static /* synthetic */ void getVerificationUriComplete$annotations() {
        }

        /* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/DeviceAuthorizationFlow$SerializableResponse$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/okta/oauth2/DeviceAuthorizationFlow$SerializableResponse;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<SerializableResponse> serializer() {
                return DeviceAuthorizationFlow$SerializableResponse$$serializer.INSTANCE;
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public /* synthetic */ SerializableResponse(int i, @SerialName("verification_uri") String str, @SerialName("verification_uri_complete") String str2, @SerialName("device_code") String str3, @SerialName("user_code") String str4, @SerialName("interval") int i2, @SerialName("expires_in") int i3, SerializationConstructorMarker serializationConstructorMarker) {
            if (45 != (i & 45)) {
                PluginExceptionsKt.throwMissingFieldException(i, 45, DeviceAuthorizationFlow$SerializableResponse$$serializer.INSTANCE.getDescriptor());
            }
            this.verificationUri = str;
            if ((i & 2) == 0) {
                this.verificationUriComplete = null;
            } else {
                this.verificationUriComplete = str2;
            }
            this.deviceCode = str3;
            this.userCode = str4;
            if ((i & 16) == 0) {
                this.interval = 5;
            } else {
                this.interval = i2;
            }
            this.expiresIn = i3;
        }

        public SerializableResponse(String verificationUri, String str, String deviceCode, String userCode, int i, int i2) {
            Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
            Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
            Intrinsics.checkNotNullParameter(userCode, "userCode");
            this.verificationUri = verificationUri;
            this.verificationUriComplete = str;
            this.deviceCode = deviceCode;
            this.userCode = userCode;
            this.interval = i;
            this.expiresIn = i2;
        }

        @JvmStatic
        public static final void write$Self(SerializableResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeStringElement(serialDesc, 0, self.verificationUri);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.verificationUriComplete != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.verificationUriComplete);
            }
            output.encodeStringElement(serialDesc, 2, self.deviceCode);
            output.encodeStringElement(serialDesc, 3, self.userCode);
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.interval != 5) {
                output.encodeIntElement(serialDesc, 4, self.interval);
            }
            output.encodeIntElement(serialDesc, 5, self.expiresIn);
        }

        public /* synthetic */ SerializableResponse(String str, String str2, String str3, String str4, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? null : str2, str3, str4, (i3 & 16) != 0 ? 5 : i, i2);
        }

        public final String getVerificationUri() {
            return this.verificationUri;
        }

        public final String getVerificationUriComplete() {
            return this.verificationUriComplete;
        }

        /* JADX INFO: renamed from: getDeviceCode$oauth2_release, reason: from getter */
        public final String getDeviceCode() {
            return this.deviceCode;
        }

        public final String getUserCode() {
            return this.userCode;
        }

        /* JADX INFO: renamed from: getInterval$oauth2_release, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        public final int getExpiresIn() {
            return this.expiresIn;
        }

        public final Context asFlowContext() {
            return new Context(this.verificationUri, this.verificationUriComplete, this.userCode, this.expiresIn, this.deviceCode, this.interval);
        }
    }

    public final Function2<Long, Continuation<? super Unit>, Object> getDelayFunction$oauth2_release() {
        return this.delayFunction;
    }

    public final void setDelayFunction$oauth2_release(Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.delayFunction = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start(Map<String, String> map, String str, Continuation<? super OidcClientResult<Context>> continuation) {
        C13171 c13171;
        HttpUrl deviceAuthorizationEndpoint;
        if (continuation instanceof C13171) {
            c13171 = (C13171) continuation;
            if ((c13171.label & Integer.MIN_VALUE) != 0) {
                c13171.label -= Integer.MIN_VALUE;
            } else {
                c13171 = new C13171(continuation);
            }
        } else {
            c13171 = new C13171(continuation);
        }
        C13171 c13172 = c13171;
        Object objEndpointsOrNull = c13172.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13172.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            OidcClient oidcClient = this.oidcClient;
            c13172.L$0 = this;
            c13172.L$1 = map;
            c13172.L$2 = str;
            c13172.label = 1;
            objEndpointsOrNull = oidcClient.endpointsOrNull(c13172);
            if (objEndpointsOrNull != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEndpointsOrNull);
            return objEndpointsOrNull;
        }
        str = (String) c13172.L$2;
        map = (Map) c13172.L$1;
        this = (DeviceAuthorizationFlow) c13172.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (deviceAuthorizationEndpoint = oidcEndpoints.getDeviceAuthorizationEndpoint()) == null) {
            return this.oidcClient.endpointNotAvailableError();
        }
        FormBody.Builder builder = new FormBody.Builder(null, 1, null);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.add(entry.getKey(), entry.getValue());
        }
        builder.add("client_id", this.oidcClient.getConfiguration().getClientId()).add("scope", str);
        Request requestBuild = new Request.Builder().post(builder.build()).url(deviceAuthorizationEndpoint).build();
        OidcClient oidcClient2 = this.oidcClient;
        KSerializer<SerializableResponse> kSerializerSerializer = SerializableResponse.INSTANCE.serializer();
        AnonymousClass2 anonymousClass2 = new Function1<SerializableResponse, Context>() { // from class: com.okta.oauth2.DeviceAuthorizationFlow.start.2
            @Override // kotlin.jvm.functions.Function1
            public final Context invoke(SerializableResponse serializableResponse) {
                Intrinsics.checkNotNullParameter(serializableResponse, "serializableResponse");
                return serializableResponse.asFlowContext();
            }
        };
        c13172.L$0 = null;
        c13172.L$1 = null;
        c13172.L$2 = null;
        c13172.label = 2;
        Object objPerformRequest$default = NetworkUtilsKt.performRequest$default(oidcClient2, kSerializerSerializer, requestBuild, null, anonymousClass2, c13172, 4, null);
        return objPerformRequest$default == coroutine_suspended ? coroutine_suspended : objPerformRequest$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object start$default(DeviceAuthorizationFlow deviceAuthorizationFlow, Map map, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 2) != 0) {
            str = deviceAuthorizationFlow.oidcClient.getConfiguration().getDefaultScope();
        }
        return deviceAuthorizationFlow.start(map, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:34:0x0115  */
    /* JADX WARN: Code duplicated, block: B:37:0x011c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0127  */
    /* JADX WARN: Code duplicated, block: B:40:0x012a  */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x0148  */
    /* JADX WARN: Code duplicated, block: B:53:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0115 -> B:35:0x0116). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object resume(com.okta.oauth2.DeviceAuthorizationFlow.Context r18, kotlin.coroutines.Continuation<? super com.okta.authfoundation.client.OidcClientResult<com.okta.authfoundation.credential.Token>> r19) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okta.oauth2.DeviceAuthorizationFlow.resume(com.okta.oauth2.DeviceAuthorizationFlow$Context, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
