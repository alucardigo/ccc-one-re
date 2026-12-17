package com.google.android.gms.internal.firebase_ml;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzi<FieldDescriptorType> extends zzzj<FieldDescriptorType, Object> {
    zzzi(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzj
    public final void zztm() {
        if (!isImmutable()) {
            for (int i = 0; i < zzwq(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryZzec = zzec(i);
                if (((zzwt) entryZzec.getKey()).zzuk()) {
                    entryZzec.setValue(Collections.unmodifiableList((List) entryZzec.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : zzwr()) {
                if (((zzwt) entry.getKey()).zzuk()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zztm();
    }
}
