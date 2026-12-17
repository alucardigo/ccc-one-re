package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: QuickNavSettingModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fj\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "<init>", "(Ljava/lang/String;I)V", "Scan", "FastID", "KPIs", EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, "MyPay", "Invoices", "getId", "()Ljava/lang/Integer;", "getTitle", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum QuickNavSettingType implements Identifiable<Integer> {
    Scan,
    FastID,
    KPIs,
    Diagnostics,
    MyPay,
    Invoices;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: QuickNavSettingModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickNavSettingType.values().length];
            try {
                iArr[QuickNavSettingType.Scan.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickNavSettingType.FastID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuickNavSettingType.KPIs.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuickNavSettingType.Diagnostics.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuickNavSettingType.MyPay.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuickNavSettingType.Invoices.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<QuickNavSettingType> getEntries() {
        return $ENTRIES;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    /* JADX INFO: renamed from: getId */
    public Integer getValue() {
        return Integer.valueOf(ordinal());
    }

    public final String getTitle() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Scan";
            case 2:
                return EventNames.Categories.EVENT_CATEGORY_FASTID;
            case 3:
                return "KPIs";
            case 4:
                return EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS;
            case 5:
                return "My Pay";
            case 6:
                return "Invoice";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
