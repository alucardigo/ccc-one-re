package com.cccis.cccone.rfmobilex.fusionai.viewModels.core;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifactStatus;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifactType;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.util.PhotoClassificationUtil;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import io.ktor.http.ContentType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: BaseFusionAIViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0017J.\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0094@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0013H\u0004J\u001e\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H$J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020)0'H$J\u0016\u0010*\u001a\u00020\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001c0'H$J\u0016\u0010,\u001a\u00020\u000f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020)0'H$J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u000200H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¤\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u00061"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/core/BaseFusionAIViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "<init>", "()V", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "getFileSystemCache", "()Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "fileSystemCache$delegate", "Lkotlin/Lazy;", "shouldCachePhotos", "", "getShouldCachePhotos", "()Z", "onPhotoClassified", "", "predictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", ContentType.Image.TYPE, "", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "framePrediction", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processClassifiedPhoto", "classification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;[BLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createArtifact", "label", "", "probability", "", "cacheImage", "artifactId", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentArtifacts", "", "getCurrentClassifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "updateArtifacts", "artifacts", "updateClassifiedArtifacts", "classifiedArtifacts", "onClassificationWorkflowUpdated", "classifiedCount", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseFusionAIViewModel extends CCCSharedViewModelBase {

    /* JADX INFO: renamed from: fileSystemCache$delegate, reason: from kotlin metadata */
    private final Lazy fileSystemCache;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel$processClassifiedPhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseFusionAIViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel", f = "BaseFusionAIViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {130, 150}, m = "processClassifiedPhoto$suspendImpl", n = {"$this", "classification", "artifact", ContentType.Image.TYPE, "framePrediction", "existingClassification", "existingArtifact", "artifacts", "classifiedArtifacts", "photoClassification", "action", "shouldReplaceClassification", "$this", "classification", "artifact", ContentType.Image.TYPE, "framePrediction", "existingClassification", "existingArtifact", "artifacts", "classifiedArtifacts", "shouldReplaceClassification"}, nl = {133, 155}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseFusionAIViewModel.processClassifiedPhoto$suspendImpl(BaseFusionAIViewModel.this, null, null, null, null, this);
        }
    }

    protected abstract List<FusionAIArtifact> getCurrentArtifacts();

    protected abstract List<FusionAIClassifiedPhotoArtifact> getCurrentClassifiedArtifacts();

    protected abstract boolean getShouldCachePhotos();

    protected void onClassificationWorkflowUpdated(int classifiedCount) {
    }

    public Object onPhotoClassified(OmniTagFramePrediction omniTagFramePrediction, byte[] bArr, Continuation<? super Unit> continuation) throws Exception {
        return onPhotoClassified$suspendImpl(this, omniTagFramePrediction, bArr, continuation);
    }

    public Object onPhotoClassified(OmniTagPredictionResult omniTagPredictionResult, byte[] bArr, Continuation<? super Unit> continuation) throws Exception {
        return onPhotoClassified$suspendImpl(this, omniTagPredictionResult, bArr, continuation);
    }

    protected Object processClassifiedPhoto(PhotoPredictionClassification photoPredictionClassification, FusionAIArtifact fusionAIArtifact, byte[] bArr, OmniTagFramePrediction omniTagFramePrediction, Continuation<? super Unit> continuation) {
        return processClassifiedPhoto$suspendImpl(this, photoPredictionClassification, fusionAIArtifact, bArr, omniTagFramePrediction, continuation);
    }

    protected abstract void updateArtifacts(List<FusionAIArtifact> artifacts);

    protected abstract void updateClassifiedArtifacts(List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts);

    /* JADX WARN: Multi-variable type inference failed */
    public BaseFusionAIViewModel() {
        final BaseFusionAIViewModel baseFusionAIViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.fileSystemCache = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<ISecureFileSystemCache>() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ISecureFileSystemCache invoke() {
                Scope rootScope;
                KoinComponent koinComponent = baseFusionAIViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), qualifier2, function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ISecureFileSystemCache getFileSystemCache() {
        return (ISecureFileSystemCache) this.fileSystemCache.getValue();
    }

    static /* synthetic */ Object onPhotoClassified$suspendImpl(BaseFusionAIViewModel baseFusionAIViewModel, OmniTagPredictionResult omniTagPredictionResult, byte[] bArr, Continuation<? super Unit> continuation) throws Exception {
        Object objOnPhotoClassified;
        if (!PhotoClassificationUtil.INSTANCE.isRelevantClassification(omniTagPredictionResult.getHeads())) {
            return Unit.INSTANCE;
        }
        OmniTagFramePrediction omniTagFramePredictionSelectTopPrediction = PhotoClassificationUtil.INSTANCE.selectTopPrediction(omniTagPredictionResult);
        return (omniTagFramePredictionSelectTopPrediction != null && (objOnPhotoClassified = baseFusionAIViewModel.onPhotoClassified(omniTagFramePredictionSelectTopPrediction, bArr, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objOnPhotoClassified : Unit.INSTANCE;
    }

    static /* synthetic */ Object onPhotoClassified$suspendImpl(BaseFusionAIViewModel baseFusionAIViewModel, OmniTagFramePrediction omniTagFramePrediction, byte[] bArr, Continuation<? super Unit> continuation) throws Exception {
        PhotoPredictionClassification photoPredictionClassification = omniTagFramePrediction.getPhotoPredictionClassification();
        if (photoPredictionClassification != null) {
            Object objProcessClassifiedPhoto = baseFusionAIViewModel.processClassifiedPhoto(photoPredictionClassification, baseFusionAIViewModel.createArtifact(photoPredictionClassification.getPredictionLabel(), omniTagFramePrediction.getProbability(), bArr), bArr, omniTagFramePrediction, continuation);
            return objProcessClassifiedPhoto == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessClassifiedPhoto : Unit.INSTANCE;
        }
        PhotoClassificationUtil.INSTANCE.logClassificationDecision(omniTagFramePrediction.getTask().getRawValue() + "/" + omniTagFramePrediction.getTaskLabel(), omniTagFramePrediction.getProbability(), PhotoClassificationUtil.ClassificationAction.IGNORED_UNSUPPORTED);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x023b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0273  */
    /* JADX WARN: Code duplicated, block: B:73:0x0281  */
    /* JADX WARN: Code duplicated, block: B:74:0x0286  */
    /* JADX WARN: Code duplicated, block: B:76:0x0289  */
    /* JADX WARN: Code duplicated, block: B:77:0x028e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0295  */
    /* JADX WARN: Code duplicated, block: B:82:0x029e  */
    /* JADX WARN: Code duplicated, block: B:85:0x02dd  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x023b, please report this as an issue */
    static /* synthetic */ Object processClassifiedPhoto$suspendImpl(BaseFusionAIViewModel baseFusionAIViewModel, PhotoPredictionClassification photoPredictionClassification, FusionAIArtifact fusionAIArtifact, byte[] bArr, OmniTagFramePrediction omniTagFramePrediction, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object next;
        FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact;
        Object next2;
        FusionAIArtifact fusionAIArtifact2;
        boolean zShouldReplaceClassification;
        BaseFusionAIViewModel baseFusionAIViewModel2;
        List<FusionAIClassifiedPhotoArtifact> list;
        OmniTagFramePrediction omniTagFramePrediction2;
        FusionAIArtifact fusionAIArtifact3;
        byte[] bArr2;
        List<FusionAIArtifact> list2;
        PhotoPredictionClassification photoPredictionClassification2;
        PhotoClassificationUtil.ClassificationAction classificationAction;
        FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact2;
        List<FusionAIArtifact> list3;
        List<FusionAIClassifiedPhotoArtifact> list4;
        boolean z;
        PhotoClassificationUtil photoClassificationUtil;
        Float probability;
        float fFloatValue;
        Float probability2;
        String id;
        BaseFusionAIViewModel baseFusionAIViewModel3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = baseFusionAIViewModel.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = baseFusionAIViewModel.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Processing classified photo.  " + photoPredictionClassification.name(), null, 2, null);
            Iterator<T> it = baseFusionAIViewModel.getCurrentClassifiedArtifacts().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FusionAIClassifiedPhotoArtifact) next).getClassification().getPredictionLabel(), photoPredictionClassification.getPredictionLabel()));
            fusionAIClassifiedPhotoArtifact = (FusionAIClassifiedPhotoArtifact) next;
            Iterator<T> it2 = baseFusionAIViewModel.getCurrentArtifacts().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((FusionAIArtifact) next2).getName(), photoPredictionClassification.getPredictionLabel()));
            fusionAIArtifact2 = (FusionAIArtifact) next2;
            List<FusionAIArtifact> mutableList = CollectionsKt.toMutableList((Collection) baseFusionAIViewModel.getCurrentArtifacts());
            List<FusionAIClassifiedPhotoArtifact> mutableList2 = CollectionsKt.toMutableList((Collection) baseFusionAIViewModel.getCurrentClassifiedArtifacts());
            PhotoClassificationUtil photoClassificationUtil2 = PhotoClassificationUtil.INSTANCE;
            Float probability3 = fusionAIArtifact.getProbability();
            zShouldReplaceClassification = photoClassificationUtil2.shouldReplaceClassification(probability3 != null ? probability3.floatValue() : 0.0f, fusionAIClassifiedPhotoArtifact != null ? Boxing.boxFloat(fusionAIClassifiedPhotoArtifact.getPredictionProbability()) : null);
            if (zShouldReplaceClassification) {
                Float probability4 = fusionAIArtifact.getProbability();
                FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact3 = new FusionAIClassifiedPhotoArtifact(photoPredictionClassification, probability4 != null ? probability4.floatValue() : 0.0f, fusionAIArtifact, omniTagFramePrediction);
                if (fusionAIClassifiedPhotoArtifact != null) {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Removing existing classification for " + fusionAIClassifiedPhotoArtifact.getClassification() + " (" + fusionAIClassifiedPhotoArtifact.getPredictionProbability() + ")", null, 2, null);
                    Boxing.boxBoolean(mutableList2.remove(fusionAIClassifiedPhotoArtifact));
                }
                if (fusionAIClassifiedPhotoArtifact != null) {
                    classificationAction = PhotoClassificationUtil.ClassificationAction.REPLACED;
                } else {
                    classificationAction = PhotoClassificationUtil.ClassificationAction.ADDED;
                }
                PhotoClassificationUtil photoClassificationUtil3 = PhotoClassificationUtil.INSTANCE;
                String predictionLabel = photoPredictionClassification.getPredictionLabel();
                Float probability5 = fusionAIArtifact.getProbability();
                photoClassificationUtil3.logClassificationDecision(predictionLabel, probability5 != null ? probability5.floatValue() : 0.0f, classificationAction);
                mutableList2.add(fusionAIClassifiedPhotoArtifact3);
                if (baseFusionAIViewModel.getShouldCachePhotos()) {
                    String id2 = fusionAIClassifiedPhotoArtifact3.getArtifact().getId();
                    anonymousClass1.L$0 = baseFusionAIViewModel;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(photoPredictionClassification);
                    anonymousClass1.L$2 = fusionAIArtifact;
                    anonymousClass1.L$3 = bArr;
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(omniTagFramePrediction);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(fusionAIClassifiedPhotoArtifact);
                    anonymousClass1.L$6 = fusionAIArtifact2;
                    anonymousClass1.L$7 = mutableList;
                    anonymousClass1.L$8 = mutableList2;
                    anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(fusionAIClassifiedPhotoArtifact3);
                    anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(classificationAction);
                    anonymousClass1.Z$0 = zShouldReplaceClassification;
                    anonymousClass1.label = 1;
                    coroutine_suspended = coroutine_suspended;
                    if (baseFusionAIViewModel.cacheImage(id2, bArr, anonymousClass1) != coroutine_suspended) {
                        omniTagFramePrediction2 = omniTagFramePrediction;
                        fusionAIArtifact3 = fusionAIArtifact;
                        bArr2 = bArr;
                        fusionAIClassifiedPhotoArtifact2 = fusionAIClassifiedPhotoArtifact;
                        list3 = mutableList;
                        list4 = mutableList2;
                        photoPredictionClassification2 = photoPredictionClassification;
                        baseFusionAIViewModel2 = baseFusionAIViewModel;
                        z = zShouldReplaceClassification;
                    }
                }
                return coroutine_suspended;
            }
            PhotoClassificationUtil photoClassificationUtil4 = PhotoClassificationUtil.INSTANCE;
            String predictionLabel2 = photoPredictionClassification.getPredictionLabel();
            Float probability6 = fusionAIArtifact.getProbability();
            photoClassificationUtil4.logClassificationDecision(predictionLabel2, probability6 != null ? probability6.floatValue() : 0.0f, PhotoClassificationUtil.ClassificationAction.IGNORED_LOWER_PROBABILITY);
            baseFusionAIViewModel2 = baseFusionAIViewModel;
            list = mutableList2;
            omniTagFramePrediction2 = omniTagFramePrediction;
            fusionAIArtifact3 = fusionAIArtifact;
            bArr2 = bArr;
            list2 = mutableList;
            photoPredictionClassification2 = photoPredictionClassification;
            if (fusionAIArtifact2 != null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Removing existing artifact for " + fusionAIArtifact2.getName() + " (" + fusionAIArtifact2.getProbability() + ")", null, 2, null);
                Boxing.boxBoolean(list2.remove(fusionAIArtifact2));
            }
            photoClassificationUtil = PhotoClassificationUtil.INSTANCE;
            probability = fusionAIArtifact3.getProbability();
            if (probability != null) {
                fFloatValue = probability.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fusionAIArtifact2 != null) {
                probability2 = fusionAIArtifact2.getProbability();
            } else {
                probability2 = null;
            }
            if (photoClassificationUtil.shouldReplaceClassification(fFloatValue, probability2)) {
                list2.add(fusionAIArtifact3);
                if (baseFusionAIViewModel2.getShouldCachePhotos()) {
                    id = fusionAIArtifact3.getId();
                    anonymousClass1.L$0 = baseFusionAIViewModel2;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(photoPredictionClassification2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact3);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(bArr2);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(omniTagFramePrediction2);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(fusionAIClassifiedPhotoArtifact);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact2);
                    anonymousClass1.L$7 = list2;
                    anonymousClass1.L$8 = list;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.L$10 = null;
                    anonymousClass1.Z$0 = zShouldReplaceClassification;
                    anonymousClass1.label = 2;
                    if (baseFusionAIViewModel2.cacheImage(id, bArr2, anonymousClass1) != coroutine_suspended) {
                        baseFusionAIViewModel3 = baseFusionAIViewModel2;
                        baseFusionAIViewModel2 = baseFusionAIViewModel3;
                    }
                    return coroutine_suspended;
                }
            }
            baseFusionAIViewModel2.updateArtifacts(list2);
            baseFusionAIViewModel2.updateClassifiedArtifacts(list);
            baseFusionAIViewModel2.onClassificationWorkflowUpdated(list.size());
            return Unit.INSTANCE;
        }
        if (i == 1) {
            z = anonymousClass1.Z$0;
            list4 = (List) anonymousClass1.L$8;
            list3 = (List) anonymousClass1.L$7;
            fusionAIArtifact2 = (FusionAIArtifact) anonymousClass1.L$6;
            fusionAIClassifiedPhotoArtifact2 = (FusionAIClassifiedPhotoArtifact) anonymousClass1.L$5;
            omniTagFramePrediction2 = (OmniTagFramePrediction) anonymousClass1.L$4;
            bArr2 = (byte[]) anonymousClass1.L$3;
            fusionAIArtifact3 = (FusionAIArtifact) anonymousClass1.L$2;
            photoPredictionClassification2 = (PhotoPredictionClassification) anonymousClass1.L$1;
            baseFusionAIViewModel2 = (BaseFusionAIViewModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            coroutine_suspended = coroutine_suspended;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = anonymousClass1.Z$0;
            list = (List) anonymousClass1.L$8;
            list2 = (List) anonymousClass1.L$7;
            baseFusionAIViewModel3 = (BaseFusionAIViewModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        baseFusionAIViewModel2 = baseFusionAIViewModel3;
        baseFusionAIViewModel2.updateArtifacts(list2);
        baseFusionAIViewModel2.updateClassifiedArtifacts(list);
        baseFusionAIViewModel2.onClassificationWorkflowUpdated(list.size());
        return Unit.INSTANCE;
        zShouldReplaceClassification = z;
        list = list4;
        list2 = list3;
        fusionAIClassifiedPhotoArtifact = fusionAIClassifiedPhotoArtifact2;
        if (fusionAIArtifact2 != null) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Removing existing artifact for " + fusionAIArtifact2.getName() + " (" + fusionAIArtifact2.getProbability() + ")", null, 2, null);
            Boxing.boxBoolean(list2.remove(fusionAIArtifact2));
        }
        photoClassificationUtil = PhotoClassificationUtil.INSTANCE;
        probability = fusionAIArtifact3.getProbability();
        if (probability != null) {
            fFloatValue = probability.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (fusionAIArtifact2 != null) {
            probability2 = fusionAIArtifact2.getProbability();
        } else {
            probability2 = null;
        }
        if (photoClassificationUtil.shouldReplaceClassification(fFloatValue, probability2)) {
            list2.add(fusionAIArtifact3);
            if (baseFusionAIViewModel2.getShouldCachePhotos()) {
                id = fusionAIArtifact3.getId();
                anonymousClass1.L$0 = baseFusionAIViewModel2;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(photoPredictionClassification2);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact3);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(bArr2);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(omniTagFramePrediction2);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(fusionAIClassifiedPhotoArtifact);
                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact2);
                anonymousClass1.L$7 = list2;
                anonymousClass1.L$8 = list;
                anonymousClass1.L$9 = null;
                anonymousClass1.L$10 = null;
                anonymousClass1.Z$0 = zShouldReplaceClassification;
                anonymousClass1.label = 2;
                if (baseFusionAIViewModel2.cacheImage(id, bArr2, anonymousClass1) != coroutine_suspended) {
                    baseFusionAIViewModel3 = baseFusionAIViewModel2;
                    baseFusionAIViewModel2 = baseFusionAIViewModel3;
                }
                return coroutine_suspended;
            }
        }
        baseFusionAIViewModel2.updateArtifacts(list2);
        baseFusionAIViewModel2.updateClassifiedArtifacts(list);
        baseFusionAIViewModel2.onClassificationWorkflowUpdated(list.size());
        return Unit.INSTANCE;
    }

    protected final FusionAIArtifact createArtifact(String label, float probability, byte[] image) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(image, "image");
        return new FusionAIArtifact(Uuid.INSTANCE.random().toString(), FusionAIArtifactType.Image, label, Float.valueOf(probability), null, image, FusionAIArtifactStatus.New, 16, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel$cacheImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseFusionAIViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel$cacheImage$2", f = "BaseFusionAIViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $artifactId;
        final /* synthetic */ byte[] $image;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, byte[] bArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$artifactId = str;
            this.$image = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseFusionAIViewModel.this.new AnonymousClass2(this.$artifactId, this.$image, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseFusionAIViewModel.this.getFileSystemCache().setBytes(this.$artifactId, this.$image);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cacheImage(String str, byte[] bArr, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, bArr, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
