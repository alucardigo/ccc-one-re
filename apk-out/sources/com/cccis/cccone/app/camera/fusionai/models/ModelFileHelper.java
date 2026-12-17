package com.cccis.cccone.app.camera.fusionai.models;

import android.content.Context;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.assets.AssetUtil;
import com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/models/ModelFileHelper;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ModelFileHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/models/ModelFileHelper$Companion;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "processBundledModel", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements KoinComponent {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public /* bridge */ Koin getKoin() {
            return super.getKoin();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object processBundledModel(Continuation<? super String> continuation) throws IOException {
            ModelFileHelper$Companion$processBundledModel$1 modelFileHelper$Companion$processBundledModel$1;
            Scope rootScope;
            if (continuation instanceof ModelFileHelper$Companion$processBundledModel$1) {
                modelFileHelper$Companion$processBundledModel$1 = (ModelFileHelper$Companion$processBundledModel$1) continuation;
                if ((modelFileHelper$Companion$processBundledModel$1.label & Integer.MIN_VALUE) != 0) {
                    modelFileHelper$Companion$processBundledModel$1.label -= Integer.MIN_VALUE;
                } else {
                    modelFileHelper$Companion$processBundledModel$1 = new ModelFileHelper$Companion$processBundledModel$1(this, continuation);
                }
            } else {
                modelFileHelper$Companion$processBundledModel$1 = new ModelFileHelper$Companion$processBundledModel$1(this, continuation);
            }
            ModelFileHelper$Companion$processBundledModel$1 modelFileHelper$Companion$processBundledModel$2 = modelFileHelper$Companion$processBundledModel$1;
            Object objCopyAssetToLocalFile$androidApp = modelFileHelper$Companion$processBundledModel$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = modelFileHelper$Companion$processBundledModel$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objCopyAssetToLocalFile$androidApp);
                Companion companion = this;
                if (companion instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) companion).getScope();
                } else {
                    rootScope = companion.getKoin().getScopeRegistry().getRootScope();
                }
                IModelPackageService iModelPackageService = (IModelPackageService) rootScope.get(Reflection.getOrCreateKotlinClass(IModelPackageService.class), null, null);
                AssetUtil.Companion companion2 = AssetUtil.INSTANCE;
                Context applicationContext = CCCOneApplication.INSTANCE.getInstance().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                String string = iModelPackageService.ensureModelsRoot().toString();
                modelFileHelper$Companion$processBundledModel$2.L$0 = SpillingKt.nullOutSpilledVariable(iModelPackageService);
                modelFileHelper$Companion$processBundledModel$2.label = 1;
                objCopyAssetToLocalFile$androidApp = companion2.copyAssetToLocalFile$androidApp(applicationContext, "secure/autolabel_v_2.0.0_nhwc_float16.tflite.bin", string, "autolabel_v_2.0.0_nhwc_float16.tflite.download.bin", modelFileHelper$Companion$processBundledModel$2);
                if (objCopyAssetToLocalFile$androidApp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCopyAssetToLocalFile$androidApp);
            }
            String absolutePath = ((File) objCopyAssetToLocalFile$androidApp).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
    }
}
