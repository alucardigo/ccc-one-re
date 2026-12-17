package com.cccis.cccone.rfmobilex.workfilecommon;

import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache;
import com.cccis.cccone.rfmobilex.photos.util.PhotoCountMatcher;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: SharedWorkfileViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002OPB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001f\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010!J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$J\u0014\u0010%\u001a\u00020\u001c2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0'J\u0010\u0010(\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010*J\u0014\u0010+\u001a\u00020\u001c2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0'J\u0014\u0010.\u001a\u00020\u001c2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000'J\u0014\u00101\u001a\u00020\u001c2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030'J\u0018\u00104\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010\u001e2\u0006\u00106\u001a\u00020-J\u0010\u00107\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u00010-J\u000e\u00109\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u001e2\b\u0010<\u001a\u0004\u0018\u00010-J*\u0010=\u001a\u00020>2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0'2\b\u0010?\u001a\u0004\u0018\u00010-2\b\u0010@\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010A\u001a\u00020\u001c2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0'J\u001a\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u001eJ\u001c\u0010G\u001a\u0004\u0018\u00010\u001e2\u0006\u0010D\u001a\u00020E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u001eJ\"\u0010H\u001a\u00020I2\u0006\u0010D\u001a\u00020E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u001e2\u0006\u0010J\u001a\u00020CJ.\u0010K\u001a\u0004\u0018\u00010-2\u0006\u0010D\u001a\u00020E2\b\b\u0002\u0010L\u001a\u00020\u001e2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010NR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019¨\u0006Q"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "photoCountMatcher", "Lcom/cccis/cccone/rfmobilex/photos/util/PhotoCountMatcher;", "getPhotoCountMatcher", "()Lcom/cccis/cccone/rfmobilex/photos/util/PhotoCountMatcher;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "Lkotlin/Lazy;", "fusionAISessionCache", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/IFusionAISessionCache;", "getFusionAISessionCache", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/IFusionAISessionCache;", "fusionAISessionCache$delegate", "updatePrimaryPhoto", "", "guid", "", "updateVehicleInfo", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "updateContactInfo", "contact", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "updateContacts", "contacts", "", "updateClaimInfo", "claim", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "updateAttachments", "attachments", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "updateRepairPhases", "repairPhases", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "updateSOPPhases", "sopPhases", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase;", "replaceAttachment", "existingAttachmentGuid", "newAttachment", "updatePrimaryAttachment", "attachmentHeader", "removeAttachment", "removeAttachmentAndUpdatePrimaryAttachment", "removedGuid", "newPrimaryAttachment", "applyPrimaryAttachmentUpdate", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel$PrimaryAttachmentUpdate;", "requestedPrimary", "defaultPrimaryGuid", "addAttachments", "classificationExists", "", "classification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "preferredLabel", "generateMultipleClassificationLabel", "generateAttachmentLabel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel$AttachmentLabelGenerationResult;", "isRetakeMode", "updateFavoriteAttachmentForClassification", "labelName", "excludedAttachmentGuid", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PrimaryAttachmentUpdate", "AttachmentLabelGenerationResult", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedWorkfileViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<SharedWorkfileModel> _model;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;

    /* JADX INFO: renamed from: fusionAISessionCache$delegate, reason: from kotlin metadata */
    private final Lazy fusionAISessionCache;
    private final StateFlow<SharedWorkfileModel> model;
    private final PhotoCountMatcher photoCountMatcher;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel$updateFavoriteAttachmentForClassification$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedWorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel", f = "SharedWorkfileViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {290}, m = "updateFavoriteAttachmentForClassification", n = {"classification", "labelName", "excludedAttachmentGuid", "attachmentsWithoutExcluded", "replacementAttachment", "updatedAttachment", "needsPromotion"}, nl = {295}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedWorkfileViewModel.this.updateFavoriteAttachmentForClassification(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedWorkfileViewModel(SharedWorkfileModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<SharedWorkfileModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.photoCountMatcher = new PhotoCountMatcher();
        final SharedWorkfileViewModel sharedWorkfileViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = sharedWorkfileViewModel;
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
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.fusionAISessionCache = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<IFusionAISessionCache>() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IFusionAISessionCache invoke() {
                Scope rootScope;
                KoinComponent koinComponent = sharedWorkfileViewModel;
                Qualifier qualifier2 = objArr2;
                Function0<? extends ParametersHolder> function0 = objArr3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IFusionAISessionCache.class), qualifier2, function0);
            }
        });
    }

    public final StateFlow<SharedWorkfileModel> getModel() {
        return this.model;
    }

    public final PhotoCountMatcher getPhotoCountMatcher() {
        return this.photoCountMatcher;
    }

    private final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    public final IFusionAISessionCache getFusionAISessionCache() {
        return (IFusionAISessionCache) this.fusionAISessionCache.getValue();
    }

    public final void updatePrimaryPhoto(String guid) {
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : guid, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateVehicleInfo(Vehicle vehicle) {
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : vehicle, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateContactInfo(WorkfileContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : contact, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateContacts(List<WorkfileContact> contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : contacts, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateClaimInfo(Claim claim) {
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : claim, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateAttachments(List<AttachmentHeader> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : attachments, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateRepairPhases(List<RepairPhase> repairPhases) {
        Intrinsics.checkNotNullParameter(repairPhases, "repairPhases");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : repairPhases, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updateSOPPhases(List<WorkFileSopPhase> sopPhases) {
        Intrinsics.checkNotNullParameter(sopPhases, "sopPhases");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : null, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : sopPhases, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void replaceAttachment(String existingAttachmentGuid, AttachmentHeader newAttachment) {
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(newAttachment, "newAttachment");
        List<AttachmentHeader> attachments = this.model.getValue().getAttachments();
        String str = existingAttachmentGuid;
        if (str != null && !StringsKt.isBlank(str)) {
            List<AttachmentHeader> list = attachments;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            boolean z = false;
            for (AttachmentHeader attachmentHeader : list) {
                if (Intrinsics.areEqual(attachmentHeader.getGuid(), existingAttachmentGuid)) {
                    z = true;
                    attachmentHeader = newAttachment;
                }
                arrayList.add(attachmentHeader);
            }
            arrayListPlus = arrayList;
            if (!z) {
                arrayListPlus = CollectionsKt.plus((Collection<? extends AttachmentHeader>) arrayListPlus, newAttachment);
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : attachments) {
                if (!Intrinsics.areEqual(((AttachmentHeader) obj).getGuid(), newAttachment.getGuid())) {
                    arrayList2.add(obj);
                }
            }
            arrayListPlus = CollectionsKt.plus((Collection<? extends AttachmentHeader>) arrayList2, newAttachment);
        }
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : arrayListPlus, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void updatePrimaryAttachment(AttachmentHeader attachmentHeader) {
        String str = null;
        String guid = attachmentHeader != null ? attachmentHeader.getGuid() : null;
        boolean zAreEqual = attachmentHeader != null ? Intrinsics.areEqual((Object) attachmentHeader.isPrimary(), (Object) true) : false;
        String primaryPhotoGuid = this._model.getValue().getPrimaryPhotoGuid();
        if (zAreEqual) {
            str = guid;
        } else if (!Intrinsics.areEqual(primaryPhotoGuid, guid)) {
            str = primaryPhotoGuid;
        }
        PrimaryAttachmentUpdate primaryAttachmentUpdateApplyPrimaryAttachmentUpdate = applyPrimaryAttachmentUpdate(this._model.getValue().getAttachments(), attachmentHeader, str);
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : primaryAttachmentUpdateApplyPrimaryAttachmentUpdate.getPrimaryPhotoGuid(), (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : primaryAttachmentUpdateApplyPrimaryAttachmentUpdate.getAttachments(), (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void removeAttachment(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        List<AttachmentHeader> attachments = this.model.getValue().getAttachments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : attachments) {
            if (!Intrinsics.areEqual(((AttachmentHeader) obj).getGuid(), guid)) {
                arrayList.add(obj);
            }
        }
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : arrayList, (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public final void removeAttachmentAndUpdatePrimaryAttachment(String removedGuid, AttachmentHeader newPrimaryAttachment) {
        Intrinsics.checkNotNullParameter(removedGuid, "removedGuid");
        List<AttachmentHeader> attachments = this._model.getValue().getAttachments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : attachments) {
            if (!Intrinsics.areEqual(((AttachmentHeader) obj).getGuid(), removedGuid)) {
                arrayList.add(obj);
            }
        }
        PrimaryAttachmentUpdate primaryAttachmentUpdateApplyPrimaryAttachmentUpdate = applyPrimaryAttachmentUpdate(arrayList, newPrimaryAttachment, null);
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : primaryAttachmentUpdateApplyPrimaryAttachmentUpdate.getPrimaryPhotoGuid(), (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : primaryAttachmentUpdateApplyPrimaryAttachmentUpdate.getAttachments(), (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    /* JADX INFO: compiled from: SharedWorkfileViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel$PrimaryAttachmentUpdate;", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "primaryPhotoGuid", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getAttachments", "()Ljava/util/List;", "getPrimaryPhotoGuid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final /* data */ class PrimaryAttachmentUpdate {
        private final List<AttachmentHeader> attachments;
        private final String primaryPhotoGuid;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrimaryAttachmentUpdate copy$default(PrimaryAttachmentUpdate primaryAttachmentUpdate, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = primaryAttachmentUpdate.attachments;
            }
            if ((i & 2) != 0) {
                str = primaryAttachmentUpdate.primaryPhotoGuid;
            }
            return primaryAttachmentUpdate.copy(list, str);
        }

        public final List<AttachmentHeader> component1() {
            return this.attachments;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrimaryPhotoGuid() {
            return this.primaryPhotoGuid;
        }

        public final PrimaryAttachmentUpdate copy(List<AttachmentHeader> attachments, String primaryPhotoGuid) {
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            return new PrimaryAttachmentUpdate(attachments, primaryPhotoGuid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryAttachmentUpdate)) {
                return false;
            }
            PrimaryAttachmentUpdate primaryAttachmentUpdate = (PrimaryAttachmentUpdate) other;
            return Intrinsics.areEqual(this.attachments, primaryAttachmentUpdate.attachments) && Intrinsics.areEqual(this.primaryPhotoGuid, primaryAttachmentUpdate.primaryPhotoGuid);
        }

        public int hashCode() {
            int iHashCode = this.attachments.hashCode() * 31;
            String str = this.primaryPhotoGuid;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "PrimaryAttachmentUpdate(attachments=" + this.attachments + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ")";
        }

        public PrimaryAttachmentUpdate(List<AttachmentHeader> attachments, String str) {
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            this.attachments = attachments;
            this.primaryPhotoGuid = str;
        }

        public final List<AttachmentHeader> getAttachments() {
            return this.attachments;
        }

        public final String getPrimaryPhotoGuid() {
            return this.primaryPhotoGuid;
        }
    }

    /* JADX INFO: compiled from: SharedWorkfileViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel$AttachmentLabelGenerationResult;", "", "classificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "label", "", "<init>", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;)V", "getClassificationType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachmentLabelGenerationResult {
        private final AttachmentClassificationType classificationType;
        private final String label;

        public static /* synthetic */ AttachmentLabelGenerationResult copy$default(AttachmentLabelGenerationResult attachmentLabelGenerationResult, AttachmentClassificationType attachmentClassificationType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = attachmentLabelGenerationResult.classificationType;
            }
            if ((i & 2) != 0) {
                str = attachmentLabelGenerationResult.label;
            }
            return attachmentLabelGenerationResult.copy(attachmentClassificationType, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final AttachmentLabelGenerationResult copy(AttachmentClassificationType classificationType, String label) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new AttachmentLabelGenerationResult(classificationType, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AttachmentLabelGenerationResult)) {
                return false;
            }
            AttachmentLabelGenerationResult attachmentLabelGenerationResult = (AttachmentLabelGenerationResult) other;
            return this.classificationType == attachmentLabelGenerationResult.classificationType && Intrinsics.areEqual(this.label, attachmentLabelGenerationResult.label);
        }

        public int hashCode() {
            int iHashCode = this.classificationType.hashCode() * 31;
            String str = this.label;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AttachmentLabelGenerationResult(classificationType=" + this.classificationType + ", label=" + this.label + ")";
        }

        public AttachmentLabelGenerationResult(AttachmentClassificationType classificationType, String str) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
            this.label = str;
        }

        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    private final PrimaryAttachmentUpdate applyPrimaryAttachmentUpdate(List<AttachmentHeader> attachments, AttachmentHeader requestedPrimary, String defaultPrimaryGuid) {
        String guid;
        Object obj = null;
        String guid2 = requestedPrimary != null ? requestedPrimary.getGuid() : null;
        boolean zAreEqual = requestedPrimary != null ? Intrinsics.areEqual((Object) requestedPrimary.isPrimary(), (Object) true) : false;
        List<AttachmentHeader> list = attachments;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AttachmentHeader attachmentHeaderCopy$default : list) {
            if (guid2 == null && Intrinsics.areEqual((Object) attachmentHeaderCopy$default.isPrimary(), (Object) true)) {
                attachmentHeaderCopy$default = AttachmentHeader.copy$default(attachmentHeaderCopy$default, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, false, false, null, false, 8380415, null);
            } else if (Intrinsics.areEqual(attachmentHeaderCopy$default.getGuid(), guid2)) {
                attachmentHeaderCopy$default = AttachmentHeader.copy$default(attachmentHeaderCopy$default, false, null, null, false, null, null, null, null, null, null, null, null, null, true, null, null, null, null, false, false, false, null, false, 8380415, null);
            } else if (zAreEqual && Intrinsics.areEqual((Object) attachmentHeaderCopy$default.isPrimary(), (Object) true)) {
                attachmentHeaderCopy$default = AttachmentHeader.copy$default(attachmentHeaderCopy$default, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, false, false, null, false, 8380415, null);
            }
            arrayList.add(attachmentHeaderCopy$default);
        }
        ArrayList arrayList2 = arrayList;
        for (Object obj2 : arrayList2) {
            if (Intrinsics.areEqual((Object) ((AttachmentHeader) obj2).isPrimary(), (Object) true)) {
                obj = obj2;
                break;
            }
        }
        AttachmentHeader attachmentHeader = (AttachmentHeader) obj;
        if (attachmentHeader == null || (guid = attachmentHeader.getGuid()) == null) {
            guid = defaultPrimaryGuid;
        }
        return new PrimaryAttachmentUpdate(arrayList2, guid);
    }

    public final void addAttachments(List<AttachmentHeader> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        MutableStateFlow<SharedWorkfileModel> mutableStateFlow = this._model;
        SharedWorkfileModel value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.repairOrderNumber : null, (7935 & 4) != 0 ? value.isNative : false, (7935 & 8) != 0 ? value.vehicle : null, (7935 & 16) != 0 ? value.primaryContact : null, (7935 & 32) != 0 ? value.contacts : null, (7935 & 64) != 0 ? value.primaryPhotoGuid : null, (7935 & 128) != 0 ? value.claimInfo : null, (7935 & 256) != 0 ? value.attachments : CollectionsKt.plus((Collection) this.model.getValue().getAttachments(), (Iterable) attachments), (7935 & 512) != 0 ? value.repairPhases : null, (7935 & 1024) != 0 ? value.sopPhases : null, (7935 & 2048) != 0 ? value.isCarwiseEnabled : false, (7935 & 4096) != 0 ? value.isCommunicating : false));
    }

    public static /* synthetic */ boolean classificationExists$default(SharedWorkfileViewModel sharedWorkfileViewModel, AttachmentClassificationType attachmentClassificationType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return sharedWorkfileViewModel.classificationExists(attachmentClassificationType, str);
    }

    public final boolean classificationExists(AttachmentClassificationType classification, String preferredLabel) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        if (preferredLabel == null || StringsKt.isBlank(preferredLabel)) {
            preferredLabel = null;
        }
        if (preferredLabel != null) {
            return this.photoCountMatcher.countMatchingAttachments(this.model.getValue().getAttachments(), classification, preferredLabel) > 0;
        }
        if (classification == AttachmentClassificationType.Undefined) {
            return false;
        }
        List<AttachmentHeader> attachments = this.model.getValue().getAttachments();
        if ((attachments instanceof Collection) && attachments.isEmpty()) {
            return false;
        }
        Iterator<T> it = attachments.iterator();
        while (it.hasNext()) {
            if (((AttachmentHeader) it.next()).getClassification() == classification) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ String generateMultipleClassificationLabel$default(SharedWorkfileViewModel sharedWorkfileViewModel, AttachmentClassificationType attachmentClassificationType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return sharedWorkfileViewModel.generateMultipleClassificationLabel(attachmentClassificationType, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0073  */
    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:15:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    public final String generateMultipleClassificationLabel(AttachmentClassificationType classification, String preferredLabel) {
        AttachmentClassificationType attachmentClassificationType;
        Intrinsics.checkNotNullParameter(classification, "classification");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Attachments:", null, 2, null);
        for (AttachmentHeader attachmentHeader : this._model.getValue().getAttachments()) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "  guid=" + attachmentHeader.getGuid() + ", classification=" + attachmentHeader.getClassification() + ", label=" + attachmentHeader.getLabel(), null, 2, null);
        }
        if (preferredLabel != null) {
            if (StringsKt.isBlank(preferredLabel)) {
                preferredLabel = null;
            }
            if (preferredLabel == null) {
                if (classification == AttachmentClassificationType.Undefined) {
                    attachmentClassificationType = null;
                } else {
                    attachmentClassificationType = classification;
                }
                if (attachmentClassificationType != null) {
                    preferredLabel = attachmentClassificationType.getDisplayLabel();
                } else {
                    preferredLabel = null;
                }
            }
        } else {
            if (classification == AttachmentClassificationType.Undefined) {
                attachmentClassificationType = null;
            } else {
                attachmentClassificationType = classification;
            }
            if (attachmentClassificationType != null) {
                preferredLabel = attachmentClassificationType.getDisplayLabel();
            } else {
                preferredLabel = null;
            }
        }
        String str = preferredLabel;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return preferredLabel + " (" + (this.photoCountMatcher.countMatchingAttachments(this._model.getValue().getAttachments(), classification, preferredLabel) + 1) + ")";
    }

    public static /* synthetic */ AttachmentLabelGenerationResult generateAttachmentLabel$default(SharedWorkfileViewModel sharedWorkfileViewModel, AttachmentClassificationType attachmentClassificationType, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return sharedWorkfileViewModel.generateAttachmentLabel(attachmentClassificationType, str, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final AttachmentLabelGenerationResult generateAttachmentLabel(AttachmentClassificationType classification, String preferredLabel, boolean isRetakeMode) {
        AttachmentClassificationType attachmentClassificationType;
        Intrinsics.checkNotNullParameter(classification, "classification");
        String strGenerateMultipleClassificationLabel = null;
        if (preferredLabel != null) {
            if (StringsKt.isBlank(preferredLabel)) {
                preferredLabel = null;
            }
            if (preferredLabel == null) {
                if (classification == AttachmentClassificationType.Undefined) {
                    attachmentClassificationType = null;
                } else {
                    attachmentClassificationType = classification;
                }
                if (attachmentClassificationType != null) {
                    preferredLabel = attachmentClassificationType.getDisplayLabel();
                } else {
                    preferredLabel = null;
                }
            }
        } else {
            if (classification == AttachmentClassificationType.Undefined) {
                attachmentClassificationType = null;
            } else {
                attachmentClassificationType = classification;
            }
            if (attachmentClassificationType != null) {
                preferredLabel = attachmentClassificationType.getDisplayLabel();
            } else {
                preferredLabel = null;
            }
        }
        boolean zClassificationExists = classificationExists(classification, preferredLabel);
        if (zClassificationExists && !isRetakeMode) {
            strGenerateMultipleClassificationLabel = generateMultipleClassificationLabel(classification, preferredLabel);
        }
        if (zClassificationExists) {
            classification = AttachmentClassificationType.Undefined;
        }
        if (strGenerateMultipleClassificationLabel != null) {
            preferredLabel = strGenerateMultipleClassificationLabel;
        }
        return new AttachmentLabelGenerationResult(classification, preferredLabel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object updateFavoriteAttachmentForClassification(AttachmentClassificationType attachmentClassificationType, String str, String str2, Continuation<? super AttachmentHeader> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object next;
        AttachmentHeader attachmentHeaderCopy$default;
        List<AttachmentHeader> list;
        Object next2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<AttachmentHeader> attachments = this.model.getValue().getAttachments();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : attachments) {
                if (!Intrinsics.areEqual(((AttachmentHeader) obj2).getGuid(), str2)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (attachmentClassificationType == AttachmentClassificationType.Undefined) {
                updateAttachments(arrayList2);
                return null;
            }
            ArrayList arrayList3 = arrayList2;
            Iterator it = arrayList3.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AttachmentHeader) next).getClassification() != attachmentClassificationType);
            AttachmentHeader attachmentHeader = (AttachmentHeader) next;
            if (attachmentHeader == null) {
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    AttachmentHeader attachmentHeader2 = (AttachmentHeader) next2;
                    if (attachmentHeader2.getClassification() == null || attachmentHeader2.getClassification() == AttachmentClassificationType.Undefined) {
                        String label = attachmentHeader2.getLabel();
                        if (label != null && StringsKt.startsWith$default(label, str, false, 2, (Object) null)) {
                            break;
                        }
                    }
                }
                attachmentHeader = (AttachmentHeader) next2;
            }
            if (attachmentHeader == null) {
                updateAttachments(arrayList2);
                return null;
            }
            int i2 = (attachmentHeader.getClassification() == attachmentClassificationType && Intrinsics.areEqual(attachmentHeader.getLabel(), str)) ? 0 : 1;
            if (i2 == 0) {
                updateAttachments(arrayList2);
                return attachmentHeader;
            }
            AttachmentHeader attachmentHeader3 = attachmentHeader;
            attachmentHeaderCopy$default = AttachmentHeader.copy$default(attachmentHeader3, false, null, str, false, attachmentClassificationType, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, true, 4194283, null);
            IAttachmentService attachmentService = getAttachmentService();
            Long lBoxLong = Boxing.boxLong(this.model.getValue().getWorkfileId());
            List<AttachmentHeader> listListOf = CollectionsKt.listOf(attachmentHeaderCopy$default);
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass2.L$3 = arrayList2;
            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(attachmentHeader3);
            anonymousClass2.L$5 = attachmentHeaderCopy$default;
            anonymousClass2.I$0 = i2;
            anonymousClass2.label = 1;
            if (attachmentService.updateAttachments(lBoxLong, listListOf, anonymousClass2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass2.I$0;
            attachmentHeaderCopy$default = (AttachmentHeader) anonymousClass2.L$5;
            list = (List) anonymousClass2.L$3;
            ResultKt.throwOnFailure(obj);
        }
        List<AttachmentHeader> list2 = list;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (AttachmentHeader attachmentHeader4 : list2) {
            if (Intrinsics.areEqual(attachmentHeader4.getGuid(), attachmentHeaderCopy$default.getGuid())) {
                attachmentHeader4 = attachmentHeaderCopy$default;
            }
            arrayList4.add(attachmentHeader4);
        }
        updateAttachments(arrayList4);
        return attachmentHeaderCopy$default;
    }

    public static /* synthetic */ Object updateFavoriteAttachmentForClassification$default(SharedWorkfileViewModel sharedWorkfileViewModel, AttachmentClassificationType attachmentClassificationType, String str, String str2, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            str = attachmentClassificationType.getDisplayLabel();
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return sharedWorkfileViewModel.updateFavoriteAttachmentForClassification(attachmentClassificationType, str, str2, continuation);
    }
}
