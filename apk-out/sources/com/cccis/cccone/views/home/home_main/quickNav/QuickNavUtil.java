package com.cccis.cccone.views.home.home_main.quickNav;

import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingModel;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingType;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavUtil;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickNavUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: QuickNavUtil.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavUtil$Companion;", "", "<init>", "()V", "configureSettingItems", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingModel;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: QuickNavUtil.kt */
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
                    iArr[QuickNavSettingType.Diagnostics.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[QuickNavSettingType.MyPay.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[QuickNavSettingType.KPIs.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[QuickNavSettingType.Invoices.ordinal()] = 6;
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

        public final void configureSettingItems(List<QuickNavSettingModel> items, PermissionUtil permissionUtil) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
            for (QuickNavSettingModel quickNavSettingModel : items) {
                switch (WhenMappings.$EnumSwitchMapping$0[quickNavSettingModel.getType().ordinal()]) {
                    case 1:
                        quickNavSettingModel.setEnabled(permissionUtil.getUserCanVinScan());
                        break;
                    case 2:
                        quickNavSettingModel.setAvailable(permissionUtil.getIsFastIdEnabled());
                        break;
                    case 3:
                        quickNavSettingModel.setAvailable(permissionUtil.getIsDiagnosticDashboardAllowed());
                        break;
                    case 4:
                        quickNavSettingModel.setAvailable(permissionUtil.isMyPayAvailable());
                        break;
                    case 5:
                        quickNavSettingModel.setAvailable(permissionUtil.getIsKpiAvailable());
                        quickNavSettingModel.setEnabled(permissionUtil.getIsKpiEnabled());
                        break;
                    case 6:
                        quickNavSettingModel.setEnabled(permissionUtil.getDoesUserHaveInvoiceAccess());
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
    }
}
