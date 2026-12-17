package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import androidx.compose.ui.focus.FocusState;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestCommentsVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestCommentsVM;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "isRequired", "initialText", "", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLjava/lang/String;)V", "updateFocus", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/compose/ui/focus/FocusState;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestCommentsVM extends PayChangeRequestFieldVM {
    public static final int $stable = 8;

    public PayChangeRequestCommentsVM() {
        this(null, false, false, false, false, null, 63, null);
    }

    public /* synthetic */ PayChangeRequestCommentsVM(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PayChangeRequestFieldType.COMMENT : payChangeRequestFieldType, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeRequestCommentsVM(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        super(type, z, z2, z3, z4, 1000);
        Intrinsics.checkNotNullParameter(type, "type");
        setText(str == null ? "" : str);
    }

    public final void updateFocus(FocusState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setFocused(state.isFocused());
    }
}
