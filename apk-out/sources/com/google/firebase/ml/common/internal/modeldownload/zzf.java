package com.google.firebase.ml.common.internal.modeldownload;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzne;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseLocalModel;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public class zzf {
    private MappedByteBuffer zzbks;
    private final Context zzbkt;
    private final FirebaseLocalModel zzbku;

    public zzf(Context context, FirebaseLocalModel firebaseLocalModel) {
        this.zzbkt = context;
        this.zzbku = firebaseLocalModel;
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[Catch: IOException -> 0x00ec, SYNTHETIC, TRY_LEAVE, TryCatch #10 {IOException -> 0x00ec, blocks: (B:40:0x0090, B:48:0x00c1, B:73:0x00eb, B:72:0x00e8, B:69:0x00e3, B:41:0x009a, B:46:0x00bc, B:65:0x00de, B:64:0x00db, B:42:0x00a3, B:45:0x00b9, B:58:0x00d3, B:57:0x00d0, B:43:0x00a7, B:54:0x00cb, B:61:0x00d6), top: B:95:0x0090, inners: #2, #9 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public MappedByteBuffer load() throws FirebaseMLException {
        String strValueOf;
        String str;
        Preconditions.checkNotNull(this.zzbkt, "Context can not be null");
        Preconditions.checkNotNull(this.zzbku, "Model source can not be null");
        MappedByteBuffer mappedByteBuffer = this.zzbks;
        if (mappedByteBuffer != null) {
            return mappedByteBuffer;
        }
        if (this.zzbku.getFilePath() != null) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.zzbku.getFilePath(), "r");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    try {
                        this.zzbks = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                        if (channel != null) {
                            channel.close();
                        }
                        randomAccessFile.close();
                        return this.zzbks;
                    } catch (Throwable th) {
                        if (channel == null) {
                            throw th;
                        }
                        try {
                            channel.close();
                            throw th;
                        } catch (Throwable th2) {
                            zzne.zza(th, th2);
                            throw th;
                        }
                        strValueOf = String.valueOf(this.zzbku.getFilePath());
                        if (strValueOf.length() != 0) {
                            str = "Can not open the local file: ".concat(strValueOf);
                        } else {
                            str = new String("Can not open the local file: ");
                        }
                        throw new FirebaseMLException(str, 14, e);
                    }
                } catch (Throwable th3) {
                    try {
                        randomAccessFile.close();
                        throw th3;
                    } catch (Throwable th4) {
                        zzne.zza(th3, th4);
                        throw th3;
                    }
                }
            } catch (IOException e) {
                strValueOf = String.valueOf(this.zzbku.getFilePath());
                if (strValueOf.length() != 0) {
                    str = "Can not open the local file: ".concat(strValueOf);
                } else {
                    str = new String("Can not open the local file: ");
                }
                throw new FirebaseMLException(str, 14, e);
            }
        }
        if (this.zzbku.getAssetFilePath() != null) {
            String assetFilePath = this.zzbku.getAssetFilePath();
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.zzbkt.getAssets().openFd(assetFilePath);
                try {
                    FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
                    try {
                        FileChannel channel2 = fileInputStream.getChannel();
                        try {
                            this.zzbks = channel2.map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                            if (channel2 != null) {
                                channel2.close();
                            }
                            fileInputStream.close();
                            if (assetFileDescriptorOpenFd != null) {
                                assetFileDescriptorOpenFd.close();
                            }
                            return this.zzbks;
                        } catch (Throwable th5) {
                            if (channel2 == null) {
                                throw th5;
                            }
                            try {
                                channel2.close();
                                throw th5;
                            } catch (Throwable th6) {
                                zzne.zza(th5, th6);
                                throw th5;
                            }
                            if (assetFileDescriptorOpenFd != null) {
                                throw th;
                            }
                            try {
                                assetFileDescriptorOpenFd.close();
                                throw th;
                            } catch (Throwable th7) {
                                zzne.zza(th, th7);
                                throw th;
                            }
                        }
                    } catch (Throwable th8) {
                        try {
                            fileInputStream.close();
                            throw th8;
                        } catch (Throwable th9) {
                            zzne.zza(th8, th9);
                            throw th8;
                        }
                    }
                } catch (Throwable th10) {
                    if (assetFileDescriptorOpenFd != null) {
                        throw th10;
                    }
                    assetFileDescriptorOpenFd.close();
                    throw th10;
                }
            } catch (IOException e2) {
                StringBuilder sb = new StringBuilder(String.valueOf(assetFilePath).length() + 186);
                sb.append("Can not load the file from asset: ");
                sb.append(assetFilePath);
                sb.append(". Please double check your asset file name and ensure it's not compressed. See documentation for details how to use aaptOptions to skip file compression");
                throw new FirebaseMLException(sb.toString(), 14, e2);
            }
        }
        throw new FirebaseMLException("Can not load the model. Either filePath or assetFilePath must be set for the model.", 14);
    }

    public final FirebaseLocalModel zzot() {
        return this.zzbku;
    }
}
