package com.cccis.cccone.app.camera.fusionai.models;

import com.cccis.cccone.app.ml.TFLiteProbeImages;
import com.cccis.cccone.rfmobilex.fusionai.models.YoloxNanoModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: AndroidYoloxNanoAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/models/AndroidYoloxNanoAIModel;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/YoloxNanoModel;", "<init>", "()V", "holder", "Lcom/cccis/cccone/app/camera/fusionai/models/TFLiteModelHolder;", "loadModel", "", "modelDirectoryPath", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInterpreter", "Lorg/tensorflow/lite/Interpreter;", "unloadModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidYoloxNanoAIModel extends YoloxNanoModel {
    public static final AndroidYoloxNanoAIModel INSTANCE = new AndroidYoloxNanoAIModel();
    private static final TFLiteModelHolder holder = new TFLiteModelHolder("yolox_nano_fp16_teslamod_v1.1.0.tflite", "AndroidYoloxNanoAIModel", 0, false, TFLiteProbeImages.INSTANCE.getYolox(), 12, null);
    public static final int $stable = 8;

    private AndroidYoloxNanoAIModel() {
        super("FE1F6039-1328-42B4-AE83-5E66126EC1F1");
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel, com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public Object loadModel(String str, Continuation<? super Unit> continuation) {
        Object objLoad = holder.load(str, continuation);
        return objLoad == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoad : Unit.INSTANCE;
    }

    public final Interpreter getInterpreter() {
        return holder.getInterpreter();
    }

    public final void unloadModel() {
        holder.unload();
    }
}
