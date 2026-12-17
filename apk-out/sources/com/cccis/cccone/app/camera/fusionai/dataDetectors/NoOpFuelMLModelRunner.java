package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FuelMLModelDetectionEngine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/NoOpFuelMLModelRunner;", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/IFuelMLModelRunner;", "<init>", "()V", "inferFuelPercent", "", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpFuelMLModelRunner implements IFuelMLModelRunner {
    public static final int $stable = 0;

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.IFuelMLModelRunner
    public Object inferFuelPercent(Bitmap bitmap, Continuation<? super Integer> continuation) {
        return null;
    }
}
