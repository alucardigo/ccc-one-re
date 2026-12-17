package com.cccis.cccone.rfmobilex.fusionai.viewModels.util;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagClassProbability;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhotoClassificationUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u0014\u0010\u0016\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/util/PhotoClassificationUtil;", "", "<init>", "()V", "NOT_AVAILABLE_LABEL", "", "shouldReplaceClassification", "", "newProbability", "", "existingProbability", "(FLjava/lang/Float;)Z", "logClassificationDecision", "", "label", "probability", "action", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/util/PhotoClassificationUtil$ClassificationAction;", "isRelevantClassification", "framePredictions", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "isExplicitlyIrrelevant", "selectTopPrediction", "omniTagPredictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "isNotAvailableLabel", "taskLabel", "ClassificationAction", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoClassificationUtil {
    public static final PhotoClassificationUtil INSTANCE = new PhotoClassificationUtil();
    private static final String NOT_AVAILABLE_LABEL = "NA";

    /* JADX INFO: compiled from: PhotoClassificationUtil.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/util/PhotoClassificationUtil$ClassificationAction;", "", "<init>", "(Ljava/lang/String;I)V", "ADDED", "REPLACED", "IGNORED_LOWER_PROBABILITY", "IGNORED_UNSUPPORTED", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ClassificationAction {
        ADDED,
        REPLACED,
        IGNORED_LOWER_PROBABILITY,
        IGNORED_UNSUPPORTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ClassificationAction> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PhotoClassificationUtil.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClassificationAction.values().length];
            try {
                iArr[ClassificationAction.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClassificationAction.REPLACED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClassificationAction.IGNORED_LOWER_PROBABILITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ClassificationAction.IGNORED_UNSUPPORTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PhotoClassificationUtil() {
    }

    public final boolean shouldReplaceClassification(float newProbability, Float existingProbability) {
        return newProbability > (existingProbability != null ? existingProbability.floatValue() : -1.0f);
    }

    public final void logClassificationDecision(String label, float probability, ClassificationAction action) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Adding Photo classification for " + label + " (" + probability + ")", null, 2, null);
            return;
        }
        if (i == 2) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Replacing existing classification for " + label + " (" + probability + ")", null, 2, null);
            return;
        }
        if (i == 3) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Photo classification already exists with higher probability: " + label + " (" + probability + ")", null, 2, null);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Photo classification is not supported: " + label + " (" + probability + ")", null, 2, null);
    }

    public final boolean isRelevantClassification(List<OmniTagFramePrediction> framePredictions) {
        Object next;
        String taskLabel;
        Intrinsics.checkNotNullParameter(framePredictions, "framePredictions");
        Iterator<T> it = framePredictions.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((OmniTagFramePrediction) next).getTask() != PredictionTask.Relevancy);
        OmniTagFramePrediction omniTagFramePrediction = (OmniTagFramePrediction) next;
        return (omniTagFramePrediction == null || (taskLabel = omniTagFramePrediction.getTaskLabel()) == null || !StringsKt.equals(taskLabel, "true", true)) ? false : true;
    }

    public final boolean isExplicitlyIrrelevant(List<OmniTagFramePrediction> framePredictions) {
        Object next;
        Intrinsics.checkNotNullParameter(framePredictions, "framePredictions");
        Iterator<T> it = framePredictions.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((OmniTagFramePrediction) next).getTask() != PredictionTask.Relevancy);
        OmniTagFramePrediction omniTagFramePrediction = (OmniTagFramePrediction) next;
        if (omniTagFramePrediction == null) {
            return false;
        }
        return !StringsKt.equals(omniTagFramePrediction.getTaskLabel(), "true", true);
    }

    public final OmniTagFramePrediction selectTopPrediction(OmniTagPredictionResult omniTagPredictionResult) {
        Object objCopy$default;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(omniTagPredictionResult, "omniTagPredictionResult");
        List<OmniTagFramePrediction> heads = omniTagPredictionResult.getHeads();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = heads.iterator();
        while (true) {
            objCopy$default = null;
            if (!it.hasNext()) {
                break;
            }
            OmniTagFramePrediction omniTagFramePrediction = (OmniTagFramePrediction) it.next();
            OmniTagClassProbability omniTagClassProbabilityResolvedTop = omniTagFramePrediction.resolvedTop();
            objCopy$default = omniTagClassProbabilityResolvedTop != null ? OmniTagFramePrediction.copy$default(omniTagFramePrediction, null, omniTagClassProbabilityResolvedTop.getClassName(), omniTagClassProbabilityResolvedTop.getProbability(), null, PhotoPredictionClassification.INSTANCE.fromTaskLabel(omniTagFramePrediction.getTask(), omniTagClassProbabilityResolvedTop.getClassName()), null, null, null, 233, null) : null;
            if (objCopy$default != null) {
                arrayList.add(objCopy$default);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it2 = arrayList3.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            OmniTagFramePrediction omniTagFramePrediction2 = (OmniTagFramePrediction) next;
            if (omniTagFramePrediction2.getTask() == PredictionTask.Location && !INSTANCE.isNotAvailableLabel(omniTagFramePrediction2.getTaskLabel())) {
                break;
            }
        }
        OmniTagFramePrediction omniTagFramePrediction3 = (OmniTagFramePrediction) next;
        if (omniTagFramePrediction3 != null) {
            return omniTagFramePrediction3;
        }
        Iterator it3 = arrayList3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            OmniTagFramePrediction omniTagFramePrediction4 = (OmniTagFramePrediction) next2;
            if (omniTagFramePrediction4.getTask() == PredictionTask.VehicleInfo && !INSTANCE.isNotAvailableLabel(omniTagFramePrediction4.getTaskLabel()) && omniTagFramePrediction4.getProbability() >= 0.4f) {
                break;
            }
        }
        OmniTagFramePrediction omniTagFramePrediction5 = (OmniTagFramePrediction) next2;
        if (omniTagFramePrediction5 != null) {
            return omniTagFramePrediction5;
        }
        Iterator it4 = arrayList3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            OmniTagFramePrediction omniTagFramePrediction6 = (OmniTagFramePrediction) next3;
            if (omniTagFramePrediction6.getTask() == PredictionTask.InteriorPanel && !INSTANCE.isNotAvailableLabel(omniTagFramePrediction6.getTaskLabel())) {
                break;
            }
        }
        OmniTagFramePrediction omniTagFramePrediction7 = (OmniTagFramePrediction) next3;
        if (omniTagFramePrediction7 != null) {
            return omniTagFramePrediction7;
        }
        for (Object obj : arrayList3) {
            OmniTagFramePrediction omniTagFramePrediction8 = (OmniTagFramePrediction) obj;
            if (omniTagFramePrediction8.getTask() == PredictionTask.OtherExteriorPanel && !INSTANCE.isNotAvailableLabel(omniTagFramePrediction8.getTaskLabel())) {
                objCopy$default = obj;
                break;
            }
        }
        OmniTagFramePrediction omniTagFramePrediction9 = (OmniTagFramePrediction) objCopy$default;
        return omniTagFramePrediction9 != null ? omniTagFramePrediction9 : (OmniTagFramePrediction) CollectionsKt.firstOrNull((List) arrayList2);
    }

    public final boolean isNotAvailableLabel(String taskLabel) {
        Intrinsics.checkNotNullParameter(taskLabel, "taskLabel");
        return StringsKt.equals(taskLabel, NOT_AVAILABLE_LABEL, true);
    }
}
