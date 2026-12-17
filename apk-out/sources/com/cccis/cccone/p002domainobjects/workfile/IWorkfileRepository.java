package com.cccis.cccone.p002domainobjects.workfile;

import androidx.lifecycle.LiveData;
import com.cccis.cccone.p002domainobjects.WorkFile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkfileRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000bH&J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0015\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0016R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "", "workfileUpdated", "Landroidx/lifecycle/LiveData;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfileUpdated", "()Landroidx/lifecycle/LiveData;", "addWorkfile", "", "workfile", "async", "", "addWorkfileToBothCaches", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorkfileAsync", "workfileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorkfile", "preferCache", "clearWorkfile", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileRepository {
    void addWorkfile(WorkFile workfile, boolean async);

    Object addWorkfileToBothCaches(WorkFile workFile, Continuation<? super Unit> continuation);

    Object clearAll(Continuation<? super Unit> continuation);

    boolean clearWorkfile(long workfileId);

    WorkFile getWorkfile(long workfileId, boolean preferCache);

    Object getWorkfileAsync(long j, Continuation<? super WorkFile> continuation);

    LiveData<WorkFile> getWorkfileUpdated();

    /* JADX INFO: compiled from: IWorkfileRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void addWorkfile$default(IWorkfileRepository iWorkfileRepository, WorkFile workFile, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addWorkfile");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        iWorkfileRepository.addWorkfile(workFile, z);
    }

    static /* synthetic */ WorkFile getWorkfile$default(IWorkfileRepository iWorkfileRepository, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWorkfile");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return iWorkfileRepository.getWorkfile(j, z);
    }
}
