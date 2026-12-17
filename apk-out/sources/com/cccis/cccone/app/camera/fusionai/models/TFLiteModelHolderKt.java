package com.cccis.cccone.app.camera.fusionai.models;

import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: TFLiteModelHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"zeroOut", "", "Ljava/nio/ByteBuffer;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TFLiteModelHolderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void zeroOut(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        while (byteBuffer.hasRemaining()) {
            byteBuffer.put((byte) 0);
        }
        byteBuffer.rewind();
    }
}
