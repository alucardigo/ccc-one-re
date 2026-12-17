package com.cccis.cccone.views.workFile.areas.totalLoss;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction;
import com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossViewModel;", "Landroidx/lifecycle/ViewModel;", "workfileVM", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "shouldShowPTLButton", "", "workfileId", "", "getWorkfileId", "()J", "resultViewModel", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossResultViewModel;", "getResultViewModel", "()Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossResultViewModel;", "setResultViewModel", "(Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossResultViewModel;)V", "setJumpstartAvailable", "", "jumpstartAvailable", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalLossViewModel extends ViewModel {
    public static final int $stable = 8;
    private TotalLossResultViewModel resultViewModel;
    private final boolean shouldShowPTLButton;
    private final long workfileId;
    private final WorkfileViewModel workfileVM;

    public TotalLossViewModel(WorkfileViewModel workfileVM) {
        Intrinsics.checkNotNullParameter(workfileVM, "workfileVM");
        this.workfileVM = workfileVM;
        this.shouldShowPTLButton = workfileVM.shouldShowPTLButton();
        this.workfileId = workfileVM.getId();
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final TotalLossResultViewModel getResultViewModel() {
        return this.resultViewModel;
    }

    public final void setResultViewModel(TotalLossResultViewModel totalLossResultViewModel) {
        this.resultViewModel = totalLossResultViewModel;
    }

    public final void setJumpstartAvailable(boolean jumpstartAvailable) {
        if (this.shouldShowPTLButton) {
            TotalLossPrediction totalLossPrediction = this.workfileVM.getTotalLossPrediction();
            if (totalLossPrediction == null) {
                throw new IllegalArgumentException(("TotalLossPrediction is null for workfile " + this.workfileVM.getId() + " while PTL button is shown.").toString());
            }
            this.resultViewModel = new TotalLossResultViewModel(totalLossPrediction, jumpstartAvailable, null, 4, null);
            return;
        }
        TracerKt.getTracerX().traceWarning("Workfile# " + this.workfileVM.getId() + " - PTL Button is not available, skipping TotalLossResultViewModel initialization.");
    }
}
