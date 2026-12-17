package com.cccis.cccone.views.home.home_main.whatsNew;

import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.framework.ui.BulletedListItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;Lcom/cccis/cccone/permissions/PermissionUtil;)V", "isEstimatingOnly", "", "whatsNewItemModels", "", "Lcom/cccis/framework/ui/BulletedListItem;", "getWhatsNewItemModels", "()Ljava/util/List;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WhatsNewViewModel extends TileViewModel {
    public static final int BULLET_LEFT_MARGIN_DP = 15;
    public static final float BULLET_SIZE_SP = 15.0f;
    public static final int TEXT_LEFT_MARGIN_DP = 12;
    public static final float TEXT_SIZE_SP = 13.0f;
    private final boolean isEstimatingOnly;
    private final List<BulletedListItem> whatsNewItemModels;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final BulletedListItem.Indentation INDENTATION = BulletedListItem.Indentation.FIRST;
    private static final int BULLET_COLOR_REF = R.color.secondaryPurple;

    @Inject
    public WhatsNewViewModel(AppViewModel appVM, BuildSheetUtil buildSheetUtil, PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        boolean z = appVM.getRepairer().isEstimatingOnly;
        this.isEstimatingOnly = z;
        ArrayList arrayList = new ArrayList();
        if (permissionUtil.isTimeClockAvailable()) {
            arrayList.add("Timecard");
        }
        arrayList.add("Fusion Camera");
        if (!appVM.isUserTechnician()) {
            if (permissionUtil.getDoesUserHaveInvoiceAccess()) {
                arrayList.add("Scan Invoice");
            }
            if (permissionUtil.isMyPayAvailable() && !z) {
                arrayList.add("My Pay");
            }
            arrayList.add("My Account");
            arrayList.add("Predict Total Loss");
        } else {
            if (permissionUtil.isMyPayAvailable() && !z) {
                arrayList.add("My Pay");
            }
            arrayList.add("My Account");
            arrayList.add("Push Notifications for Tasks");
        }
        this.whatsNewItemModels = WhatsNewViewModelKt.toBulletedItemList(arrayList);
    }

    public final List<BulletedListItem> getWhatsNewItemModels() {
        return this.whatsNewItemModels;
    }

    /* JADX INFO: compiled from: WhatsNewViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewModel$Companion;", "", "<init>", "()V", "INDENTATION", "Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "getINDENTATION", "()Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "BULLET_COLOR_REF", "", "getBULLET_COLOR_REF", "()I", "TEXT_SIZE_SP", "", "TEXT_LEFT_MARGIN_DP", "BULLET_LEFT_MARGIN_DP", "BULLET_SIZE_SP", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BulletedListItem.Indentation getINDENTATION() {
            return WhatsNewViewModel.INDENTATION;
        }

        public final int getBULLET_COLOR_REF() {
            return WhatsNewViewModel.BULLET_COLOR_REF;
        }
    }
}
