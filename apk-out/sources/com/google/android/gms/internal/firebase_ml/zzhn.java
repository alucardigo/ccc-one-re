package com.google.android.gms.internal.firebase_ml;

import androidx.browser.trusted.sharing.ShareTarget;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhn implements zzjm {
    public static final String MEDIA_TYPE = new zzgz(ShareTarget.ENCODING_TYPE_URL_ENCODED).zza(zziw.UTF_8).zzft();

    public static void zze(String str, Object obj) {
        if (str == null) {
            return;
        }
        try {
            StringReader stringReader = new StringReader(str);
            Class<?> cls = obj.getClass();
            zziv zzivVarZzc = zziv.zzc(cls);
            List listAsList = Arrays.asList(cls);
            zzjf zzjfVar = zzjf.class.isAssignableFrom(cls) ? (zzjf) obj : null;
            Map map = Map.class.isAssignableFrom(cls) ? (Map) obj : null;
            zzis zzisVar = new zzis(obj);
            StringWriter stringWriter = new StringWriter();
            StringWriter stringWriter2 = new StringWriter();
            boolean z = true;
            while (true) {
                int i = stringReader.read();
                if (i == -1 || i == 38) {
                    String strZzar = zzjw.zzar(stringWriter.toString());
                    if (strZzar.length() != 0) {
                        String strZzar2 = zzjw.zzar(stringWriter2.toString());
                        zzjd zzjdVarZzao = zzivVarZzc.zzao(strZzar);
                        if (zzjdVarZzao != null) {
                            Type typeZza = zzix.zza((List<Type>) listAsList, zzjdVarZzao.getGenericType());
                            if (zzjs.zzc(typeZza)) {
                                Class<?> clsZzb = zzjs.zzb(listAsList, zzjs.zzd(typeZza));
                                zzisVar.zza(zzjdVarZzao.zzia(), clsZzb, zza(clsZzb, (List<Type>) listAsList, strZzar2));
                            } else if (zzjs.zza(zzjs.zzb(listAsList, typeZza), (Class<?>) Iterable.class)) {
                                Collection<Object> collectionZzb = (Collection) zzjdVarZzao.zzh(obj);
                                if (collectionZzb == null) {
                                    collectionZzb = zzix.zzb(typeZza);
                                    zzjdVarZzao.zzb(obj, collectionZzb);
                                }
                                collectionZzb.add(zza(typeZza == Object.class ? null : zzjs.zze(typeZza), (List<Type>) listAsList, strZzar2));
                            } else {
                                zzjdVarZzao.zzb(obj, zza(typeZza, (List<Type>) listAsList, strZzar2));
                            }
                        } else if (map != null) {
                            ArrayList arrayList = (ArrayList) map.get(strZzar);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (zzjfVar != null) {
                                    zzjfVar.zzb(strZzar, arrayList);
                                } else {
                                    map.put(strZzar, arrayList);
                                }
                            }
                            arrayList.add(strZzar2);
                        }
                    }
                    StringWriter stringWriter3 = new StringWriter();
                    StringWriter stringWriter4 = new StringWriter();
                    if (i == -1) {
                        zzisVar.zzhw();
                        return;
                    } else {
                        stringWriter2 = stringWriter4;
                        z = true;
                        stringWriter = stringWriter3;
                    }
                } else if (i != 61) {
                    if (z) {
                        stringWriter.write(i);
                    } else {
                        stringWriter2.write(i);
                    }
                } else if (z) {
                    z = false;
                } else {
                    stringWriter2.write(i);
                }
            }
        } catch (IOException e) {
            throw zzmv.zza(e);
        }
    }

    private static Object zza(Type type, List<Type> list, String str) {
        return zzix.zza(zzix.zza(list, type), str);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjm
    public final <T> T zza(InputStream inputStream, Charset charset, Class<T> cls) throws IOException {
        throw new NoSuchMethodError();
    }
}
