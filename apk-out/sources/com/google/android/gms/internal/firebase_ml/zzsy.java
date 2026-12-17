package com.google.android.gms.internal.firebase_ml;

import android.graphics.Rect;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.ml.vision.text.FirebaseVisionText;
import com.google.firebase.ml.vision.text.RecognizedLanguage;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsy {
    private static final GmsLogger zzbin = new GmsLogger("TextAnnotationConverter", "");

    /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b3 A[SYNTHETIC] */
    static FirebaseVisionText zzb(zzlk zzlkVar, float f) {
        Iterator<zzlf> it;
        boolean z;
        Iterator<zzkm> it2;
        FirebaseVisionText.TextBlock textBlock;
        Iterator<zzlf> it3;
        Iterator<zzkm> it4;
        String string;
        if (zzlkVar == null) {
            return FirebaseVisionText.zzbut;
        }
        if (zzlkVar.getPages().size() <= 0) {
            zzbin.d("TextAnnotationConverter", "Text Annotation is null, return empty Vision Text");
            return FirebaseVisionText.zzbut;
        }
        boolean z2 = true;
        if (zzlkVar.getPages().size() > 1) {
            zzbin.d("TextAnnotationConverter", "Text Annotation has more than one page, which should not happen");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<zzlf> it5 = zzlkVar.getPages().iterator();
        while (it5.hasNext()) {
            Iterator<zzkm> it6 = it5.next().getBlocks().iterator();
            while (it6.hasNext()) {
                zzkm next = it6.next();
                Preconditions.checkNotNull(next, "Input block can not be null");
                ArrayList arrayList2 = new ArrayList();
                if (next.getParagraphs() == null) {
                    it = it5;
                    z = z2;
                    it2 = it6;
                } else {
                    for (zzle zzleVar : next.getParagraphs()) {
                        if (zzleVar != null) {
                            Preconditions.checkNotNull(zzleVar, "Input Paragraph can not be null");
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            HashSet<RecognizedLanguage> hashSet = new HashSet();
                            StringBuilder sb = new StringBuilder();
                            boolean z3 = z2;
                            int i = 0;
                            float f2 = 0.0f;
                            while (i < zzleVar.getWords().size()) {
                                zzlq zzlqVar = zzleVar.getWords().get(i);
                                if (zzlqVar != null) {
                                    Preconditions.checkNotNull(zzlqVar, "Input Word can not be null");
                                    Rect rectZza = zzrq.zza(zzlqVar.zzil(), f);
                                    it3 = it5;
                                    List<RecognizedLanguage> listZze = zze(zzlqVar.zzim());
                                    Preconditions.checkNotNull(zzlqVar, "Input Word can not be null");
                                    String str = "";
                                    if (zzlqVar.getSymbols() == null) {
                                        it4 = it6;
                                        string = "";
                                    } else {
                                        StringBuilder sb2 = new StringBuilder();
                                        Iterator<zzll> it7 = zzlqVar.getSymbols().iterator();
                                        while (it7.hasNext()) {
                                            sb2.append(it7.next().getText());
                                            it6 = it6;
                                        }
                                        it4 = it6;
                                        string = sb2.toString();
                                    }
                                    FirebaseVisionText.Element element = string.isEmpty() ? null : new FirebaseVisionText.Element(string, rectZza, listZze, zzlqVar.getConfidence());
                                    if (element != null) {
                                        arrayList4.add(element);
                                        float fZza = f2 + zzrq.zza(element.getConfidence());
                                        hashSet.addAll(element.getRecognizedLanguages());
                                        sb.append(element.getText());
                                        Preconditions.checkNotNull(zzlqVar, "Input word can not be null");
                                        String strZza = zza(zzlqVar);
                                        if (strZza != null) {
                                            if (strZza.equals("SPACE") || strZza.equals("SURE_SPACE")) {
                                                str = ServerSentEventKt.SPACE;
                                            } else if (strZza.equals("HYPHEN")) {
                                                str = "-";
                                            }
                                        }
                                        sb.append(str);
                                        Preconditions.checkNotNull(zzlqVar, "Input word can not be null");
                                        String strZza2 = zza(zzlqVar);
                                        if ((strZza2 == null || !(strZza2.equals("EOL_SURE_SPACE") || strZza2.equals("LINE_BREAK") || strZza2.equals("HYPHEN"))) && i != zzleVar.getWords().size() - 1) {
                                            f2 = fZza;
                                        } else {
                                            Preconditions.checkNotNull(arrayList4, "Input elements can not be null");
                                            int size = arrayList4.size();
                                            int i2 = 0;
                                            Rect rect = null;
                                            while (i2 < size) {
                                                Object obj = arrayList4.get(i2);
                                                i2++;
                                                FirebaseVisionText.Element element2 = (FirebaseVisionText.Element) obj;
                                                if (element2.getBoundingBox() != null) {
                                                    Rect rect2 = rect == null ? new Rect() : rect;
                                                    rect2.union(element2.getBoundingBox());
                                                    rect = rect2;
                                                }
                                            }
                                            String string2 = sb.toString();
                                            ArrayList arrayList5 = new ArrayList();
                                            for (RecognizedLanguage recognizedLanguage : hashSet) {
                                                if (recognizedLanguage != null && recognizedLanguage.getLanguageCode() != null && !recognizedLanguage.getLanguageCode().isEmpty()) {
                                                    arrayList5.add(recognizedLanguage);
                                                }
                                            }
                                            arrayList3.add(new FirebaseVisionText.Line(string2, rect, arrayList5, arrayList4, Float.compare(fZza, 0.0f) > 0 ? Float.valueOf(fZza / arrayList4.size()) : null));
                                            ArrayList arrayList6 = new ArrayList();
                                            hashSet.clear();
                                            arrayList4 = arrayList6;
                                            sb = new StringBuilder();
                                            f2 = 0.0f;
                                        }
                                    }
                                    i++;
                                    it5 = it3;
                                    it6 = it4;
                                    next = next;
                                } else {
                                    it3 = it5;
                                    it4 = it6;
                                    next = next;
                                }
                                arrayList4 = arrayList4;
                                i++;
                                it5 = it3;
                                it6 = it4;
                                next = next;
                            }
                            arrayList2.addAll(arrayList3);
                            z2 = z3;
                        }
                    }
                    it = it5;
                    z = z2;
                    it2 = it6;
                    zzkm zzkmVar = next;
                    if (!arrayList2.isEmpty()) {
                        StringBuilder sb3 = new StringBuilder();
                        int size2 = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            sb3.append(((FirebaseVisionText.Line) obj2).getText());
                            sb3.append("\n");
                        }
                        textBlock = new FirebaseVisionText.TextBlock(sb3.toString(), zzrq.zza(zzkmVar.zzil(), f), zze(zzkmVar.zzim()), arrayList2, zzkmVar.getConfidence());
                    }
                    if (textBlock != null) {
                        arrayList.add(textBlock);
                    }
                    z2 = z;
                    it5 = it;
                    it6 = it2;
                }
                textBlock = null;
                if (textBlock != null) {
                    arrayList.add(textBlock);
                }
                z2 = z;
                it5 = it;
                it6 = it2;
            }
        }
        return new FirebaseVisionText(zzlkVar.getText(), arrayList);
    }

    public static List<RecognizedLanguage> zze(zzln zzlnVar) {
        ArrayList arrayList = new ArrayList();
        if (zzlnVar != null && zzlnVar.zziy() != null) {
            Iterator<zzkt> it = zzlnVar.zziy().iterator();
            while (it.hasNext()) {
                RecognizedLanguage recognizedLanguageZza = RecognizedLanguage.zza(it.next());
                if (recognizedLanguageZza != null) {
                    arrayList.add(recognizedLanguageZza);
                }
            }
        }
        return arrayList;
    }

    private static String zza(zzlq zzlqVar) {
        Preconditions.checkNotNull(zzlqVar, "Input Word can not be null");
        if (zzlqVar.getSymbols() == null || zzlqVar.getSymbols().isEmpty()) {
            return null;
        }
        zzll zzllVar = (zzll) zznb.zzc(zzlqVar.getSymbols());
        if (zzllVar.zzim() == null || zzllVar.zzim().zzix() == null) {
            return null;
        }
        return ((zzll) zznb.zzc(zzlqVar.getSymbols())).zzim().zzix().getType();
    }
}
