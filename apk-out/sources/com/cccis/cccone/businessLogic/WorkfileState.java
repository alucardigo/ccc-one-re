package com.cccis.cccone.businessLogic;

import androidx.lifecycle.MediatorLiveData;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileBusinessLogic.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/businessLogic/WorkfileState;", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "initialState", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileState extends MediatorLiveData<WorkFileModel> {
    public static final int $stable = 8;

    public WorkfileState(final WorkFile initialState, IWorkfileRepository workfileRepository) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        setValue(WorkFileModel.INSTANCE.fromWorkfile(initialState));
        addSource(workfileRepository.getWorkfileUpdated(), new WorkfileState$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.businessLogic.WorkfileState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileState._init_$lambda$0(initialState, this, (WorkFile) obj);
            }
        }));
    }

    static final Unit _init_$lambda$0(WorkFile workFile, WorkfileState workfileState, WorkFile workFile2) {
        if (Intrinsics.areEqual(workFile2.id, workFile.id)) {
            WorkFileModel.Companion companion = WorkFileModel.INSTANCE;
            Intrinsics.checkNotNull(workFile2);
            workfileState.setValue(companion.fromWorkfile(workFile2));
        }
        return Unit.INSTANCE;
    }
}
