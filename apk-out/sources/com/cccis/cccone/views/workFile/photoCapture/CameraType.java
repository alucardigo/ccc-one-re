package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "enumVal", "<init>", "(Ljava/lang/String;II)V", "Normal", "FastPhoto", "FusionAI", "getId", "()Ljava/lang/Integer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CameraType implements Identifiable<Integer> {
    Normal(1),
    FastPhoto(2),
    FusionAI(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int enumVal;

    public static EnumEntries<CameraType> getEntries() {
        return $ENTRIES;
    }

    CameraType(int i) {
        this.enumVal = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.enumVal);
    }
}
