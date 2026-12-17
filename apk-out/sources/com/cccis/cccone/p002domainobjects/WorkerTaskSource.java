package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkerTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0013\b\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\rR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkerTaskSource;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "enumVal", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "Ljava/lang/Integer;", "RegularTaskForm", "NewAppointmentForm", "ContactCenter", "CarwiseAppointment", "getId", "()Ljava/lang/Integer;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkerTaskSource implements Identifiable<Integer> {
    RegularTaskForm(1),
    NewAppointmentForm(2),
    ContactCenter(3),
    CarwiseAppointment(4);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final Integer enumVal;

    public static EnumEntries<WorkerTaskSource> getEntries() {
        return $ENTRIES;
    }

    WorkerTaskSource(Integer num) {
        this.enumVal = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        Integer num = this.enumVal;
        return Integer.valueOf(num != null ? num.intValue() : 0);
    }
}
