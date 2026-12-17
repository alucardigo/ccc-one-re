package com.cccis.cccone.app.ui.compose.component;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/TwoLayerCCCBottomSheetScaffoldState;", "", "firstBottomSheetState", "Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState;", "secondBottomSheetState", "<init>", "(Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState;Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState;)V", "getFirstBottomSheetState", "()Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState;", "getSecondBottomSheetState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TwoLayerCCCBottomSheetScaffoldState {
    public static final int $stable = 0;
    private final CCCBottomSheetState firstBottomSheetState;
    private final CCCBottomSheetState secondBottomSheetState;

    public TwoLayerCCCBottomSheetScaffoldState(CCCBottomSheetState firstBottomSheetState, CCCBottomSheetState secondBottomSheetState) {
        Intrinsics.checkNotNullParameter(firstBottomSheetState, "firstBottomSheetState");
        Intrinsics.checkNotNullParameter(secondBottomSheetState, "secondBottomSheetState");
        this.firstBottomSheetState = firstBottomSheetState;
        this.secondBottomSheetState = secondBottomSheetState;
    }

    public final CCCBottomSheetState getFirstBottomSheetState() {
        return this.firstBottomSheetState;
    }

    public final CCCBottomSheetState getSecondBottomSheetState() {
        return this.secondBottomSheetState;
    }
}
