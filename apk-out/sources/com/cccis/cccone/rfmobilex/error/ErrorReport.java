package com.cccis.cccone.rfmobilex.error;

import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import com.google.firebase.messaging.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: ErrorReport.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010By\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\u0006\u0010%\u001a\u00020\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003Jo\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0014\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0012HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010!\"\u0004\b\"\u0010#R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010!\"\u0004\b$\u0010#R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010!¨\u0006?"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "", "id", "", "machine", "user", "os", "message", "applicationVersion", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "isUploadRequired", "", "isDisplayRequired", "isCrash", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;ZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;ZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getMachine", "getUser", "getOs", "getMessage", "getApplicationVersion", "getCreatedDateTime$annotations", "()V", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "()Z", "setUploadRequired", "(Z)V", "setDisplayRequired", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$error", "$serializer", "Companion", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ErrorReport {
    private final String applicationVersion;
    private final LocalDateTime createdDateTime;
    private final String id;
    private final boolean isCrash;
    private boolean isDisplayRequired;
    private boolean isUploadRequired;
    private final String machine;
    private final String message;
    private final String os;
    private final String user;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.error.ErrorReport$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ErrorReport._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, String str, String str2, String str3, String str4, String str5, String str6, LocalDateTime localDateTime, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorReport.id;
        }
        if ((i & 2) != 0) {
            str2 = errorReport.machine;
        }
        if ((i & 4) != 0) {
            str3 = errorReport.user;
        }
        if ((i & 8) != 0) {
            str4 = errorReport.os;
        }
        if ((i & 16) != 0) {
            str5 = errorReport.message;
        }
        if ((i & 32) != 0) {
            str6 = errorReport.applicationVersion;
        }
        if ((i & 64) != 0) {
            localDateTime = errorReport.createdDateTime;
        }
        if ((i & 128) != 0) {
            z = errorReport.isUploadRequired;
        }
        if ((i & 256) != 0) {
            z2 = errorReport.isDisplayRequired;
        }
        if ((i & 512) != 0) {
            z3 = errorReport.isCrash;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        LocalDateTime localDateTime2 = localDateTime;
        boolean z6 = z;
        String str7 = str5;
        String str8 = str6;
        return errorReport.copy(str, str2, str3, str4, str7, str8, localDateTime2, z6, z4, z5);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCreatedDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsCrash() {
        return this.isCrash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMachine() {
        return this.machine;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsUploadRequired() {
        return this.isUploadRequired;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsDisplayRequired() {
        return this.isDisplayRequired;
    }

    public final ErrorReport copy(String id, String machine, String user, String os, String message, String applicationVersion, LocalDateTime createdDateTime, boolean isUploadRequired, boolean isDisplayRequired, boolean isCrash) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        return new ErrorReport(id, machine, user, os, message, applicationVersion, createdDateTime, isUploadRequired, isDisplayRequired, isCrash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorReport)) {
            return false;
        }
        ErrorReport errorReport = (ErrorReport) other;
        return Intrinsics.areEqual(this.id, errorReport.id) && Intrinsics.areEqual(this.machine, errorReport.machine) && Intrinsics.areEqual(this.user, errorReport.user) && Intrinsics.areEqual(this.os, errorReport.os) && Intrinsics.areEqual(this.message, errorReport.message) && Intrinsics.areEqual(this.applicationVersion, errorReport.applicationVersion) && Intrinsics.areEqual(this.createdDateTime, errorReport.createdDateTime) && this.isUploadRequired == errorReport.isUploadRequired && this.isDisplayRequired == errorReport.isDisplayRequired && this.isCrash == errorReport.isCrash;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.machine.hashCode()) * 31;
        String str = this.user;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.os.hashCode()) * 31) + this.message.hashCode()) * 31) + this.applicationVersion.hashCode()) * 31) + this.createdDateTime.hashCode()) * 31) + Boolean.hashCode(this.isUploadRequired)) * 31) + Boolean.hashCode(this.isDisplayRequired)) * 31) + Boolean.hashCode(this.isCrash);
    }

    public String toString() {
        return "ErrorReport(id=" + this.id + ", machine=" + this.machine + ", user=" + this.user + ", os=" + this.os + ", message=" + this.message + ", applicationVersion=" + this.applicationVersion + ", createdDateTime=" + this.createdDateTime + ", isUploadRequired=" + this.isUploadRequired + ", isDisplayRequired=" + this.isDisplayRequired + ", isCrash=" + this.isCrash + ")";
    }

    /* JADX INFO: compiled from: ErrorReport.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/ErrorReport$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ErrorReport> serializer() {
            return ErrorReport$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ErrorReport(int i, String str, String str2, String str3, String str4, String str5, String str6, LocalDateTime localDateTime, boolean z, boolean z2, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        if (58 != (i & 58)) {
            PluginExceptionsKt.throwMissingFieldException(i, 58, ErrorReport$$serializer.INSTANCE.getDescriptor());
        }
        this.id = (i & 1) == 0 ? Uuid.INSTANCE.random().toString() : str;
        this.machine = str2;
        if ((i & 4) == 0) {
            this.user = null;
        } else {
            this.user = str3;
        }
        this.os = str4;
        this.message = str5;
        this.applicationVersion = str6;
        if ((i & 64) == 0) {
            this.createdDateTime = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        } else {
            this.createdDateTime = localDateTime;
        }
        if ((i & 128) == 0) {
            this.isUploadRequired = false;
        } else {
            this.isUploadRequired = z;
        }
        if ((i & 256) == 0) {
            this.isDisplayRequired = false;
        } else {
            this.isDisplayRequired = z2;
        }
        if ((i & 512) == 0) {
            this.isCrash = false;
        } else {
            this.isCrash = z3;
        }
    }

    public ErrorReport(String id, String machine, String str, String os, String message, String applicationVersion, LocalDateTime createdDateTime, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        this.id = id;
        this.machine = machine;
        this.user = str;
        this.os = os;
        this.message = message;
        this.applicationVersion = applicationVersion;
        this.createdDateTime = createdDateTime;
        this.isUploadRequired = z;
        this.isDisplayRequired = z2;
        this.isCrash = z3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$error(ErrorReport self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, Uuid.INSTANCE.random().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.machine);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.user != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.user);
        }
        output.encodeStringElement(serialDesc, 3, self.os);
        output.encodeStringElement(serialDesc, 4, self.message);
        output.encodeStringElement(serialDesc, 5, self.applicationVersion);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.createdDateTime, DateTime_ExtKt.now(LocalDateTime.INSTANCE))) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.createdDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isUploadRequired) {
            output.encodeBooleanElement(serialDesc, 7, self.isUploadRequired);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.isDisplayRequired) {
            output.encodeBooleanElement(serialDesc, 8, self.isDisplayRequired);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.isCrash) {
            output.encodeBooleanElement(serialDesc, 9, self.isCrash);
        }
    }

    public /* synthetic */ ErrorReport(String str, String str2, String str3, String str4, String str5, String str6, LocalDateTime localDateTime, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Uuid.INSTANCE.random().toString() : str, str2, (i & 4) != 0 ? null : str3, str4, str5, str6, (i & 64) != 0 ? DateTime_ExtKt.now(LocalDateTime.INSTANCE) : localDateTime, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getMachine() {
        return this.machine;
    }

    public final String getUser() {
        return this.user;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final boolean isUploadRequired() {
        return this.isUploadRequired;
    }

    public final void setUploadRequired(boolean z) {
        this.isUploadRequired = z;
    }

    public final boolean isDisplayRequired() {
        return this.isDisplayRequired;
    }

    public final void setDisplayRequired(boolean z) {
        this.isDisplayRequired = z;
    }

    public final boolean isCrash() {
        return this.isCrash;
    }

    static final Unit toJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final String toJson() {
        Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.error.ErrorReport$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorReport.toJson$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        jsonJson$default.getSerializersModule();
        return jsonJson$default.encodeToString(INSTANCE.serializer(), this);
    }
}
