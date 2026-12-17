package com.cccis.cccone.rfmobilx.feature.common.pdf;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: PDFViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002*+B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007BE\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0006\u0010\u0010J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u001fJ%\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "<init>", "(Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;)V", "seen0", "", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/StateFlow;Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "Lkotlin/Lazy;", "downloadPDF", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFDocumentModel;", "cacheToDisk", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPdfAttachmentHeaderChanged", "", "newHeader", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "clearCache", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$common", "$serializer", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class PDFViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<PDFModel> _model;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    private final ISecureFileSystemCache fileSystemCache;
    private final StateFlow<PDFModel> model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PDFViewModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PDFViewModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PDFViewModel._childSerializers$_anonymous_$1();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(MutableStateFlow.class), new Annotation[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(StateFlow.class), new Annotation[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), new Annotation[0]);
    }

    /* JADX INFO: compiled from: PDFViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PDFViewModel> serializer() {
            return PDFViewModel$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PDFViewModel(int i, MutableStateFlow mutableStateFlow, StateFlow stateFlow, ISecureFileSystemCache iSecureFileSystemCache, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, PDFViewModel$$serializer.INSTANCE.getDescriptor());
        }
        this._model = mutableStateFlow;
        this.model = stateFlow;
        final PDFViewModel pDFViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = pDFViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
        this.fileSystemCache = iSecureFileSystemCache;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$common(PDFViewModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self._model);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.model);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.fileSystemCache);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PDFViewModel(PDFModel initialState, ISecureFileSystemCache fileSystemCache) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        final PDFViewModel pDFViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = pDFViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
        this.fileSystemCache = fileSystemCache;
        MutableStateFlow<PDFModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<PDFModel> getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$downloadPDF$2, reason: invalid class name */
    /* JADX INFO: compiled from: PDFViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFDocumentModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel$downloadPDF$2", f = "PDFViewModel.kt", i = {0, 0}, l = {50}, m = "invokeSuspend", n = {"pdfGuid", "$i$a$-let-PDFViewModel$downloadPDF$2$1"}, nl = {51}, s = {"L$1", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PDFDocumentModel>, Object> {
        final /* synthetic */ boolean $cacheToDisk;
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$cacheToDisk = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PDFViewModel.this.new AnonymousClass2(this.$cacheToDisk, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PDFDocumentModel> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x008b  */
        /* JADX WARN: Instruction removed from duplicated block: B:23:0x008b, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            String id;
            PDFViewModel pDFViewModel;
            boolean z;
            byte[] bytes;
            PDFViewModel pDFViewModel2;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PDFDocumentModel pdfDocument = PDFViewModel.this.getModel().getValue().getPdfDocument();
                PDFViewModel pDFViewModel3 = PDFViewModel.this;
                if (pdfDocument != null) {
                    return pDFViewModel3.getModel().getValue().getPdfDocument();
                }
                id = pDFViewModel3.getModel().getValue().getId();
                if (id != null) {
                    pDFViewModel = PDFViewModel.this;
                    z = this.$cacheToDisk;
                    bytes = pDFViewModel.fileSystemCache.getBytes(id);
                    if (bytes == null) {
                        IAttachmentService attachmentService = pDFViewModel.getAttachmentService();
                        this.L$0 = pDFViewModel;
                        this.L$1 = id;
                        this.Z$0 = z;
                        this.I$0 = 0;
                        this.label = 1;
                        Object objDownloadPDFAttachment = attachmentService.downloadPDFAttachment(id, this);
                        if (objDownloadPDFAttachment == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pDFViewModel2 = pDFViewModel;
                        obj = objDownloadPDFAttachment;
                        z2 = z;
                    }
                    PDFDocumentModel pDFDocumentModel = new PDFDocumentModel(id, bytes);
                    if (z) {
                        pDFViewModel.fileSystemCache.setBytes(id, bytes);
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully cached PDF document for guid: " + id, null, 2, null);
                    }
                    pDFViewModel._model.setValue(PDFModel.copy$default(pDFViewModel.getModel().getValue(), null, null, null, pDFDocumentModel, 7, null));
                }
                return PDFViewModel.this.getModel().getValue().getPdfDocument();
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = this.Z$0;
            id = (String) this.L$1;
            pDFViewModel2 = (PDFViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            bytes = (byte[]) obj;
            z = z2;
            pDFViewModel = pDFViewModel2;
            PDFDocumentModel pDFDocumentModel2 = new PDFDocumentModel(id, bytes);
            if (z) {
                pDFViewModel.fileSystemCache.setBytes(id, bytes);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully cached PDF document for guid: " + id, null, 2, null);
            }
            pDFViewModel._model.setValue(PDFModel.copy$default(pDFViewModel.getModel().getValue(), null, null, null, pDFDocumentModel2, 7, null));
            return PDFViewModel.this.getModel().getValue().getPdfDocument();
        }
    }

    public static /* synthetic */ Object downloadPDF$default(PDFViewModel pDFViewModel, boolean z, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            z = true;
        }
        return pDFViewModel.downloadPDF(z, continuation);
    }

    public final Object downloadPDF(boolean z, Continuation<? super PDFDocumentModel> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(z, null), continuation);
    }

    public final void onPdfAttachmentHeaderChanged(AttachmentHeader newHeader) {
        Intrinsics.checkNotNullParameter(newHeader, "newHeader");
        MutableStateFlow<PDFModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PDFModel.copy$default(mutableStateFlow.getValue(), newHeader.getGuid(), null, null, null, 6, null));
    }

    public final void clearCache() {
        String id;
        PDFModel value = this.model.getValue();
        if (value == null || (id = value.getId()) == null || !this.fileSystemCache.remove(id)) {
            return;
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully removed cached PDF document", null, 2, null);
    }
}
