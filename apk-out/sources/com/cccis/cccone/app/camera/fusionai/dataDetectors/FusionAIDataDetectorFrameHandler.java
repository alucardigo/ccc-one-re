package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.camera.fusionai.FusionAICameraPreviewFrame;
import com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.common.objectmodel.Size;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FusionAIDataDetectorFrameHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001b\u001a\u00020\u0005H\u0016J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R,\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/FusionAIDataDetectorFrameHandler;", "Lcom/cccis/cccone/app/camera/fusionai/IFusionAICameraFrameHandler;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "isActive", "", "onFrameCaptured", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;)V", "()Z", "setActive", "(Z)V", "Lkotlin/jvm/functions/Function2;", "isProcessing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastInferenceTimestampMs", "", "throttleMs", "maxFrameEdge", "", "getMaxFrameEdge", "()Ljava/lang/Integer;", "canAcceptFrame", "onFrameReady", TypedValues.AttributesType.S_FRAME, "Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraPreviewFrame;", "resizeAndCompressToDetectorByteLimit", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIDataDetectorFrameHandler implements IFusionAICameraFrameHandler {
    public static final int $stable = 8;
    private final CoroutineScope coroutineScope;
    private boolean isActive;
    private final AtomicBoolean isProcessing;
    private long lastInferenceTimestampMs;
    private final Function2<byte[], Continuation<? super Unit>, Object> onFrameCaptured;
    private final long throttleMs;

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAIDataDetectorFrameHandler(CoroutineScope coroutineScope, boolean z, Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> onFrameCaptured) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(onFrameCaptured, "onFrameCaptured");
        this.coroutineScope = coroutineScope;
        this.isActive = z;
        this.onFrameCaptured = onFrameCaptured;
        this.isProcessing = new AtomicBoolean(false);
        this.throttleMs = 125L;
    }

    public /* synthetic */ FusionAIDataDetectorFrameHandler(CoroutineScope coroutineScope, boolean z, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? true : z, function2);
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public /* bridge */ Integer getRequestedFrameEdge() {
        return super.getRequestedFrameEdge();
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    /* JADX INFO: renamed from: isActive, reason: from getter */
    public boolean getIsActive() {
        return this.isActive;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public void setActive(boolean z) {
        this.isActive = z;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public Integer getMaxFrameEdge() {
        return Integer.valueOf(Math.max(640, 640));
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public boolean canAcceptFrame() {
        return getIsActive() && System.currentTimeMillis() - this.lastInferenceTimestampMs >= this.throttleMs && !this.isProcessing.get();
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public void onFrameReady(final FusionAICameraPreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (!getIsActive()) {
            frame.release();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastInferenceTimestampMs < this.throttleMs) {
            frame.release();
        } else if (!this.isProcessing.compareAndSet(false, true)) {
            frame.release();
        } else {
            this.lastInferenceTimestampMs = jCurrentTimeMillis;
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, Dispatchers.getDefault(), null, new FusionAIDataDetectorFrameHandler$onFrameReady$job$1(this, frame, null), 2, null).invokeOnCompletion(new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FusionAIDataDetectorFrameHandler.onFrameReady$lambda$0(frame, this, (Throwable) obj);
                }
            });
        }
    }

    static final Unit onFrameReady$lambda$0(FusionAICameraPreviewFrame fusionAICameraPreviewFrame, FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, Throwable th) {
        fusionAICameraPreviewFrame.release();
        fusionAIDataDetectorFrameHandler.isProcessing.set(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] resizeAndCompressToDetectorByteLimit(FusionAICameraPreviewFrame frame) {
        Bitmap bitmapResizeImage = ImageUtil.resizeImage(frame.getBitmap(), new Size(1280, 1280));
        Intrinsics.checkNotNullExpressionValue(bitmapResizeImage, "resizeImage(...)");
        try {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 60;
            while (intRef.element >= 30) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                    bitmapResizeImage.compress(Bitmap.CompressFormat.JPEG, intRef.element, byteArrayOutputStream2);
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    if (byteArray.length > 500000) {
                        intRef.element -= 10;
                    } else {
                        if (bitmapResizeImage != frame.getBitmap()) {
                            bitmapResizeImage.recycle();
                        }
                        return byteArray;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(byteArrayOutputStream, th);
                        throw th2;
                    }
                }
            }
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream3;
                bitmapResizeImage.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream4);
                byte[] byteArray2 = byteArrayOutputStream4.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream3, null);
                if (bitmapResizeImage != frame.getBitmap()) {
                    bitmapResizeImage.recycle();
                }
                return byteArray2;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(byteArrayOutputStream3, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            if (bitmapResizeImage != frame.getBitmap()) {
                bitmapResizeImage.recycle();
            }
            throw th5;
        }
    }
}
