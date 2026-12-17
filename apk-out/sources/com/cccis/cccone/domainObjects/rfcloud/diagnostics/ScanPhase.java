package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import androidx.core.os.EnvironmentCompat;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: ScanPhase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "UnsupportedType", "PreRepair", "InProcess", "PostRepair", Strings.UNKNOWN_STRING, "searchFlag", "getSearchFlag", "()I", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = ScanPhaseSerializer.class)
public enum ScanPhase implements RawRepresentable<Integer> {
    UnsupportedType(-1),
    PreRepair(0),
    InProcess(1),
    PostRepair(2),
    Unknown(3);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ScanPhase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanPhase.values().length];
            try {
                iArr[ScanPhase.PreRepair.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanPhase.InProcess.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanPhase.PostRepair.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScanPhase.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScanPhase.UnsupportedType.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ScanPhase> getEntries() {
        return $ENTRIES;
    }

    ScanPhase(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    public final int getSearchFlag() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 4;
                }
                if (i == 4) {
                    return 8;
                }
                if (i == 5) {
                    return 0;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return i2;
    }

    /* JADX INFO: compiled from: ScanPhase.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase$Companion;", "", "<init>", "()V", "tryParse", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "stringValue", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ScanPhase> serializer() {
            return ScanPhaseSerializer.INSTANCE;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ScanPhase tryParse(String stringValue) {
            if (stringValue == null) {
                return null;
            }
            String lowerCase = stringValue.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1802256339:
                    if (lowerCase.equals("postrepair")) {
                        return ScanPhase.PostRepair;
                    }
                    break;
                case -950531088:
                    if (lowerCase.equals("prerepair")) {
                        return ScanPhase.PreRepair;
                    }
                    break;
                case -284840886:
                    if (lowerCase.equals(EnvironmentCompat.MEDIA_UNKNOWN)) {
                        return ScanPhase.Unknown;
                    }
                    break;
                case 1616899498:
                    if (lowerCase.equals("inprocess")) {
                        return ScanPhase.InProcess;
                    }
                    break;
            }
            TracerKt.getTracerX().traceError("An error occurred while parsing scan phase.", new CCCException("Failed to convert " + stringValue + " to ScanPhase enum.", null, 2, null));
            return null;
        }
    }
}
