package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zziv<FieldDescriptorType> extends zziw<FieldDescriptorType, Object> {
    zziv(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final void zzdp() {
        if (!isImmutable()) {
            for (int i = 0; i < zzhx(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryZzbv = zzbv(i);
                if (((zzgk) entryZzbv.getKey()).zzfu()) {
                    entryZzbv.setValue(Collections.unmodifiableList((List) entryZzbv.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : zzhy()) {
                if (((zzgk) entry.getKey()).zzfu()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzdp();
    }
}
