package com.cccis.cccone.views.workFile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.ContactCommunicationType;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.TechUserPermissionCode;
import com.cccis.cccone.rfmobilex.tlvaluation.util.TLValuationUtil;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.views.vinScan.VinScanUtil;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewPrimaryContactViewModel;
import com.cccis.cccone.views.workFile.menu.WorkfileMenuGroup;
import com.cccis.cccone.views.workFile.viewModels.ContactMenuItem;
import com.cccis.cccone.views.workFile.viewModels.WorkfileMenuItem;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.app.domainObject.Claim_ExtKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.objectmodel.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkfileMenuItemFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QBW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\u0006\u0010 \u001a\u00020!J\u0018\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fH\u0002J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\u0016\u0010L\u001a\u00020$2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\u0016\u0010N\u001a\u00020$2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\b\u0010O\u001a\u00020$H\u0002J\b\u0010P\u001a\u00020CH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b*\u0010&R\u001b\u0010,\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b-\u0010&R\u001b\u0010/\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b0\u0010&R\u001b\u00102\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b3\u0010&R\u001b\u00105\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b6\u0010&R\u001b\u00108\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b9\u0010&R\u001b\u0010;\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010(\u001a\u0004\b<\u0010&R\u001b\u0010>\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\b?\u0010&R\u001b\u0010D\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010(\u001a\u0004\bE\u0010FR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010(\u001a\u0004\bI\u0010FR\u0010\u0010K\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileMenuItemFactory;", "", "menuController", "Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;", "actionsHandler", "Lcom/cccis/cccone/views/workFile/IWorkfileActionsHandler;", "dataProvider", "Lcom/cccis/cccone/views/workFile/IMenuDataProvider;", "primaryContact", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewPrimaryContactViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "repairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "launcher", "Lcom/cccis/cccone/tools/Launcher;", "<init>", "(Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;Lcom/cccis/cccone/views/workFile/IWorkfileActionsHandler;Lcom/cccis/cccone/views/workFile/IMenuDataProvider;Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewPrimaryContactViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/tools/Launcher;)V", "isUserTechnician", "", "isTechCreateTaskAllowed", "hasRepairMethodsFeature", "createMenuItemsFor", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup;", "Lkotlin/collections/ArrayList;", "id", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "createGlobalMenuItems", "addNewTitleMenuItem", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItem;", "getAddNewTitleMenuItem", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItem;", "addNewTitleMenuItem$delegate", "Lkotlin/Lazy;", "addPhotoFromCameraMenuItem", "getAddPhotoFromCameraMenuItem", "addPhotoFromCameraMenuItem$delegate", "addPhotoFromLibraryMenuItem", "getAddPhotoFromLibraryMenuItem", "addPhotoFromLibraryMenuItem$delegate", "addNoteFromMenuMenuItem", "getAddNoteFromMenuMenuItem", "addNoteFromMenuMenuItem$delegate", "addTaskFromMenuMenuItem", "getAddTaskFromMenuMenuItem", "addTaskFromMenuMenuItem$delegate", "addVinFromMenuMenuItem", "getAddVinFromMenuMenuItem", "addVinFromMenuMenuItem$delegate", "addRepairMethodsMenuItem", "getAddRepairMethodsMenuItem", "addRepairMethodsMenuItem$delegate", "predictTotalLossMenuItem", "getPredictTotalLossMenuItem", "predictTotalLossMenuItem$delegate", "requestValuationMenuItem", "getRequestValuationMenuItem", "requestValuationMenuItem$delegate", "createContactMenuItems", "", "Lcom/cccis/cccone/views/workFile/viewModels/ContactMenuItem;", "callContactMenuItem", "getCallContactMenuItem", "()Lcom/cccis/cccone/views/workFile/viewModels/ContactMenuItem;", "callContactMenuItem$delegate", "emailContactMenuItem", "getEmailContactMenuItem", "emailContactMenuItem$delegate", "contactCustomerSubmenuItems", "getContactCustomerMenuItem", "contactMenuItems", "createContactCustomerMenuItem", "createWFMenuNavBarSpacer", "createContactMenuNavBarSpacer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuItemFactory {
    public static final int NAV_BAR_MIN_HEIGHT_DP = 28;
    private final IWorkfileActionsHandler actionsHandler;

    /* JADX INFO: renamed from: addNewTitleMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addNewTitleMenuItem;

    /* JADX INFO: renamed from: addNoteFromMenuMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addNoteFromMenuMenuItem;

    /* JADX INFO: renamed from: addPhotoFromCameraMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addPhotoFromCameraMenuItem;

    /* JADX INFO: renamed from: addPhotoFromLibraryMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addPhotoFromLibraryMenuItem;

    /* JADX INFO: renamed from: addRepairMethodsMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addRepairMethodsMenuItem;

    /* JADX INFO: renamed from: addTaskFromMenuMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addTaskFromMenuMenuItem;

    /* JADX INFO: renamed from: addVinFromMenuMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy addVinFromMenuMenuItem;
    private final IAnalyticsService analyticsService;

    /* JADX INFO: renamed from: callContactMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy callContactMenuItem;
    private final IClientFeatureService clientFeatureService;
    private WorkfileMenuItem contactCustomerSubmenuItems;
    private final IMenuDataProvider dataProvider;

    /* JADX INFO: renamed from: emailContactMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy emailContactMenuItem;
    private final boolean hasRepairMethodsFeature;
    private final boolean isTechCreateTaskAllowed;
    private final boolean isUserTechnician;
    private final Launcher launcher;
    private final IWorkfileMenuController menuController;

    /* JADX INFO: renamed from: predictTotalLossMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy predictTotalLossMenuItem;
    private final OverviewPrimaryContactViewModel primaryContact;
    private final IRepairMethodsService repairMethodsService;

    /* JADX INFO: renamed from: requestValuationMenuItem$delegate, reason: from kotlin metadata */
    private final Lazy requestValuationMenuItem;
    private final WorkfileViewModel workfileViewModel;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileMenuItemFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WorkfileTabItemIdentifier.values().length];
            try {
                iArr[WorkfileTabItemIdentifier.Vehicle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.TechVehicle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Overview.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Photos.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Checklist.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.RepairPlan.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Notes.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Tasks.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Options.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Estimate.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.Parts.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[WorkfileTabItemIdentifier.WorkOrders.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ContactCommunicationType.values().length];
            try {
                iArr2[ContactCommunicationType.Email.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ContactCommunicationType.Call.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public WorkfileMenuItemFactory(IWorkfileMenuController menuController, IWorkfileActionsHandler actionsHandler, IMenuDataProvider dataProvider, OverviewPrimaryContactViewModel primaryContact, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, IRepairMethodsService repairMethodsService, AppViewModel appViewModel, WorkfileViewModel workfileViewModel, Launcher launcher) {
        Intrinsics.checkNotNullParameter(menuController, "menuController");
        Intrinsics.checkNotNullParameter(actionsHandler, "actionsHandler");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(primaryContact, "primaryContact");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(repairMethodsService, "repairMethodsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(workfileViewModel, "workfileViewModel");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.menuController = menuController;
        this.actionsHandler = actionsHandler;
        this.dataProvider = dataProvider;
        this.primaryContact = primaryContact;
        this.analyticsService = analyticsService;
        this.clientFeatureService = clientFeatureService;
        this.repairMethodsService = repairMethodsService;
        this.workfileViewModel = workfileViewModel;
        this.launcher = launcher;
        this.isUserTechnician = appViewModel.isUserTechnician();
        this.isTechCreateTaskAllowed = appViewModel.getUser().hasPermission(TechUserPermissionCode.CreateTasks.getValue());
        this.hasRepairMethodsFeature = appViewModel.hasRepairMethodsFeature();
        this.addNewTitleMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createTitleModel("ACTIONS");
            }
        });
        this.addPhotoFromCameraMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createAddPhotoFromCameraModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.addPhotoFromCameraMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.addPhotoFromLibraryMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createAddPhotoFromLibraryModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda15
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.addPhotoFromLibraryMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.addNoteFromMenuMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createAddNoteModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda11
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.addNoteFromMenuMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.addTaskFromMenuMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createAddTaskModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda14
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.addTaskFromMenuMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.addVinFromMenuMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createAddVinModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda13
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.addVinFromMenuMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.addRepairMethodsMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.createAddRepairMethodsModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda16
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.addRepairMethodsMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.predictTotalLossMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.predictTotalLossMenuItem(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda19
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.predictTotalLossMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
        this.requestValuationMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileMenuItem.INSTANCE.requestValuationMenuItem(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda18
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.requestValuationMenuItem_delegate$lambda$0$0(workfileMenuItemFactory);
                    }
                });
            }
        });
        this.callContactMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ContactMenuItem.INSTANCE.createCallContactModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda21
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.callContactMenuItem_delegate$lambda$0$0(workfileMenuItemFactory);
                    }
                });
            }
        });
        this.emailContactMenuItem = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ContactMenuItem.INSTANCE.createEmailContactModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda17
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileMenuItemFactory.emailContactMenuItem_delegate$lambda$0$0(this.f$0);
                    }
                });
            }
        });
    }

    public final ArrayList<WorkfileMenuGroup> createMenuItemsFor(WorkfileTabItemIdentifier id) {
        Intrinsics.checkNotNullParameter(id, "id");
        switch (WhenMappings.$EnumSwitchMapping$0[id.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return createGlobalMenuItems();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final ArrayList<WorkfileMenuGroup> createGlobalMenuItems() {
        Integer value;
        ArrayList<WorkfileMenuGroup> arrayList = new ArrayList<>();
        WorkfileMenuGroup workfileMenuGroup = new WorkfileMenuGroup(WorkfileMenuGroup.Type.AddNew);
        workfileMenuGroup.getItems().add(getAddNewTitleMenuItem());
        workfileMenuGroup.getItems().add(WorkfileMenuItem.INSTANCE.createSeparatorModel());
        workfileMenuGroup.getItems().add(getAddPhotoFromCameraMenuItem());
        workfileMenuGroup.getItems().add(getAddPhotoFromLibraryMenuItem());
        if (!this.isUserTechnician) {
            workfileMenuGroup.getItems().add(getAddNoteFromMenuMenuItem());
        }
        if (!this.isUserTechnician || this.isTechCreateTaskAllowed) {
            workfileMenuGroup.getItems().add(getAddTaskFromMenuMenuItem());
        }
        if (VinScanUtil.INSTANCE.isVinScanAllowed(this.dataProvider.getWorkFile(), this.isUserTechnician, this.clientFeatureService)) {
            workfileMenuGroup.getItems().add(getAddVinFromMenuMenuItem());
        }
        if (IRepairMethodsService.isFeatureEnabled$default(this.repairMethodsService, this.dataProvider.getWorkFile().vehicleInfo, this.hasRepairMethodsFeature, this.clientFeatureService, null, 8, null)) {
            workfileMenuGroup.getItems().add(getAddRepairMethodsMenuItem());
        }
        if (this.workfileViewModel.shouldShowPTLButton()) {
            workfileMenuGroup.getItems().add(getPredictTotalLossMenuItem());
        }
        CustomerVisitStageType customerVisitStageType = this.workfileViewModel.getWorkfile().initialStage;
        Claim claimInfo = this.workfileViewModel.getWorkfile().claimInfo;
        Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
        com.cccis.cccone.domainObjects.rfcloud.repairOrder.CustomerVisitStageType customerVisitStageTypeFromRawValue = null;
        com.cccis.cccone.domainObjects.rfcloud.claim.Claim sharedClaim$default = Claim_ExtKt.toSharedClaim$default(claimInfo, null, 1, null);
        TLValuationUtil.Companion companion = TLValuationUtil.INSTANCE;
        boolean z = this.workfileViewModel.getWorkfile().isNative;
        if (customerVisitStageType != null && (value = customerVisitStageType.getValue()) != null) {
            customerVisitStageTypeFromRawValue = com.cccis.cccone.domainObjects.rfcloud.repairOrder.CustomerVisitStageType.INSTANCE.fromRawValue(value.intValue());
        }
        if (companion.isValuationRequestAvailable(z, customerVisitStageTypeFromRawValue, sharedClaim$default)) {
            workfileMenuGroup.getItems().add(getRequestValuationMenuItem());
        }
        arrayList.add(workfileMenuGroup);
        if (!this.isUserTechnician) {
            List<ContactMenuItem> listCreateContactMenuItems = createContactMenuItems();
            if (!listCreateContactMenuItems.isEmpty()) {
                WorkfileMenuGroup workfileMenuGroup2 = new WorkfileMenuGroup(WorkfileMenuGroup.Type.Contacts);
                workfileMenuGroup2.getItems().add(WorkfileMenuItem.INSTANCE.createSeparatorModel());
                workfileMenuGroup2.getItems().add(getContactCustomerMenuItem(listCreateContactMenuItems));
                arrayList.add(workfileMenuGroup2);
            }
        }
        WorkfileMenuGroup workfileMenuGroup3 = new WorkfileMenuGroup(WorkfileMenuGroup.Type.MiscSpace);
        workfileMenuGroup3.getItems().add(createWFMenuNavBarSpacer());
        arrayList.add(workfileMenuGroup3);
        return arrayList;
    }

    private final WorkfileMenuItem getAddNewTitleMenuItem() {
        return (WorkfileMenuItem) this.addNewTitleMenuItem.getValue();
    }

    private final WorkfileMenuItem getAddPhotoFromCameraMenuItem() {
        return (WorkfileMenuItem) this.addPhotoFromCameraMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPhotoFromCameraMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.addPhotoFromCameraFromMenu();
    }

    private final WorkfileMenuItem getAddPhotoFromLibraryMenuItem() {
        return (WorkfileMenuItem) this.addPhotoFromLibraryMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPhotoFromLibraryMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.addPhotoFromLibraryFromMenu();
    }

    private final WorkfileMenuItem getAddNoteFromMenuMenuItem() {
        return (WorkfileMenuItem) this.addNoteFromMenuMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addNoteFromMenuMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.addNoteFromMenu();
    }

    private final WorkfileMenuItem getAddTaskFromMenuMenuItem() {
        return (WorkfileMenuItem) this.addTaskFromMenuMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTaskFromMenuMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.addTaskFromMenu();
    }

    private final WorkfileMenuItem getAddVinFromMenuMenuItem() {
        return (WorkfileMenuItem) this.addVinFromMenuMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addVinFromMenuMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.addVinFromMenu();
    }

    private final WorkfileMenuItem getAddRepairMethodsMenuItem() {
        return (WorkfileMenuItem) this.addRepairMethodsMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addRepairMethodsMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.displayRepairMethodsFromMenu();
    }

    private final WorkfileMenuItem getPredictTotalLossMenuItem() {
        return (WorkfileMenuItem) this.predictTotalLossMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void predictTotalLossMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.predictTotalLossFromMenu();
    }

    private final WorkfileMenuItem getRequestValuationMenuItem() {
        return (WorkfileMenuItem) this.requestValuationMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestValuationMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        workfileMenuItemFactory.actionsHandler.requestValuationFromMenu();
    }

    private final List<ContactMenuItem> createContactMenuItems() {
        ArrayList arrayList = new ArrayList();
        ContactMenuItem callContactMenuItem = getCallContactMenuItem();
        ContactMenuItem emailContactMenuItem = getEmailContactMenuItem();
        ContactCommunicationType preferredContactMethod = this.primaryContact.getPreferredContactMethod();
        if (preferredContactMethod != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[preferredContactMethod.ordinal()];
            if (i == 1) {
                emailContactMenuItem.setPreferred(true);
            } else if (i == 2) {
                callContactMenuItem.setPreferred(true);
            }
        }
        String phoneNumber = this.primaryContact.getPhoneNumber();
        if (phoneNumber != null && !StringsKt.isBlank(phoneNumber)) {
            arrayList.add(callContactMenuItem);
        }
        String email = this.primaryContact.getEmail();
        if (email != null && !StringsKt.isBlank(email)) {
            arrayList.add(emailContactMenuItem);
        }
        if (arrayList.size() >= 1) {
            arrayList.add(0, ContactMenuItem.INSTANCE.createTitleModel("Contact customer"));
            arrayList.add(createContactMenuNavBarSpacer());
        }
        return arrayList;
    }

    private final ContactMenuItem getCallContactMenuItem() {
        return (ContactMenuItem) this.callContactMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callContactMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        String dialablePhoneNumber = workfileMenuItemFactory.primaryContact.getDialablePhoneNumber();
        if (StringsKt.isBlank(dialablePhoneNumber)) {
            dialablePhoneNumber = null;
        }
        if (dialablePhoneNumber != null) {
            workfileMenuItemFactory.launcher.launchDialer(dialablePhoneNumber, EventNames.Source.MENU);
        }
    }

    private final ContactMenuItem getEmailContactMenuItem() {
        return (ContactMenuItem) this.emailContactMenuItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emailContactMenuItem_delegate$lambda$0$0(WorkfileMenuItemFactory workfileMenuItemFactory) {
        String email = workfileMenuItemFactory.primaryContact.getEmail();
        if (email == null) {
            email = "";
        }
        if (StringsKt.isBlank(email)) {
            email = null;
        }
        if (email != null) {
            workfileMenuItemFactory.launcher.launchEmail(email, "", "", EventNames.Source.MENU);
        }
    }

    private final WorkfileMenuItem getContactCustomerMenuItem(List<ContactMenuItem> contactMenuItems) {
        if (this.contactCustomerSubmenuItems == null) {
            this.contactCustomerSubmenuItems = createContactCustomerMenuItem(contactMenuItems);
        }
        WorkfileMenuItem workfileMenuItem = this.contactCustomerSubmenuItems;
        Intrinsics.checkNotNull(workfileMenuItem);
        return workfileMenuItem;
    }

    private final WorkfileMenuItem createContactCustomerMenuItem(final List<ContactMenuItem> contactMenuItems) {
        return WorkfileMenuItem.INSTANCE.createContactCustomerModel(new Action() { // from class: com.cccis.cccone.views.workFile.WorkfileMenuItemFactory$$ExternalSyntheticLambda20
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                WorkfileMenuItemFactory.createContactCustomerMenuItem$lambda$0(this.f$0, contactMenuItems);
            }
        });
    }

    static final void createContactCustomerMenuItem$lambda$0(WorkfileMenuItemFactory workfileMenuItemFactory, List list) {
        workfileMenuItemFactory.menuController.showSubMenu(list);
        workfileMenuItemFactory.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_CONTACT_CUSTOMER_SELECTED, workfileMenuItemFactory.dataProvider.getCurrentTabAnalyticsLabel());
    }

    private final WorkfileMenuItem createWFMenuNavBarSpacer() {
        return WorkfileMenuItem.INSTANCE.createSpacerModel(28);
    }

    private final ContactMenuItem createContactMenuNavBarSpacer() {
        return ContactMenuItem.INSTANCE.createSpacerModel(28);
    }
}
