package com.cccis.cccone.views.myPay.shared;

import com.cccis.cccone.views.myPay.paySheet.NavPaths;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayWebLinkViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "", "<init>", "(Ljava/lang/String;I)V", "SSN", "TaxWitholdings", "PayPreference", NavPaths.PayHistory, "TaxDocuments", "ContractorSetup", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MyPayCheckComponentType {
    SSN,
    TaxWitholdings,
    PayPreference,
    PayHistory,
    TaxDocuments,
    ContractorSetup;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<MyPayCheckComponentType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: MyPayWebLinkViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType$Companion;", "", "<init>", "()V", "toName", "", "type", "Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MyPayWebLinkViewModel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MyPayCheckComponentType.values().length];
                try {
                    iArr[MyPayCheckComponentType.SSN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MyPayCheckComponentType.TaxWitholdings.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MyPayCheckComponentType.PayPreference.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MyPayCheckComponentType.PayHistory.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MyPayCheckComponentType.TaxDocuments.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MyPayCheckComponentType.ContractorSetup.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String toName(MyPayCheckComponentType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    return "Social Security Number";
                case 2:
                    return "Tax Withholdings";
                case 3:
                    return "Pay Preference";
                case 4:
                    return "Pay History";
                case 5:
                    return "Tax Documents";
                case 6:
                    return "Contractor Setup";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
