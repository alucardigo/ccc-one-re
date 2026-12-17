package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.xrfmobile.core.serialization.IntEnumSerializer;
import kotlin.Metadata;

/* JADX INFO: compiled from: StampUnitOfMeasure.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasureSerializer;", "Lcom/cccis/cccone/xrfmobile/core/serialization/IntEnumSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;", "<init>", "()V", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StampUnitOfMeasureSerializer extends IntEnumSerializer<StampUnitOfMeasure> {
    public static final StampUnitOfMeasureSerializer INSTANCE = new StampUnitOfMeasureSerializer();

    private StampUnitOfMeasureSerializer() {
        super("StampUnitOfMeasure", StampUnitOfMeasure.values());
    }
}
