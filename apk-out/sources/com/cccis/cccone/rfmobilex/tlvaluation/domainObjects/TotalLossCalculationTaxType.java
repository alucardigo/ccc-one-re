package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: TotalLossCalculationTaxType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "MANUAL", "NONE", "AUTOTAX", "toDisplayText", "", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum TotalLossCalculationTaxType {
    INDIVIDUAL,
    MANUAL,
    NONE,
    AUTOTAX;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossCalculationTaxType._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: TotalLossCalculationTaxType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TotalLossCalculationTaxType.values().length];
            try {
                iArr[TotalLossCalculationTaxType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TotalLossCalculationTaxType.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TotalLossCalculationTaxType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TotalLossCalculationTaxType.AUTOTAX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<TotalLossCalculationTaxType> getEntries() {
        return $ENTRIES;
    }

    public final String toDisplayText() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "User Tax Rate";
        }
        if (i == 2) {
            return "Manual";
        }
        if (i == 3) {
            return "None";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "Auto Tax";
    }

    /* JADX INFO: compiled from: TotalLossCalculationTaxType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType$Companion;", "", "<init>", "()V", "fromCode", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "code", "", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) TotalLossCalculationTaxType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<TotalLossCalculationTaxType> serializer() {
            return get$cachedSerializer();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final TotalLossCalculationTaxType fromCode(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            int iHashCode = code.hashCode();
            if (iHashCode == 65) {
                if (code.equals("A")) {
                    return TotalLossCalculationTaxType.AUTOTAX;
                }
                return null;
            }
            switch (iHashCode) {
                case 77:
                    if (code.equals("M")) {
                        return TotalLossCalculationTaxType.MANUAL;
                    }
                    return null;
                case 78:
                    if (code.equals("N")) {
                        return TotalLossCalculationTaxType.NONE;
                    }
                    return null;
                case 79:
                    if (code.equals("O")) {
                        return TotalLossCalculationTaxType.INDIVIDUAL;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType", values(), new String[]{"INDIVIDUAL", "MANUAL", "NONE", "AUTOTAX"}, new Annotation[][]{null, null, null, null}, null);
    }
}
