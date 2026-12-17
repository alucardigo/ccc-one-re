package com.cccis.cccone.views.workFile;

import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: AcquireWorkfileViewModelEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/AcquireWorkfileViewModelEvent;", "", "<init>", "()V", "currentState", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getCurrentState", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setCurrentState", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AcquireWorkfileViewModelEvent {
    public static final int $stable = 8;
    private WorkfileViewModel currentState;

    public final WorkfileViewModel getCurrentState() {
        return this.currentState;
    }

    public final void setCurrentState(WorkfileViewModel workfileViewModel) {
        this.currentState = workfileViewModel;
    }
}
