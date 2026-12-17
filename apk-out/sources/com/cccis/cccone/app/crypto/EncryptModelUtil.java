package com.cccis.cccone.app.crypto;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EncryptModelUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/app/crypto/EncryptModelUtil;", "", "<init>", "()V", "AES_128_KEY_BYTES", "", "GCM_IV_BYTES", "GCM_TAG_BITS", "encryptFile", "", "inputFile", "Ljava/io/File;", "outputFile", "keyHex", "", "hexToBytes", "", "hex", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EncryptModelUtil {
    public static final int $stable = 0;
    private static final int AES_128_KEY_BYTES = 16;
    private static final int GCM_IV_BYTES = 12;
    private static final int GCM_TAG_BITS = 128;
    public static final EncryptModelUtil INSTANCE = new EncryptModelUtil();

    private EncryptModelUtil() {
    }

    public final void encryptFile(File inputFile, File outputFile, String keyHex) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(inputFile, "inputFile");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        if (!inputFile.exists()) {
            throw new IllegalArgumentException(("Input file not found: " + inputFile.getAbsolutePath()).toString());
        }
        if (keyHex.length() != 32) {
            throw new IllegalArgumentException(("Key must be 32 hex characters (16 bytes). Got: " + keyHex.length()).toString());
        }
        byte[] bytes = FilesKt.readBytes(inputFile);
        byte[] bArrHexToBytes = hexToBytes(keyHex);
        byte[] bArr = new byte[12];
        new SecureRandom().nextBytes(bArr);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(bArrHexToBytes, "AES"), new GCMParameterSpec(128, bArr));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(12 + bArrDoFinal.length).order(ByteOrder.nativeOrder());
        byteBufferOrder.put(bArr);
        byteBufferOrder.put(bArrDoFinal);
        byte[] bArrArray = byteBufferOrder.array();
        File parentFile = outputFile.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        Intrinsics.checkNotNull(bArrArray);
        FilesKt.writeBytes(outputFile, bArrArray);
        System.out.println((Object) ("✓ Encrypted model: " + inputFile.getName()));
        System.out.println((Object) ("  → " + outputFile.getAbsolutePath()));
        System.out.println((Object) ("  Size: " + bytes.length + " bytes → " + bArrArray.length + " bytes"));
    }

    private final byte[] hexToBytes(String hex) {
        if (hex.length() % 2 != 0) {
            throw new IllegalArgumentException("Hex string must have even length".toString());
        }
        List<String> listChunked = StringsKt.chunked(hex, 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator<T> it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next(), CharsKt.checkRadix(16))));
        }
        return CollectionsKt.toByteArray(arrayList);
    }
}
