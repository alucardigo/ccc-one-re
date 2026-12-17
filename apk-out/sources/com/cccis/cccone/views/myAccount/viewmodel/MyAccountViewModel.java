package com.cccis.cccone.views.myAccount.viewmodel;

import android.graphics.Bitmap;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyAccountViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010L\u001a\u00020MH\u0096@¢\u0006\u0002\u0010NJ\u0010\u0010O\u001a\u00020M2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010P\u001a\u0002002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010Q\u001a\u000200H\u0002J\u0018\u0010R\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010Q\u001a\u000207H\u0002J\u0018\u0010S\u001a\u0004\u0018\u00010E2\u0006\u0010T\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010UJ\u0018\u0010V\u001a\u00020M2\b\u0010W\u001a\u0004\u0018\u00010\u001cH\u0096@¢\u0006\u0002\u0010UJ\b\u0010Y\u001a\u00020\u0014H\u0016J\b\u0010Z\u001a\u00020MH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001e\u0010\"\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010 R\u001e\u0010(\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b)\u0010$R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010 R\u001e\u0010-\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b.\u0010$R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010 R\u001e\u00103\u001a\u0002002\u0006\u0010!\u001a\u000200@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b4\u00105R\u0014\u00106\u001a\b\u0012\u0004\u0012\u0002070\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002070\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010 R\u001e\u0010:\u001a\u0002072\u0006\u0010!\u001a\u000207@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b;\u0010<R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010 R\u001e\u0010A\u001a\u00020>2\u0006\u0010!\u001a\u00020>@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bB\u0010CR\u0016\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010 R\"\u0010H\u001a\u0004\u0018\u00010E2\b\u0010!\u001a\u0004\u0018\u00010E@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0015R\u000e\u0010X\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;", "workerService", "Lcom/cccis/cccone/services/worker/IWorkerService;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "cache", "Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "<init>", "(Lcom/cccis/cccone/services/worker/IWorkerService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/views/myAccount/MyAccountCache;)V", "worker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "getWorker", "()Lcom/cccis/cccone/domainobjects/worker/Worker;", "setWorker", "(Lcom/cccis/cccone/domainobjects/worker/Worker;)V", "isEditAllowed", "", "()Z", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "getRepairFacility", "()Lcom/cccis/cccone/domainobjects/RepairFacility;", "_displayNameFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "displayNameFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getDisplayNameFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "displayName", "setDisplayName", "(Ljava/lang/String;)V", "_repairFacilityNameFlow", "repairFacilityNameFlow", "getRepairFacilityNameFlow", "repairFacilityName", "setRepairFacilityName", "_jobTitleFlow", "jobTitleFlow", "getJobTitleFlow", "jobTitle", "setJobTitle", "_contactInfoFlow", "Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;", "contactInfoFlow", "getContactInfoFlow", "contactInfo", "setContactInfo", "(Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;)V", "_emergencyContactInfoFlow", "Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;", "emergencyContactInfoFlow", "getEmergencyContactInfoFlow", "emergencyContactInfo", "setEmergencyContactInfo", "(Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;)V", "_workplaceInfoFlow", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyWorkplaceModel;", "workplaceInfoFlow", "getWorkplaceInfoFlow", "workplaceInfo", "setWorkplaceInfo", "(Lcom/cccis/cccone/views/myAccount/viewmodel/MyWorkplaceModel;)V", "_photoFlow", "Landroid/graphics/Bitmap;", "photoFlow", "getPhotoFlow", "photo", "setPhoto", "(Landroid/graphics/Bitmap;)V", "isProfileImageSet", "load", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateState", "copyContact", "update", "copyEmergencyContact", "downloadPhoto", "attachmentGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePhoto", "guid", "didDispose", "isDisposed", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountViewModel extends ViewModel implements IMyAccountViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<ContactInfoModel> _contactInfoFlow;
    private MutableStateFlow<String> _displayNameFlow;
    private MutableStateFlow<EmergencyContactInfoModel> _emergencyContactInfoFlow;
    private MutableStateFlow<String> _jobTitleFlow;
    private MutableStateFlow<Bitmap> _photoFlow;
    private MutableStateFlow<String> _repairFacilityNameFlow;
    private MutableStateFlow<MyWorkplaceModel> _workplaceInfoFlow;
    private final AppViewModel appVM;
    private final AttachmentService attachmentService;
    private final MyAccountCache cache;
    private ContactInfoModel contactInfo;
    private boolean didDispose;
    private String displayName;
    private EmergencyContactInfoModel emergencyContactInfo;
    private final boolean isEditAllowed;
    private String jobTitle;
    private Bitmap photo;
    private final RepairFacility repairFacility;
    private String repairFacilityName;
    private Worker worker;
    private final IWorkerService workerService;
    private MyWorkplaceModel workplaceInfo;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$downloadPhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyAccountViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel", f = "MyAccountViewModel.kt", i = {0, 1}, l = {144, 144}, m = "downloadPhoto", n = {"attachmentGuid", "attachmentGuid"}, nl = {144, 145}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyAccountViewModel.this.downloadPhoto(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyAccountViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel", f = "MyAccountViewModel.kt", i = {1, 1}, l = {106, 108, 112}, m = "load", n = {"it", "$i$a$-let-MyAccountViewModel$load$2"}, nl = {107, 109, 113}, s = {"L$0", "I$0"}, v = 2)
    static final class C10961 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10961(Continuation<? super C10961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyAccountViewModel.this.load(this);
        }
    }

    public MyAccountViewModel(IWorkerService workerService, AppViewModel appVM, AttachmentService attachmentService, MyAccountCache cache) {
        Intrinsics.checkNotNullParameter(workerService, "workerService");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.workerService = workerService;
        this.appVM = appVM;
        this.attachmentService = attachmentService;
        this.cache = cache;
        this.isEditAllowed = appVM.getUser().hasPermission(PermissionCodes.canEditMyProfile);
        RepairFacility repairFacilityRequireSelectedRepairFacility = appVM.requireSelectedRepairFacility();
        Intrinsics.checkNotNullExpressionValue(repairFacilityRequireSelectedRepairFacility, "requireSelectedRepairFacility(...)");
        this.repairFacility = repairFacilityRequireSelectedRepairFacility;
        this._displayNameFlow = StateFlowKt.MutableStateFlow("");
        this.displayName = "";
        this._repairFacilityNameFlow = StateFlowKt.MutableStateFlow("");
        this.repairFacilityName = "";
        this._jobTitleFlow = StateFlowKt.MutableStateFlow("");
        this.jobTitle = "";
        this._contactInfoFlow = StateFlowKt.MutableStateFlow(new ContactInfoModel(appVM, null, null, null, null, 30, null));
        this.contactInfo = new ContactInfoModel(appVM, null, null, null, null, 30, null);
        this._emergencyContactInfoFlow = StateFlowKt.MutableStateFlow(new EmergencyContactInfoModel(appVM, null, null, null, null, 30, null));
        this.emergencyContactInfo = new EmergencyContactInfoModel(appVM, null, null, null, null, 30, null);
        this._workplaceInfoFlow = StateFlowKt.MutableStateFlow(new MyWorkplaceModel(appVM, null, null, null, 14, null));
        this.workplaceInfo = new MyWorkplaceModel(appVM, null, null, null, 14, null);
        this._photoFlow = StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public Worker getWorker() {
        return this.worker;
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    /* JADX INFO: renamed from: isEditAllowed, reason: from getter */
    public boolean getIsEditAllowed() {
        return this.isEditAllowed;
    }

    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<String> getDisplayNameFlow() {
        return this._displayNameFlow;
    }

    private final void setDisplayName(String str) {
        this.displayName = str;
        this._displayNameFlow.setValue(str);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<String> getRepairFacilityNameFlow() {
        return this._repairFacilityNameFlow;
    }

    private final void setRepairFacilityName(String str) {
        this.repairFacilityName = str;
        this._repairFacilityNameFlow.setValue(str);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<String> getJobTitleFlow() {
        return this._jobTitleFlow;
    }

    private final void setJobTitle(String str) {
        this.jobTitle = str;
        this._jobTitleFlow.setValue(str);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<ContactInfoModel> getContactInfoFlow() {
        return this._contactInfoFlow;
    }

    private final void setContactInfo(ContactInfoModel contactInfoModel) {
        this.contactInfo = contactInfoModel;
        this._contactInfoFlow.setValue(contactInfoModel);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<EmergencyContactInfoModel> getEmergencyContactInfoFlow() {
        return this._emergencyContactInfoFlow;
    }

    private final void setEmergencyContactInfo(EmergencyContactInfoModel emergencyContactInfoModel) {
        this.emergencyContactInfo = emergencyContactInfoModel;
        this._emergencyContactInfoFlow.setValue(emergencyContactInfoModel);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<MyWorkplaceModel> getWorkplaceInfoFlow() {
        return this._workplaceInfoFlow;
    }

    private final void setWorkplaceInfo(MyWorkplaceModel myWorkplaceModel) {
        this.workplaceInfo = myWorkplaceModel;
        this._workplaceInfoFlow.setValue(myWorkplaceModel);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public StateFlow<Bitmap> getPhotoFlow() {
        return this._photoFlow;
    }

    private final void setPhoto(Bitmap bitmap) {
        this.photo = bitmap;
        this._photoFlow.setValue(bitmap);
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public boolean isProfileImageSet() {
        return this.photo != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
    
        if (r7.saveWorker(r6, r0) == r1) goto L33;
     */
    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object load(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws com.cccis.cccone.services.worker.WorkerServiceError, com.cccis.cccone.views.myAccount.viewmodel.MyAccountError.DownloadPhotoError {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel.C10961
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$load$1 r0 = (com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel.C10961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$load$1 r0 = new com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$load$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4f
            if (r2 == r5) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r7)
            goto Lb0
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            int r2 = r0.I$0
            java.lang.Object r2 = r0.L$1
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel r2 = (com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel) r2
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8a
        L47:
            java.lang.Object r2 = r0.L$0
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel r2 = (com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L4f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.cccis.cccone.services.worker.IWorkerService r7 = r6.workerService
            com.cccis.cccone.domainobjects.RepairFacility r2 = r6.repairFacility
            int r2 = r2.id
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = r7.getEmployeeInfo(r2, r0)
            if (r7 != r1) goto L63
            goto Laf
        L63:
            r2 = r6
        L64:
            com.cccis.cccone.domainobjects.worker.Worker r7 = (com.cccis.cccone.p002domainobjects.worker.Worker) r7
            r2.setWorker(r7)
            com.cccis.cccone.domainobjects.worker.Worker r7 = r6.getWorker()
            if (r7 == 0) goto L8f
            java.lang.String r7 = r7.getAttachmentGuid()
            if (r7 == 0) goto L8f
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            r0.L$1 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r7 = r6.downloadPhoto(r7, r0)
            if (r7 != r1) goto L89
            goto Laf
        L89:
            r2 = r6
        L8a:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            r2.setPhoto(r7)
        L8f:
            com.cccis.cccone.domainobjects.worker.Worker r7 = r6.getWorker()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            r6.updateState(r7)
            com.cccis.cccone.views.myAccount.MyAccountCache r7 = r6.cache
            com.cccis.cccone.domainobjects.worker.Worker r6 = r6.getWorker()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r7.saveWorker(r6, r0)
            if (r6 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel.load(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void updateState(Worker worker) {
        String displayName = worker.getDisplayName();
        if (displayName == null) {
            displayName = "";
        }
        setDisplayName(displayName);
        String name = worker.getRepairFacilityName();
        if (name == null) {
            name = this.repairFacility.name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
        }
        setRepairFacilityName(name);
        String jobTitle = worker.getJobTitle();
        setJobTitle(jobTitle != null ? jobTitle : "");
        AppViewModel appViewModel = this.appVM;
        setContactInfo(copyContact(appViewModel, this.contactInfo.update(appViewModel, worker)));
        AppViewModel appViewModel2 = this.appVM;
        setEmergencyContactInfo(copyEmergencyContact(appViewModel2, this.emergencyContactInfo.update(appViewModel2, worker)));
        setWorkplaceInfo(this.workplaceInfo.update(this.appVM, worker, this.repairFacility));
    }

    private final ContactInfoModel copyContact(AppViewModel appVM, ContactInfoModel update) {
        ContactInfoModel contactInfoModel = new ContactInfoModel(appVM, null, null, null, null, 30, null);
        contactInfoModel.setEmail(update.getEmail());
        contactInfoModel.setAddress(update.getAddress());
        contactInfoModel.setPrimaryPhone(update.getPrimaryPhone());
        contactInfoModel.setAlternatePhone(update.getAlternatePhone());
        return contactInfoModel;
    }

    private final EmergencyContactInfoModel copyEmergencyContact(AppViewModel appVM, EmergencyContactInfoModel update) {
        EmergencyContactInfoModel emergencyContactInfoModel = new EmergencyContactInfoModel(appVM, null, null, null, null, 30, null);
        emergencyContactInfoModel.setName(update.getName());
        emergencyContactInfoModel.setRelationshipType(update.getRelationshipType());
        emergencyContactInfoModel.setPrimaryPhone(update.getPrimaryPhone());
        emergencyContactInfoModel.setAlternatePhone(update.getAlternatePhone());
        return emergencyContactInfoModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadPhoto(java.lang.String r6, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r7) throws com.cccis.cccone.views.myAccount.viewmodel.MyAccountError.DownloadPhotoError {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$downloadPhoto$1 r0 = (com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$downloadPhoto$1 r0 = new com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel$downloadPhoto$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L73
            goto L70
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L73
            goto L5f
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r7 = kotlin.text.StringsKt.isBlank(r7)
            if (r7 != 0) goto L7c
            com.cccis.cccone.services.attachment.AttachmentService r5 = r5.attachmentService     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L73
            r0.L$0 = r7     // Catch: java.lang.Exception -> L73
            r0.label = r4     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = r5.downloadThumbnailBitmapAsync(r6, r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            kotlinx.coroutines.Deferred r7 = (kotlinx.coroutines.Deferred) r7     // Catch: java.lang.Exception -> L73
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L73
            r0.L$0 = r5     // Catch: java.lang.Exception -> L73
            r0.label = r3     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = r7.await(r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L70
        L6f:
            return r1
        L70:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7     // Catch: java.lang.Exception -> L73
            return r7
        L73:
            r5 = move-exception
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountError$DownloadPhotoError r6 = new com.cccis.cccone.views.myAccount.viewmodel.MyAccountError$DownloadPhotoError
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r6.<init>(r5)
            throw r6
        L7c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myAccount.viewmodel.MyAccountViewModel.downloadPhoto(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel
    public Object updatePhoto(String str, Continuation<? super Unit> continuation) {
        String str2 = str;
        Bitmap cachedBitmap = null;
        if (str2 != null && str2.length() != 0) {
            cachedBitmap = this.attachmentService.getCachedBitmap(str, false, null);
        }
        setPhoto(cachedBitmap);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getDidDispose() {
        return this.didDispose;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (getDidDispose()) {
            return;
        }
        this.didDispose = true;
        setPhoto(null);
        this._photoFlow.setValue(null);
    }
}
