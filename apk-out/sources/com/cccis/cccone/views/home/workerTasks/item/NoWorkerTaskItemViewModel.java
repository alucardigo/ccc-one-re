package com.cccis.cccone.views.home.workerTasks.item;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkerTaskItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/home/workerTasks/item/NoWorkerTaskItemViewModel;", "Lcom/cccis/cccone/views/home/workerTasks/item/IWorkerTaskItemViewModel;", "displayText", "", "id", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getDisplayText", "()Ljava/lang/String;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoWorkerTaskItemViewModel implements IWorkerTaskItemViewModel {
    public static final int $stable = 0;
    private final String displayText;
    private final Long id;

    /* JADX WARN: Multi-variable type inference failed */
    public NoWorkerTaskItemViewModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public NoWorkerTaskItemViewModel(String displayText, Long l) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.displayText = displayText;
        this.id = l;
    }

    public /* synthetic */ NoWorkerTaskItemViewModel(String str, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "No tasks assigned" : str, (i & 2) != 0 ? -1L : l);
    }

    @Override // com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel
    public String getDisplayText() {
        return this.displayText;
    }

    @Override // com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel
    public Long getId() {
        return this.id;
    }
}
