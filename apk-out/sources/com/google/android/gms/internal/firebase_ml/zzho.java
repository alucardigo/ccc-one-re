package com.google.android.gms.internal.firebase_ml;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzho extends zzgq {
    private Object data;

    public zzho(Object obj) {
        super(zzhn.MEDIA_TYPE);
        this.data = zzml.checkNotNull(obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjq
    public final void writeTo(OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, zzfs()));
        boolean zZza = true;
        for (Map.Entry<String, Object> entry : zzix.zzf(this.data).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String strZzaq = zzjw.zzaq(entry.getKey());
                Class<?> cls = value.getClass();
                if ((value instanceof Iterable) || cls.isArray()) {
                    Iterator it = zzjs.zzi(value).iterator();
                    while (it.hasNext()) {
                        zZza = zza(zZza, bufferedWriter, strZzaq, it.next());
                    }
                } else {
                    zZza = zza(zZza, bufferedWriter, strZzaq, value);
                }
            }
        }
        bufferedWriter.flush();
    }

    private static boolean zza(boolean z, Writer writer, String str, Object obj) throws IOException {
        if (obj != null && !zzix.isNull(obj)) {
            if (z) {
                z = false;
            } else {
                writer.write("&");
            }
            writer.write(str);
            String strZzaq = zzjw.zzaq(obj instanceof Enum ? zzjd.zza((Enum<?>) obj).getName() : obj.toString());
            if (strZzaq.length() != 0) {
                writer.write("=");
                writer.write(strZzaq);
            }
        }
        return z;
    }
}
