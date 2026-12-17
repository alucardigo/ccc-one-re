package org.tensorflow.lite.gpu;

import org.tensorflow.lite.Delegate;

/* JADX INFO: loaded from: classes8.dex */
public class GpuDelegate implements Delegate {
    private static final long INVALID_DELEGATE_HANDLE = 0;
    private long delegateHandle;

    @Deprecated
    public static class Options extends GpuDelegateFactory.Options {
    }

    private static native long createDelegate(boolean precisionLossAllowed, boolean quantizedModelsAllowed, int preference, String serializationDir, String modelToken, int forceBackend);

    private static native void deleteDelegate(long delegateHandle);

    public GpuDelegate(GpuDelegateFactory.Options options) {
        GpuDelegateNative.init();
        this.delegateHandle = createDelegate(options.isPrecisionLossAllowed(), options.areQuantizedModelsAllowed(), options.getInferencePreference(), options.getSerializationDir(), options.getModelToken(), options.getForceBackend().value());
    }

    public GpuDelegate() {
        this(new GpuDelegateFactory.Options());
    }

    @Override // org.tensorflow.lite.Delegate
    public long getNativeHandle() {
        return this.delegateHandle;
    }

    @Override // org.tensorflow.lite.Delegate, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.delegateHandle;
        if (j != 0) {
            deleteDelegate(j);
            this.delegateHandle = 0L;
        }
    }
}
