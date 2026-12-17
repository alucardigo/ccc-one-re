package com.cccis.cccone.xrfmobile.app.crypto;

import android.util.Base64;
import com.cccis.cccone.xrfmobile.core.crypto.ICryptoService;
import com.google.firebase.messaging.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.files.FileMetadata;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.PathsJvmKt;

/* JADX INFO: compiled from: CryptoService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/crypto/CryptoService;", "Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "<init>", "()V", "decryptFromDisk", "", "inputPath", "", "outputPath", "base64Key", "decrypt", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CryptoService implements ICryptoService {
    public static final int $stable = 0;

    @Override // com.cccis.cccone.xrfmobile.core.crypto.ICryptoService
    public void decryptFromDisk(String inputPath, String outputPath, String base64Key) throws Exception {
        int atMostTo;
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(base64Key, "base64Key");
        FileMetadata fileMetadataMetadataOrNull = FileSystemJvmKt.SystemFileSystem.metadataOrNull(PathsJvmKt.Path(inputPath));
        if (fileMetadataMetadataOrNull == null) {
            throw new IllegalArgumentException("Input file does not exist");
        }
        long size = fileMetadataMetadataOrNull.getSize();
        if (size <= 8) {
            throw new IllegalArgumentException("Invalid file: too short");
        }
        Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(PathsJvmKt.Path(inputPath)));
        try {
            Source source = sourceBuffered;
            int i = (int) ByteBuffer.wrap(SourcesKt.readByteArray(source, 8)).order(ByteOrder.LITTLE_ENDIAN).getLong();
            long j = i;
            int i2 = (int) ((size - 8) - j);
            if (i <= 0 || i2 <= 0) {
                throw new IllegalArgumentException("Invalid layout or structural bounds exceeded");
            }
            byte[] bArrDecode = Base64.decode(base64Key, 0);
            byte[] bArrDecode2 = Base64.decode("MTIzNDU2Nzg5MEFCQ0RFRg==", 0);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(bArrDecode, "AES"), new IvParameterSpec(bArrDecode2));
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            try {
                Sink sinkBuffered = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(outputPath), false, 2, null));
                try {
                    Sink sink = sinkBuffered;
                    byte[] bArr = new byte[8192];
                    while (j > 0 && (atMostTo = source.readAtMostTo(bArr, 0, (int) RangesKt.coerceAtMost(8192L, j))) != -1) {
                        messageDigest.update(bArr, 0, atMostTo);
                        byte[] bArrUpdate = cipher.update(bArr, 0, atMostTo);
                        if (bArrUpdate != null) {
                            if (!(bArrUpdate.length == 0)) {
                                Sink.write$default(sink, bArrUpdate, 0, 0, 6, null);
                            }
                        }
                        j -= (long) atMostTo;
                    }
                    byte[] bArrDoFinal = cipher.doFinal();
                    if (bArrDoFinal != null) {
                        if (!(bArrDoFinal.length == 0)) {
                            Sink.write$default(sink, bArrDoFinal, 0, 0, 6, null);
                        }
                    }
                    sink.flush();
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(sinkBuffered, null);
                    if (!Arrays.equals(messageDigest.digest(), SourcesKt.readByteArray(source, i2))) {
                        throw new IllegalStateException("Hash mismatch: Data integrity check failed");
                    }
                    Unit unit2 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(sourceBuffered, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(sinkBuffered, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                FileSystemJvmKt.SystemFileSystem.delete(PathsJvmKt.Path(outputPath), false);
                throw e;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AutoCloseableKt.closeFinally(sourceBuffered, th3);
                throw th4;
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.crypto.ICryptoService
    public byte[] decrypt(byte[] data, String base64Key) throws Exception {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(base64Key, "base64Key");
        if (data.length <= 8) {
            throw new IllegalArgumentException("Invalid data: too short");
        }
        int i = (int) ByteBuffer.wrap(data, 0, 8).order(ByteOrder.LITTLE_ENDIAN).getLong();
        if (i <= 0 || i > data.length - 8) {
            throw new IllegalArgumentException("Invalid data: length mismatch");
        }
        int i2 = i + 8;
        if (i2 > data.length) {
            throw new IllegalArgumentException("Invalid data: structural bounds exceeded");
        }
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(data, 8, i2);
        if (!Arrays.equals(MessageDigest.getInstance("SHA-1").digest(bArrCopyOfRange), ArraysKt.copyOfRange(data, i2, data.length))) {
            throw new IllegalStateException("Hash mismatch: Data integrity check failed");
        }
        byte[] bArrDecode = Base64.decode(base64Key, 0);
        byte[] bArrDecode2 = Base64.decode("MTIzNDU2Nzg5MEFCQ0RFRg==", 0);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrDecode2);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}
