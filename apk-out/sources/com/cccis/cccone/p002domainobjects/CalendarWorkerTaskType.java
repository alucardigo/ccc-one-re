package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: CalendarEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/domainobjects/CalendarWorkerTaskType;", "", "<init>", "()V", "id", "", "getId", "()I", "setId", "(I)V", "workerTaskTypeDefinitionID", "getWorkerTaskTypeDefinitionID", "()Ljava/lang/Integer;", "setWorkerTaskTypeDefinitionID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CalendarWorkerTaskType {
    private int id;
    private Integer workerTaskTypeDefinitionID;

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final Integer getWorkerTaskTypeDefinitionID() {
        return this.workerTaskTypeDefinitionID;
    }

    public final void setWorkerTaskTypeDefinitionID(Integer num) {
        this.workerTaskTypeDefinitionID = num;
    }
}
