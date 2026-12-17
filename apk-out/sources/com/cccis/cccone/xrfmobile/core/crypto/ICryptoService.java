package com.cccis.cccone.xrfmobile.core.crypto;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICryptoService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "", "decrypt", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "base64Key", "", "decryptFromDisk", "", "inputPath", "outputPath", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICryptoService {
    byte[] decrypt(byte[] data, String base64Key) throws Exception;

    void decryptFromDisk(String inputPath, String outputPath, String base64Key) throws Exception;
}
