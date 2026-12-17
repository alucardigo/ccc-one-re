package com.cccis.cccone.views.workFile.areas.checklistTab;

import android.view.View;
import android.view.WindowInsets;
import com.cccis.cccone.views.workFile.IWorkfileMenuController;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.WorkfileChecklistSummaryView;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ISopItemActionsHandler;
import com.cccis.cccone.views.workFile.menu.WorkfileMenuGroup;
import com.cccis.cccone.views.workFile.viewModels.ChecklistSopMenuItem;
import com.cccis.cccone.views.workFile.viewModels.WorkfileMenuItem;
import com.cccis.framework.core.common.objectmodel.Action;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistMenuItemFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/ChecklistMenuItemFactory;", "", "menuController", "Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;", "sopItemHandler", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ISopItemActionsHandler;", "<init>", "(Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ISopItemActionsHandler;)V", "createMenuItemsFor", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup;", "Lkotlin/collections/ArrayList;", "itemModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "createDefaultItemsFor", "createSeparatorModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItem;", "createButtonMenuItem", "Lcom/cccis/cccone/views/workFile/viewModels/ChecklistSopMenuItem;", "addPhotoFromCameraMenuItem", "addPhotoFromLibraryMenuItem", "addNoteMenuItem", "viewHistoryMenuItem", "complexEditMenuItem", "titleItem", "createChecklistMenuNavBarSpacer", "navBarHeight", "", "setupNavBarDetection", "", "rootView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSummaryView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistMenuItemFactory {
    public static final int $stable = 8;
    private final IWorkfileMenuController menuController;
    private int navBarHeight;
    private final ISopItemActionsHandler sopItemHandler;

    public ChecklistMenuItemFactory(IWorkfileMenuController menuController, ISopItemActionsHandler sopItemHandler) {
        Intrinsics.checkNotNullParameter(menuController, "menuController");
        Intrinsics.checkNotNullParameter(sopItemHandler, "sopItemHandler");
        this.menuController = menuController;
        this.sopItemHandler = sopItemHandler;
    }

    public final ArrayList<WorkfileMenuGroup> createMenuItemsFor(ChecklistSopItemModel itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        ArrayList<WorkfileMenuGroup> arrayListCreateDefaultItemsFor = createDefaultItemsFor(itemModel);
        if (itemModel.isBooleanType() && itemModel.isComplete()) {
            WorkfileMenuGroup workfileMenuGroup = new WorkfileMenuGroup(WorkfileMenuGroup.Type.Checklist);
            workfileMenuGroup.getItems().add(createSeparatorModel());
            workfileMenuGroup.getItems().add(createButtonMenuItem(itemModel));
            arrayListCreateDefaultItemsFor.add(workfileMenuGroup);
        } else if (itemModel.isComplexEditType()) {
            WorkfileMenuGroup workfileMenuGroup2 = new WorkfileMenuGroup(WorkfileMenuGroup.Type.Checklist);
            if (!itemModel.isLocked()) {
                workfileMenuGroup2.getItems().add(complexEditMenuItem(itemModel));
            }
            arrayListCreateDefaultItemsFor.add(workfileMenuGroup2);
        }
        WorkfileMenuGroup workfileMenuGroup3 = new WorkfileMenuGroup(WorkfileMenuGroup.Type.Checklist);
        workfileMenuGroup3.getItems().add(createChecklistMenuNavBarSpacer());
        arrayListCreateDefaultItemsFor.add(workfileMenuGroup3);
        return arrayListCreateDefaultItemsFor;
    }

    private final ArrayList<WorkfileMenuGroup> createDefaultItemsFor(ChecklistSopItemModel itemModel) {
        ArrayList<WorkfileMenuGroup> arrayList = new ArrayList<>();
        WorkfileMenuGroup workfileMenuGroup = new WorkfileMenuGroup(WorkfileMenuGroup.Type.Checklist);
        workfileMenuGroup.getItems().add(titleItem(itemModel));
        arrayList.add(workfileMenuGroup);
        WorkfileMenuGroup workfileMenuGroup2 = new WorkfileMenuGroup(WorkfileMenuGroup.Type.Checklist);
        workfileMenuGroup2.getItems().add(addPhotoFromCameraMenuItem(itemModel));
        workfileMenuGroup2.getItems().add(addPhotoFromLibraryMenuItem(itemModel));
        workfileMenuGroup2.getItems().add(addNoteMenuItem(itemModel));
        workfileMenuGroup2.getItems().add(viewHistoryMenuItem(itemModel));
        arrayList.add(workfileMenuGroup2);
        return arrayList;
    }

    private final WorkfileMenuItem createSeparatorModel() {
        return WorkfileMenuItem.INSTANCE.createSeparatorModel();
    }

    private final ChecklistSopMenuItem createButtonMenuItem(final ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createButtonModel(itemModel.getOppositeButtonText(), itemModel.getOppositeButtonColor(), new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ChecklistMenuItemFactory.createButtonMenuItem$lambda$0(this.f$0, itemModel);
            }
        });
    }

    static final void createButtonMenuItem$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, ChecklistSopItemModel checklistSopItemModel) {
        checklistMenuItemFactory.menuController.hideMenu();
        checklistMenuItemFactory.sopItemHandler.updateWithReverseStatus(checklistSopItemModel);
    }

    private final ChecklistSopMenuItem addPhotoFromCameraMenuItem(final ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createAddPhotoFromCameraModel(new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ChecklistMenuItemFactory.addPhotoFromCameraMenuItem$lambda$0(this.f$0, itemModel);
            }
        });
    }

    static final void addPhotoFromCameraMenuItem$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, ChecklistSopItemModel checklistSopItemModel) {
        checklistMenuItemFactory.menuController.hideMenu();
        checklistMenuItemFactory.sopItemHandler.displayPhotoCapture(checklistSopItemModel);
    }

    private final ChecklistSopMenuItem addPhotoFromLibraryMenuItem(final ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createAddPhotoFromLibraryModel(new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda4
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ChecklistMenuItemFactory.addPhotoFromLibraryMenuItem$lambda$0(this.f$0, itemModel);
            }
        });
    }

    static final void addPhotoFromLibraryMenuItem$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, ChecklistSopItemModel checklistSopItemModel) {
        checklistMenuItemFactory.menuController.hideMenu();
        checklistMenuItemFactory.sopItemHandler.addPhotosFromLibrary(checklistSopItemModel);
    }

    private final ChecklistSopMenuItem addNoteMenuItem(final ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createAddNoteModel(new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda6
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ChecklistMenuItemFactory.addNoteMenuItem$lambda$0(this.f$0, itemModel);
            }
        });
    }

    static final void addNoteMenuItem$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, ChecklistSopItemModel checklistSopItemModel) {
        checklistMenuItemFactory.menuController.hideMenu();
        checklistMenuItemFactory.sopItemHandler.displayNoteDetailView(checklistSopItemModel);
    }

    private final ChecklistSopMenuItem viewHistoryMenuItem(final ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createViewHistoryModel(new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ChecklistMenuItemFactory.viewHistoryMenuItem$lambda$0(this.f$0, itemModel);
            }
        });
    }

    static final void viewHistoryMenuItem$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, ChecklistSopItemModel checklistSopItemModel) {
        checklistMenuItemFactory.menuController.hideMenu();
        checklistMenuItemFactory.sopItemHandler.displayHistoryView(checklistSopItemModel);
    }

    private final ChecklistSopMenuItem complexEditMenuItem(final ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createComplexEditModel(new Action() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda3
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ChecklistMenuItemFactory.complexEditMenuItem$lambda$0(this.f$0, itemModel);
            }
        });
    }

    static final void complexEditMenuItem$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, ChecklistSopItemModel checklistSopItemModel) {
        checklistMenuItemFactory.menuController.hideMenu();
        checklistMenuItemFactory.sopItemHandler.displayDetailView(checklistSopItemModel);
    }

    private final ChecklistSopMenuItem titleItem(ChecklistSopItemModel itemModel) {
        return ChecklistSopMenuItem.INSTANCE.createChecklistTitleModel(itemModel.getNameLabel());
    }

    private final ChecklistSopMenuItem createChecklistMenuNavBarSpacer() {
        ChecklistSopMenuItem.Companion companion = ChecklistSopMenuItem.INSTANCE;
        int i = this.navBarHeight;
        if (i <= 0) {
            i = 28;
        }
        return companion.createSpacerModel(i);
    }

    public final void setupNavBarDetection(WorkfileChecklistSummaryView rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory$$ExternalSyntheticLambda5
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return ChecklistMenuItemFactory.setupNavBarDetection$lambda$0(this.f$0, view, windowInsets);
            }
        });
    }

    static final WindowInsets setupNavBarDetection$lambda$0(ChecklistMenuItemFactory checklistMenuItemFactory, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        checklistMenuItemFactory.navBarHeight = insets.getStableInsetBottom();
        return insets;
    }
}
