package com.cccis.cccone.rfmobilex.fusionai.models;

import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAIModelStatusInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AIModelRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006J\r\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\u0017R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/AIModelRegistry;", "", "<init>", "()V", "_models", "", "Lcom/cccis/cccone/rfmobilex/fusionai/models/IAIModel;", "models", "", "getModels", "()Ljava/util/List;", "fusionAIModels", "getFusionAIModels", "allFusionAIModelsLoadedIntoMemory", "", "getAllFusionAIModelsLoadedIntoMemory", "()Z", "register", "", "model", "clearModelsForTesting", "clearModelsForTesting$fusionai", "buildModelStatusInfo", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AIModelRegistry {
    public static final AIModelRegistry INSTANCE = new AIModelRegistry();
    private static final List<IAIModel> _models = new ArrayList();

    private AIModelRegistry() {
    }

    public final List<IAIModel> getModels() {
        return CollectionsKt.toList(_models);
    }

    public final List<IAIModel> getFusionAIModels() {
        List<IAIModel> list = _models;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IAIModel iAIModel = (IAIModel) obj;
            if ((iAIModel instanceof AutoLabelModel) || (iAIModel instanceof PaddleOCRModel) || (iAIModel instanceof YoloxNanoModel) || (iAIModel instanceof FuelGaugeDetectorAIModel) || (iAIModel instanceof FuelGaugeClassifierAIModel)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean getAllFusionAIModelsLoadedIntoMemory() {
        if (getFusionAIModels().isEmpty()) {
            return false;
        }
        List<IAIModel> fusionAIModels = getFusionAIModels();
        if ((fusionAIModels instanceof Collection) && fusionAIModels.isEmpty()) {
            return true;
        }
        Iterator<T> it = fusionAIModels.iterator();
        while (it.hasNext()) {
            if (!((IAIModel) it.next()).isLoadedIntoMemory()) {
                return false;
            }
        }
        return true;
    }

    public final void register(IAIModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List<IAIModel> list = _models;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((IAIModel) it.next()).getModelPackageId(), model.getModelPackageId())) {
                    return;
                }
            }
        }
        _models.add(model);
    }

    public final void clearModelsForTesting$fusionai() {
        _models.clear();
    }

    public final FusionAIModelStatusInfo buildModelStatusInfo() {
        List<IAIModel> list = _models;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof AutoLabelModel) {
                arrayList.add(obj);
            }
        }
        AutoLabelModel autoLabelModel = (AutoLabelModel) CollectionsKt.firstOrNull((List) arrayList);
        boolean zIsLoadedIntoMemory = autoLabelModel != null ? autoLabelModel.isLoadedIntoMemory() : false;
        List<IAIModel> list2 = _models;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (obj2 instanceof YoloxNanoModel) {
                arrayList2.add(obj2);
            }
        }
        YoloxNanoModel yoloxNanoModel = (YoloxNanoModel) CollectionsKt.firstOrNull((List) arrayList2);
        boolean zIsLoadedIntoMemory2 = yoloxNanoModel != null ? yoloxNanoModel.isLoadedIntoMemory() : false;
        List<IAIModel> list3 = _models;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            if (obj3 instanceof PaddleOCRModel) {
                arrayList3.add(obj3);
            }
        }
        PaddleOCRModel paddleOCRModel = (PaddleOCRModel) CollectionsKt.firstOrNull((List) arrayList3);
        boolean zIsLoadedIntoMemory3 = paddleOCRModel != null ? paddleOCRModel.isLoadedIntoMemory() : false;
        List<IAIModel> list4 = _models;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list4) {
            if (obj4 instanceof FuelGaugeDetectorAIModel) {
                arrayList4.add(obj4);
            }
        }
        FuelGaugeDetectorAIModel fuelGaugeDetectorAIModel = (FuelGaugeDetectorAIModel) CollectionsKt.firstOrNull((List) arrayList4);
        boolean zIsLoadedIntoMemory4 = fuelGaugeDetectorAIModel != null ? fuelGaugeDetectorAIModel.isLoadedIntoMemory() : false;
        List<IAIModel> list5 = _models;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list5) {
            if (obj5 instanceof FuelGaugeClassifierAIModel) {
                arrayList5.add(obj5);
            }
        }
        FuelGaugeClassifierAIModel fuelGaugeClassifierAIModel = (FuelGaugeClassifierAIModel) CollectionsKt.firstOrNull((List) arrayList5);
        boolean zIsLoadedIntoMemory5 = fuelGaugeClassifierAIModel != null ? fuelGaugeClassifierAIModel.isLoadedIntoMemory() : false;
        return new FusionAIModelStatusInfo(zIsLoadedIntoMemory, zIsLoadedIntoMemory2, zIsLoadedIntoMemory3, zIsLoadedIntoMemory4, zIsLoadedIntoMemory5, (zIsLoadedIntoMemory && zIsLoadedIntoMemory2 && zIsLoadedIntoMemory3 && zIsLoadedIntoMemory4 && zIsLoadedIntoMemory5) ? false : true);
    }
}
