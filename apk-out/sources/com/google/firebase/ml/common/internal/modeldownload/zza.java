package com.google.firebase.ml.common.internal.modeldownload;

import com.bumptech.glide.load.Key;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.firebase_ml.zzne;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.firebase.ml.common.FirebaseMLException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zza implements zzk {
    private static final GmsLogger zzbin = new GmsLogger("AutoMLModelFileManager", "");
    private final zzqf zzbkb;
    private final String zzbkn;
    private final zzi zzbko;

    zza(zzqf zzqfVar, String str) {
        this.zzbkb = zzqfVar;
        this.zzbkn = str;
        this.zzbko = new zzi(zzqfVar);
    }

    @Override // com.google.firebase.ml.common.internal.modeldownload.zzk
    public final File zza(File file) throws FirebaseMLException {
        File fileZzc = this.zzbko.zzc(this.zzbkn, zzn.AUTOML);
        File file2 = new File(new File(fileZzc, String.valueOf(zzi.zzb(fileZzc) + 1)), "model.tflite");
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        File fileZza = zza(this.zzbkb, this.zzbkn);
        File file3 = new File(parentFile, "labels.txt");
        if (file.renameTo(file2) && fileZza.renameTo(file3)) {
            zzbin.d("AutoMLModelFileManager", "Rename to serving model successfully");
            file2.setExecutable(false);
            file2.setWritable(false);
            file3.setExecutable(false);
            file3.setWritable(false);
            File file4 = new File(parentFile, "manifest.json");
            final String str = String.format("{\n\t\"modelType\": \"%s\",\n\t\"modelFile\": \"%s\",\n\t\"labelsFile\": \"%s\"\n}", "IMAGE_LABELING", "model.tflite", "labels.txt");
            try {
                zza(file4, new zze(str) { // from class: com.google.firebase.ml.common.internal.modeldownload.zzc
                    private final String zzbkr;

                    {
                        this.zzbkr = str;
                    }

                    @Override // com.google.firebase.ml.common.internal.modeldownload.zze
                    public final void zza(BufferedWriter bufferedWriter) {
                        bufferedWriter.write(this.zzbkr);
                    }
                });
                return file2.getParentFile();
            } catch (IOException e) {
                String strValueOf = String.valueOf(this.zzbkn);
                throw new FirebaseMLException(strValueOf.length() != 0 ? "Failed to write manifest json for the AutoML model: ".concat(strValueOf) : new String("Failed to write manifest json for the AutoML model: "), 13, e);
            }
        }
        GmsLogger gmsLogger = zzbin;
        gmsLogger.d("AutoMLModelFileManager", "Rename to serving model failed, remove the temp file.");
        if (!file.delete()) {
            String strValueOf2 = String.valueOf(file.getAbsolutePath());
            gmsLogger.d("AutoMLModelFileManager", strValueOf2.length() != 0 ? "Failed to delete the temp model file: ".concat(strValueOf2) : new String("Failed to delete the temp model file: "));
        }
        if (fileZza.delete()) {
            return null;
        }
        String strValueOf3 = String.valueOf(fileZza.getAbsolutePath());
        gmsLogger.d("AutoMLModelFileManager", strValueOf3.length() != 0 ? "Failed to delete the temp labels file: ".concat(strValueOf3) : new String("Failed to delete the temp labels file: "));
        return null;
    }

    public static void zza(zzqf zzqfVar, String str, final List<String> list) throws FirebaseMLException {
        try {
            zza(zza(zzqfVar, str), new zze(list) { // from class: com.google.firebase.ml.common.internal.modeldownload.zzb
                private final List zzbkq;

                {
                    this.zzbkq = list;
                }

                @Override // com.google.firebase.ml.common.internal.modeldownload.zze
                public final void zza(BufferedWriter bufferedWriter) throws IOException {
                    zza.zza(this.zzbkq, bufferedWriter);
                }
            });
        } catch (IOException e) {
            String strValueOf = String.valueOf(str);
            throw new FirebaseMLException(strValueOf.length() != 0 ? "Failed to write labels file for the AutoML model: ".concat(strValueOf) : new String("Failed to write labels file for the AutoML model: "), 13, e);
        }
    }

    public static File zza(zzqf zzqfVar, String str) throws FirebaseMLException {
        File fileZzd = new zzi(zzqfVar).zzd(str, zzn.AUTOML);
        if (fileZzd.exists() && fileZzd.isFile() && !fileZzd.delete()) {
            String strValueOf = String.valueOf(fileZzd.getAbsolutePath());
            throw new FirebaseMLException(strValueOf.length() != 0 ? "Failed to delete the temp labels file: ".concat(strValueOf) : new String("Failed to delete the temp labels file: "), 13);
        }
        if (!fileZzd.exists()) {
            GmsLogger gmsLogger = zzbin;
            String strValueOf2 = String.valueOf(fileZzd.getAbsolutePath());
            gmsLogger.d("AutoMLModelFileManager", strValueOf2.length() != 0 ? "Temp labels folder does not exist, creating one: ".concat(strValueOf2) : new String("Temp labels folder does not exist, creating one: "));
            if (!fileZzd.mkdirs()) {
                throw new FirebaseMLException("Failed to create a directory to hold the AutoML model's labels file.", 13);
            }
        }
        return new File(fileZzd, "labels.txt");
    }

    private static void zza(File file, zze zzeVar) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charset.forName(Key.STRING_CHARSET_NAME)));
        try {
            zzeVar.zza(bufferedWriter);
            bufferedWriter.close();
        } catch (Throwable th) {
            try {
                bufferedWriter.close();
            } catch (Throwable th2) {
                zzne.zza(th, th2);
            }
            throw th;
        }
    }

    static final /* synthetic */ void zza(List list, BufferedWriter bufferedWriter) throws IOException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bufferedWriter.write((String) it.next());
            bufferedWriter.newLine();
        }
    }
}
