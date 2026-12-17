package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.xrfmobile.core.date.LocalDateTimeUtil;
import com.cccis.cccone.xrfmobile.core.number.NumberFormatter;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.LocalTimeKt;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UnicodeKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DiagnosticTroubleCode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BM\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\rBW\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0002\u0010\u0012J\u0006\u0010%\u001a\u00020\u0005J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00060"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;", "", "<init>", "()V", "code", "", "description", "type", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;", "providerAnnotation", "stampValue", "stampUnitOfMeasure", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getType", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;", "setType", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;)V", "getProviderAnnotation", "setProviderAnnotation", "getStampValue", "setStampValue", "getStampUnitOfMeasure", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;", "setStampUnitOfMeasure", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;)V", "createStampDisplayString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class DiagnosticTroubleCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String code;
    private String description;
    private String providerAnnotation;
    private StampUnitOfMeasure stampUnitOfMeasure;
    private String stampValue;
    private DTCType type;

    /* JADX INFO: compiled from: DiagnosticTroubleCode.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StampUnitOfMeasure.values().length];
            try {
                iArr[StampUnitOfMeasure.DATETIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StampUnitOfMeasure.MILES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StampUnitOfMeasure.KILOMETERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StampUnitOfMeasure.KEYCYCLES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StampUnitOfMeasure.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: DiagnosticTroubleCode.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DiagnosticTroubleCode> serializer() {
            return DiagnosticTroubleCode$$serializer.INSTANCE;
        }
    }

    public DiagnosticTroubleCode() {
        this.code = "";
        this.description = "";
    }

    public /* synthetic */ DiagnosticTroubleCode(int i, String str, String str2, DTCType dTCType, String str3, String str4, StampUnitOfMeasure stampUnitOfMeasure, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.code = "";
        } else {
            this.code = str;
        }
        if ((i & 2) == 0) {
            this.description = "";
        } else {
            this.description = str2;
        }
        if ((i & 4) == 0) {
            this.type = null;
        } else {
            this.type = dTCType;
        }
        if ((i & 8) == 0) {
            this.providerAnnotation = null;
        } else {
            this.providerAnnotation = str3;
        }
        if ((i & 16) == 0) {
            this.stampValue = null;
        } else {
            this.stampValue = str4;
        }
        if ((i & 32) == 0) {
            this.stampUnitOfMeasure = null;
        } else {
            this.stampUnitOfMeasure = stampUnitOfMeasure;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(DiagnosticTroubleCode self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.code, "")) {
            output.encodeStringElement(serialDesc, 0, self.code);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.description, "")) {
            output.encodeStringElement(serialDesc, 1, self.description);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.type != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, DTCTypeSerializer.INSTANCE, self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.providerAnnotation != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.providerAnnotation);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.stampValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.stampValue);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.stampUnitOfMeasure == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, StampUnitOfMeasureSerializer.INSTANCE, self.stampUnitOfMeasure);
    }

    public final String getCode() {
        return this.code;
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final DTCType getType() {
        return this.type;
    }

    public final void setType(DTCType dTCType) {
        this.type = dTCType;
    }

    public final String getProviderAnnotation() {
        return this.providerAnnotation;
    }

    public final void setProviderAnnotation(String str) {
        this.providerAnnotation = str;
    }

    public final String getStampValue() {
        return this.stampValue;
    }

    public final void setStampValue(String str) {
        this.stampValue = str;
    }

    public final StampUnitOfMeasure getStampUnitOfMeasure() {
        return this.stampUnitOfMeasure;
    }

    public final void setStampUnitOfMeasure(StampUnitOfMeasure stampUnitOfMeasure) {
        this.stampUnitOfMeasure = stampUnitOfMeasure;
    }

    public /* synthetic */ DiagnosticTroubleCode(String str, String str2, DTCType dTCType, String str3, String str4, StampUnitOfMeasure stampUnitOfMeasure, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : dTCType, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : stampUnitOfMeasure);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticTroubleCode(String code, String description, DTCType dTCType, String str, String str2, StampUnitOfMeasure stampUnitOfMeasure) {
        this();
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(description, "description");
        this.code = code;
        this.description = description;
        this.type = dTCType;
        this.providerAnnotation = str;
        this.stampValue = str2;
        this.stampUnitOfMeasure = stampUnitOfMeasure;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createStampDisplayString$lambda$0$0(DateTimeFormatBuilder.WithDateTime Format) {
        Intrinsics.checkNotNullParameter(Format, "$this$Format");
        UnicodeKt.byUnicodePattern(Format, "uuuu-MM-dd'T'HH:mm:ss.SSS'Z'");
        return Unit.INSTANCE;
    }

    public final String createStampDisplayString() {
        StampUnitOfMeasure stampUnitOfMeasure = this.stampUnitOfMeasure;
        int i = stampUnitOfMeasure == null ? -1 : WhenMappings.$EnumSwitchMapping$0[stampUnitOfMeasure.ordinal()];
        if (i != -1) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    String str = this.stampValue;
                    if (str != null) {
                        return new NumberFormatter().format(Double.parseDouble(str), "#,###", 7);
                    }
                    return "";
                }
                if (i != 4) {
                    if (i == 5) {
                        return "";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String str2 = this.stampValue;
                StampUnitOfMeasure stampUnitOfMeasure2 = this.stampUnitOfMeasure;
                Intrinsics.checkNotNull(stampUnitOfMeasure2);
                return str2 + ServerSentEventKt.SPACE + stampUnitOfMeasure2.getDescription();
            }
            try {
                String str3 = this.stampValue;
                if (str3 != null) {
                    LocalDateTime localDateTime = LocalDateTime.INSTANCE.parse(str3, LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticTroubleCode$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DiagnosticTroubleCode.createStampDisplayString$lambda$0$0((DateTimeFormatBuilder.WithDateTime) obj);
                        }
                    }));
                    DateTimeFormat<LocalDateTime> standardDateFormat = LocalDateTimeUtil.INSTANCE.getStandardDateFormat(true);
                    DateTimeFormat<LocalTime> standardTimeFormat = LocalDateTimeUtil.INSTANCE.getStandardTimeFormat();
                    return LocalDateTimeKt.format(localDateTime, standardDateFormat) + ServerSentEventKt.SPACE + LocalTimeKt.format(localDateTime.getTime(), standardTimeFormat);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Failed to parse stamp unit of measure date time to string.  " + this.stampValue, e);
            }
        }
        return "";
    }
}
