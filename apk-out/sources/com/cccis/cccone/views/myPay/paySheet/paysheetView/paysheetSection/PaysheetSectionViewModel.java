package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetSection;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowViewModelBase;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PaysheetSectionViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001%BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010#\u001a\u00020$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetSection/PaysheetSectionViewModel;", "", "id", "", LinkHeader.Parameters.Title, "", "isWorksheet", "", "initialItems", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetRowViewModelBase;", "vehicleDetails", TypedValues.CycleType.S_WAVE_PHASE, "isOtherSection", "<init>", "(ILjava/lang/String;ZLandroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "()Z", "getVehicleDetails", "getPhase", FirebaseAnalytics.Param.ITEMS, "getItems", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_itemsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "itemsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getItemsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_isExpanded", "isExpanded", "toggleExpanded", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PaysheetSectionViewModel {
    private final MutableStateFlow<Boolean> _isExpanded;
    private final MutableStateFlow<SnapshotStateList<PaysheetRowViewModelBase>> _itemsFlow;
    private final int id;
    private final boolean isOtherSection;
    private final boolean isWorksheet;
    private final SnapshotStateList<PaysheetRowViewModelBase> items;
    private final String phase;
    private final String title;
    private final String vehicleDetails;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int otherPayRequestSectionId = -572722007;
    private static final String otherPayRequestTitle = "Other pay requests";

    public PaysheetSectionViewModel(int i, String title, boolean z, SnapshotStateList<PaysheetRowViewModelBase> initialItems, String str, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(initialItems, "initialItems");
        this.id = i;
        this.title = title;
        this.isWorksheet = z;
        this.vehicleDetails = str;
        this.phase = str2;
        this.isOtherSection = z2;
        this.items = initialItems;
        this._itemsFlow = StateFlowKt.MutableStateFlow(initialItems);
        this._isExpanded = StateFlowKt.MutableStateFlow(true);
    }

    public /* synthetic */ PaysheetSectionViewModel(int i, String str, boolean z, SnapshotStateList snapshotStateList, String str2, String str3, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, z, snapshotStateList, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? false : z2);
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isWorksheet, reason: from getter */
    public final boolean getIsWorksheet() {
        return this.isWorksheet;
    }

    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }

    public final String getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: isOtherSection, reason: from getter */
    public final boolean getIsOtherSection() {
        return this.isOtherSection;
    }

    public final SnapshotStateList<PaysheetRowViewModelBase> getItems() {
        return this.items;
    }

    public final StateFlow<List<PaysheetRowViewModelBase>> getItemsFlow() {
        return this._itemsFlow;
    }

    public final StateFlow<Boolean> isExpanded() {
        return this._isExpanded;
    }

    public final void toggleExpanded() {
        this._isExpanded.setValue(Boolean.valueOf(!isExpanded().getValue().booleanValue()));
    }

    /* JADX INFO: compiled from: PaysheetSectionViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetSection/PaysheetSectionViewModel$Companion;", "", "<init>", "()V", "otherPayRequestSectionId", "", "getOtherPayRequestSectionId", "()I", "otherPayRequestTitle", "", "getOtherPayRequestTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getOtherPayRequestSectionId() {
            return PaysheetSectionViewModel.otherPayRequestSectionId;
        }

        public final String getOtherPayRequestTitle() {
            return PaysheetSectionViewModel.otherPayRequestTitle;
        }
    }
}
