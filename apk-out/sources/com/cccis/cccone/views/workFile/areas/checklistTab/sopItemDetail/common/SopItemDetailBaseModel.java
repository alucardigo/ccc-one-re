package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemHistory;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModelKt;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: SopItemBaseModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00030\u00052\u00020\u0002B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\rJ\u000e\u0010[\u001a\u00020Y2\u0006\u0010\f\u001a\u00020\rJ\n\u0010\\\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010]\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010^\u001a\u00020YH\u0016J\u0010\u0010a\u001a\u00020Y2\u0006\u0010b\u001a\u00020cH\u0016J\u0010\u0010d\u001a\u00020Y2\u0006\u0010e\u001a\u00020fH\u0017J\u0010\u0010g\u001a\u00020Y2\u0006\u0010h\u001a\u00020iH\u0016J\u0018\u0010j\u001a\u00020k2\u0006\u0010e\u001a\u00020f2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010l\u001a\u00020YH\u0016J\b\u0010n\u001a\u00020\u0016H\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010C\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u000fR\u0014\u0010E\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0018R\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020\r0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0J8F¢\u0006\u0006\u001a\u0004\bO\u0010LR:\u0010Q\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u0012\u0012\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010m\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u0018¨\u0006o"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "VM", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemDetailModel;", "F", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;)V", "note", "", "getNote", "()Ljava/lang/String;", "setNote", "(Ljava/lang/String;)V", "attachmentGuid", "getAttachmentGuid", "setAttachmentGuid", "sopItemIsComplete", "", "getSopItemIsComplete", "()Z", "setSopItemIsComplete", "(Z)V", "workfileID", "", "getWorkfileID", "()J", "repairOrderSopItemID", "getRepairOrderSopItemID", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "setStatus", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;)V", "sopItemType", "Lcom/cccis/cccone/domainobjects/SopItemType;", "getSopItemType", "()Lcom/cccis/cccone/domainobjects/SopItemType;", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "getService", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "setService", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;)V", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkfileRepository", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "launcher", "Lcom/cccis/cccone/tools/Launcher;", "getLauncher", "()Lcom/cccis/cccone/tools/Launcher;", "setLauncher", "(Lcom/cccis/cccone/tools/Launcher;)V", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "setAppDialog", "(Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "trainingUrl", "getTrainingUrl", "shouldLaunchTrainingWebSite", "getShouldLaunchTrainingWebSite", "_guidObservable", "Landroidx/lifecycle/MutableLiveData;", "guidObservable", "Landroidx/lifecycle/LiveData;", "getGuidObservable", "()Landroidx/lifecycle/LiveData;", "_noteObservable", "noteObservable", "getNoteObservable", "ref", "fragment", "getFragment$annotations", "()V", "getFragment", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "setFragment", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;)V", "updateGuidObservable", "", "guid", "updateNoteObservable", "validatePhotoInput", "validateNoteInput", "executeSaveItem", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "saveItem", "activity", "Landroid/app/Activity;", "onSopItemUpdated", "result", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "onSopItemUpdateError", "throwable", "", "onWorkfileSave", "", "launchTrainingUrl", "isDirty", "isComplete", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SopItemDetailBaseModel<VM extends ISopItemDetailModel, F extends SopItemDetailBaseFragment<VM>> extends SopItemBaseModel<F> implements ISopItemDetailModel {
    public static final int $stable = 8;
    private final MutableLiveData<String> _guidObservable;
    private final MutableLiveData<String> _noteObservable;

    @Inject
    public ApplicationDialog appDialog;
    private String attachmentGuid;

    @Inject
    public Launcher launcher;
    private LoadingViewController loadingVC;
    private String note;
    private final long repairOrderSopItemID;

    @Inject
    public ISopItemsService service;
    private boolean sopItemIsComplete;
    private final SopItemType sopItemType;
    private WorkFileSopItemStatusType status;
    private final long workfileID;

    @Inject
    public IWorkfileRepository workfileRepository;

    public static /* synthetic */ void getFragment$annotations() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:7:0x0030  */
    public SopItemDetailBaseModel(WorkFileSopItem sopItem, WorkFile workfile) {
        String str;
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        if (sopItem.isComplete()) {
            List<WorkFileSopItemHistory> historyItems = sopItem.historyItems;
            Intrinsics.checkNotNullExpressionValue(historyItems, "historyItems");
            if (historyItems.isEmpty()) {
                str = null;
            } else {
                List<WorkFileSopItemHistory> historyItems2 = sopItem.historyItems;
                Intrinsics.checkNotNullExpressionValue(historyItems2, "historyItems");
                str = ((WorkFileSopItemHistory) CollectionsKt.last((List) historyItems2)).notes;
            }
        } else {
            str = null;
        }
        this.note = str;
        this.sopItemIsComplete = sopItem.isComplete();
        this.workfileID = sopItem.workfileID;
        this.repairOrderSopItemID = sopItem.repairOrderSopItemID;
        WorkFileSopItemStatusType sopItemStatus = sopItem.sopItemStatus;
        Intrinsics.checkNotNullExpressionValue(sopItemStatus, "sopItemStatus");
        this.status = sopItemStatus;
        SopItemType sopItemType = sopItem.sopItemType;
        Intrinsics.checkNotNullExpressionValue(sopItemType, "sopItemType");
        this.sopItemType = sopItemType;
        this._guidObservable = new MutableLiveData<>();
        this._noteObservable = new MutableLiveData<>();
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public final String getNote() {
        return this.note;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public final void setNote(String str) {
        this.note = str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public final void setAttachmentGuid(String str) {
        this.attachmentGuid = str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public final boolean getSopItemIsComplete() {
        return this.sopItemIsComplete;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public final void setSopItemIsComplete(boolean z) {
        this.sopItemIsComplete = z;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public final long getWorkfileID() {
        return this.workfileID;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public final WorkFileSopItemStatusType getStatus() {
        return this.status;
    }

    public final void setStatus(WorkFileSopItemStatusType workFileSopItemStatusType) {
        Intrinsics.checkNotNullParameter(workFileSopItemStatusType, "<set-?>");
        this.status = workFileSopItemStatusType;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public final SopItemType getSopItemType() {
        return this.sopItemType;
    }

    public final ISopItemsService getService() {
        ISopItemsService iSopItemsService = this.service;
        if (iSopItemsService != null) {
            return iSopItemsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_SERVICE);
        return null;
    }

    public final void setService(ISopItemsService iSopItemsService) {
        Intrinsics.checkNotNullParameter(iSopItemsService, "<set-?>");
        this.service = iSopItemsService;
    }

    public final IWorkfileRepository getWorkfileRepository() {
        IWorkfileRepository iWorkfileRepository = this.workfileRepository;
        if (iWorkfileRepository != null) {
            return iWorkfileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileRepository");
        return null;
    }

    public final void setWorkfileRepository(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workfileRepository = iWorkfileRepository;
    }

    public final Launcher getLauncher() {
        Launcher launcher = this.launcher;
        if (launcher != null) {
            return launcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcher");
        return null;
    }

    public final void setLauncher(Launcher launcher) {
        Intrinsics.checkNotNullParameter(launcher, "<set-?>");
        this.launcher = launcher;
    }

    public final ApplicationDialog getAppDialog() {
        ApplicationDialog applicationDialog = this.appDialog;
        if (applicationDialog != null) {
            return applicationDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appDialog");
        return null;
    }

    public final void setAppDialog(ApplicationDialog applicationDialog) {
        Intrinsics.checkNotNullParameter(applicationDialog, "<set-?>");
        this.appDialog = applicationDialog;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public String getTrainingUrl() {
        return getSopItem().trainingUrl;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public boolean getShouldLaunchTrainingWebSite() {
        String trainingUrl = getTrainingUrl();
        return trainingUrl != null && (StringsKt.isBlank(trainingUrl) ^ true);
    }

    public final LiveData<String> getGuidObservable() {
        return this._guidObservable;
    }

    public final LiveData<String> getNoteObservable() {
        return this._noteObservable;
    }

    public final SopItemDetailBaseFragment<VM> getFragment() {
        return (SopItemDetailBaseFragment) getBaseFragment();
    }

    public final void setFragment(SopItemDetailBaseFragment<VM> sopItemDetailBaseFragment) {
        setBaseFragment(sopItemDetailBaseFragment);
    }

    public final void updateGuidObservable(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this._guidObservable.postValue(guid);
    }

    public final void updateNoteObservable(String note) {
        Intrinsics.checkNotNullParameter(note, "note");
        this._noteObservable.postValue(note);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public String validatePhotoInput() {
        String str = this.attachmentGuid;
        if (str == null || StringsKt.isBlank(str)) {
            return "Photo is required";
        }
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public String validateNoteInput() {
        String str = this.note;
        if (str == null || StringsKt.isBlank(str)) {
            return "Note is required";
        }
        return null;
    }

    public void executeSaveItem() {
        getService().updateSopItem(this, this);
    }

    public void saveItem(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LoadingViewController loadingViewControllerCreate = LoadingViewController.INSTANCE.create(activity, "please wait...");
        loadingViewControllerCreate.show();
        this.loadingVC = loadingViewControllerCreate;
        executeSaveItem();
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemUpdateHandler
    public void onSopItemUpdated(SopItemUpdateResult result) {
        SopItemDetailBaseFragment<VM> fragment;
        SopItemDetailActivity sopItemActivity;
        Intrinsics.checkNotNullParameter(result, "result");
        super.onSopItemUpdated(result);
        LoadingViewController loadingViewController = this.loadingVC;
        if (loadingViewController != null) {
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        }
        LoadingViewController loadingViewController2 = this.loadingVC;
        if (loadingViewController2 != null) {
            loadingViewController2.dispose();
        }
        WorkFile workfile = getWorkfileRepository().getWorkfile(this.workfileID, true);
        if (workfile == null || (fragment = getFragment()) == null || (sopItemActivity = fragment.getSopItemActivity()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(sopItemActivity, null, null, new SopItemDetailBaseModel$onSopItemUpdated$1$1(this, result, workfile, null), 3, null);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemUpdateHandler
    public void onSopItemUpdateError(final Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LoadingViewController loadingViewController = this.loadingVC;
        if (loadingViewController != null) {
            loadingViewController.hide(true, new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    SopItemDetailBaseModel.onSopItemUpdateError$lambda$0(this.f$0, throwable);
                }
            });
        }
    }

    static final void onSopItemUpdateError$lambda$0(SopItemDetailBaseModel sopItemDetailBaseModel, Throwable th) {
        sopItemDetailBaseModel.getAppDialog().displayError(th, ChecklistSopItemModelKt.CHECKLIST_ITEM_UPDATE_FAILED_ERROR_MESSAGE);
        LoadingViewController loadingViewController = sopItemDetailBaseModel.loadingVC;
        if (loadingViewController != null) {
            loadingViewController.dispose();
        }
    }

    public int onWorkfileSave(SopItemUpdateResult result, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        boolean zUpdateSopItem = workfile.updateSopItem(result.getSopItem());
        if (zUpdateSopItem) {
            WorkFileAttachment attachment = result.getAttachment();
            if (attachment != null) {
                workfile.addAttachment(attachment);
            }
            IWorkfileRepository.addWorkfile$default(getWorkfileRepository(), workfile, false, 2, null);
        }
        return zUpdateSopItem ? -1 : 0;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public void launchTrainingUrl() {
        String trainingUrl = getTrainingUrl();
        if (trainingUrl != null) {
            getLauncher().launchWebPage(trainingUrl, "Training");
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    /* JADX INFO: renamed from: isDirty */
    public boolean getIsDirty() {
        String str;
        String string;
        String string2;
        String str2 = this.attachmentGuid;
        return ((str2 == null || (string2 = StringsKt.trim((CharSequence) str2).toString()) == null || !(StringsKt.isBlank(string2) ^ true)) && ((str = this.note) == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || !(StringsKt.isBlank(string) ^ true))) ? false : true;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public boolean isComplete() {
        return getSopItem().isComplete();
    }
}
