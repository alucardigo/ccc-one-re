package org.tensorflow.lite.flex;

import java.io.Closeable;
import org.tensorflow.lite.Delegate;

/* JADX INFO: loaded from: classes8.dex */
public class FlexDelegate implements Delegate, Closeable {
    private static final long INVALID_DELEGATE_HANDLE = 0;
    private static final String TFLITE_FLEX_LIB = "tensorflowlite_flex_jni";
    private long delegateHandle = nativeCreateDelegate();

    private static native long nativeCreateDelegate();

    private static native void nativeDeleteDelegate(long delegateHandle);

    private static native long nativeInitTensorFlow();

    @Override // org.tensorflow.lite.Delegate
    public long getNativeHandle() {
        return this.delegateHandle;
    }

    @Override // org.tensorflow.lite.Delegate, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.delegateHandle;
        if (j != 0) {
            nativeDeleteDelegate(j);
            this.delegateHandle = 0L;
        }
    }

    public static void initTensorFlowForTesting() {
        nativeInitTensorFlow();
    }

    static {
        System.loadLibrary(TFLITE_FLEX_LIB);
    }
}
