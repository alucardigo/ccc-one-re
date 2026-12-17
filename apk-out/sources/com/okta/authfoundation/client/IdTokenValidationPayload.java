package com.okta.authfoundation.client;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: IdTokenValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 +2\u00020\u0001:\u0002*+Bi\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eBI\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ!\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)HÇ\u0001R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0013R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010\u0013¨\u0006,"}, d2 = {"Lcom/okta/authfoundation/client/IdTokenValidationPayload;", "", "seen1", "", "iss", "", "aud", "exp", "iat", "nonce", "authTime", "sub", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getAud$annotations", "()V", "getAud", "()Ljava/lang/String;", "getAuthTime$annotations", "getAuthTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExp$annotations", "getExp", "()I", "getIat$annotations", "getIat", "getIss$annotations", "getIss", "getNonce$annotations", "getNonce", "getSub$annotations", "getSub", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Serializable
public final class IdTokenValidationPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String aud;
    private final Integer authTime;
    private final int exp;
    private final int iat;
    private final String iss;
    private final String nonce;
    private final String sub;

    @SerialName("aud")
    public static /* synthetic */ void getAud$annotations() {
    }

    @SerialName("auth_time")
    public static /* synthetic */ void getAuthTime$annotations() {
    }

    @SerialName("exp")
    public static /* synthetic */ void getExp$annotations() {
    }

    @SerialName("iat")
    public static /* synthetic */ void getIat$annotations() {
    }

    @SerialName("iss")
    public static /* synthetic */ void getIss$annotations() {
    }

    @SerialName("nonce")
    public static /* synthetic */ void getNonce$annotations() {
    }

    @SerialName("sub")
    public static /* synthetic */ void getSub$annotations() {
    }

    /* JADX INFO: compiled from: IdTokenValidator.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/okta/authfoundation/client/IdTokenValidationPayload$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/okta/authfoundation/client/IdTokenValidationPayload;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<IdTokenValidationPayload> serializer() {
            return IdTokenValidationPayload$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ IdTokenValidationPayload(int i, @SerialName("iss") String str, @SerialName("aud") String str2, @SerialName("exp") int i2, @SerialName("iat") int i3, @SerialName("nonce") String str3, @SerialName("auth_time") Integer num, @SerialName("sub") String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, IdTokenValidationPayload$$serializer.INSTANCE.getDescriptor());
        }
        this.iss = str;
        this.aud = str2;
        this.exp = i2;
        this.iat = i3;
        if ((i & 16) == 0) {
            this.nonce = null;
        } else {
            this.nonce = str3;
        }
        if ((i & 32) == 0) {
            this.authTime = null;
        } else {
            this.authTime = num;
        }
        if ((i & 64) == 0) {
            this.sub = null;
        } else {
            this.sub = str4;
        }
    }

    public IdTokenValidationPayload(String iss, String aud, int i, int i2, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(iss, "iss");
        Intrinsics.checkNotNullParameter(aud, "aud");
        this.iss = iss;
        this.aud = aud;
        this.exp = i;
        this.iat = i2;
        this.nonce = str;
        this.authTime = num;
        this.sub = str2;
    }

    @JvmStatic
    public static final void write$Self(IdTokenValidationPayload self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.iss);
        output.encodeStringElement(serialDesc, 1, self.aud);
        output.encodeIntElement(serialDesc, 2, self.exp);
        output.encodeIntElement(serialDesc, 3, self.iat);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.nonce != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.nonce);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.authTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.authTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.sub == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.sub);
    }

    public /* synthetic */ IdTokenValidationPayload(String str, String str2, int i, int i2, String str3, Integer num, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : num, (i3 & 64) != 0 ? null : str4);
    }

    public final String getIss() {
        return this.iss;
    }

    public final String getAud() {
        return this.aud;
    }

    public final int getExp() {
        return this.exp;
    }

    public final int getIat() {
        return this.iat;
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final Integer getAuthTime() {
        return this.authTime;
    }

    public final String getSub() {
        return this.sub;
    }
}
