package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzet;
import com.google.android.gms.internal.vision.zzew;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzet<MessageType extends zzet<MessageType, BuilderType>, BuilderType extends zzew<MessageType, BuilderType>> implements zzic {
    protected int zzro = 0;

    @Override // com.google.android.gms.internal.vision.zzic
    public final zzfh zzdk() {
        try {
            zzfp zzfpVarZzaq = zzfh.zzaq(zzgf());
            zzb(zzfpVarZzaq.zzew());
            return zzfpVarZzaq.zzev();
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final byte[] toByteArray() {
        try {
            byte[] bArr = new byte[zzgf()];
            zzga zzgaVarZze = zzga.zze(bArr);
            zzb(zzgaVarZze);
            zzgaVarZze.zzfh();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    int zzdl() {
        throw new UnsupportedOperationException();
    }

    void zzae(int i) {
        throw new UnsupportedOperationException();
    }

    protected static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzgt.checkNotNull(iterable);
        if (iterable instanceof zzhj) {
            List<?> listZzgx = ((zzhj) iterable).zzgx();
            zzhj zzhjVar = (zzhj) list;
            int size = list.size();
            for (Object obj : listZzgx) {
                if (obj == null) {
                    int size2 = zzhjVar.size() - size;
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    for (int size3 = zzhjVar.size() - 1; size3 >= size; size3--) {
                        zzhjVar.remove(size3);
                    }
                    throw new NullPointerException(string);
                }
                if (obj instanceof zzfh) {
                    zzhjVar.zzc((zzfh) obj);
                } else {
                    zzhjVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzio) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size4 = list.size();
        for (T t : iterable) {
            if (t == null) {
                int size5 = list.size() - size4;
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Element at index ");
                sb2.append(size5);
                sb2.append(" is null.");
                String string2 = sb2.toString();
                for (int size6 = list.size() - 1; size6 >= size4; size6--) {
                    list.remove(size6);
                }
                throw new NullPointerException(string2);
            }
            list.add(t);
        }
    }
}
