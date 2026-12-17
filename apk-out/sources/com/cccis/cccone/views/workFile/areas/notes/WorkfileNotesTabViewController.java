package com.cccis.cccone.views.workFile.areas.notes;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyItemSpacingDecorator;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.airbnb.epoxy.EpoxyVisibilityTracker;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.HeaderPlaceholderBindingModel_;
import com.cccis.cccone.R;
import com.cccis.cccone.WorkfileCardNoteBindingModel_;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.databinding.EpoxyWorkfileCardNoteBinding;
import com.cccis.cccone.databinding.WorkfileTabNotesBinding;
import com.cccis.cccone.views.workFile.IWorkfileActionsHandler;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.cccone.views.workFile.events.NewNoteSaved;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileNotesTabViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010:\u001a\u00020;H\u0014J\b\u0010=\u001a\u00020>H\u0014J\b\u0010?\u001a\u00020>H\u0014J\u0016\u0010@\u001a\u00020>2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\u0016\u0010D\u001a\u00020>2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020C0BH\u0002J\b\u0010F\u001a\u00020>H\u0014J\u0010\u0010G\u001a\u00020>2\u0006\u0010H\u001a\u00020IH\u0007J\b\u0010J\u001a\u00020>H\u0002J\b\u0010K\u001a\u00020>H\u0002J\u0010\u0010L\u001a\u00020>2\u0006\u0010M\u001a\u00020NH\u0002J\u0018\u0010O\u001a\u00020>2\u0006\u0010P\u001a\u00020C2\u0006\u0010Q\u001a\u00020RH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteActionDelegate;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "menuActionsHandler", "Lcom/cccis/cccone/views/workFile/IWorkfileActionsHandler;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/IWorkfileActionsHandler;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileTabNotesBinding;", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "navigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResolver", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "itemSpacing", "", "getItemSpacing", "()I", "setItemSpacing", "(I)V", "cardDefaultElevation", "", "cardSelectedElevation", "epoxyVisibilityTracker", "Lcom/airbnb/epoxy/EpoxyVisibilityTracker;", "recyclerView", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "fabContainer", "Landroid/widget/RelativeLayout;", "emptyNotesView", "Landroid/widget/LinearLayout;", "onPreExecute", "", "epoxyModelsLoaded", "run", "", "onActivated", "renderNotes", "notesList", "", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel;", "renderCards", "notes", "onDispose", "handleNewNoteEvent", "event", "Lcom/cccis/cccone/views/workFile/events/NewNoteSaved;", "handleNewNoteSaved", "scrolltoTopIfNeeded", "onAddNoteClicked", "v", "Landroid/view/View;", "onExpandClick", "note", "seeMoreView", "Lcom/cccis/cccone/views/workFile/areas/notes/ExpandableNoteArrowView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileNotesTabViewController extends WorkfileTabViewController implements IWorkfileAreaViewController, IDisposable, NoteActionDelegate {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;
    private final WorkfileTabNotesBinding binding;
    private float cardDefaultElevation;
    private float cardSelectedElevation;
    private final LinearLayout emptyNotesView;
    private boolean epoxyModelsLoaded;
    private final EpoxyVisibilityTracker epoxyVisibilityTracker;
    private final RelativeLayout fabContainer;
    private int itemSpacing;
    private final IWorkfileActionsHandler menuActionsHandler;

    @Inject
    public UINavigator navigator;
    private final EpoxyRecyclerView recyclerView;

    @Inject
    public ResourceResolver resolver;
    private final WorkfileTabItemIdentifier tabId;

    @Inject
    public WorkfileNotesViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileNotesTabViewController(BaseActivity activity, IWorkfileActionsHandler menuActionsHandler) {
        super(activity, R.layout.workfile_tab_notes, (INavigationController) null, (WorkfileViewController) null, 12, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(menuActionsHandler, "menuActionsHandler");
        this.menuActionsHandler = menuActionsHandler;
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        WorkfileTabNotesBinding workfileTabNotesBindingBind = WorkfileTabNotesBinding.bind(viewExtensions.firstChild(view));
        Intrinsics.checkNotNullExpressionValue(workfileTabNotesBindingBind, "bind(...)");
        this.binding = workfileTabNotesBindingBind;
        this.tabId = WorkfileTabItemIdentifier.Notes;
        this.epoxyVisibilityTracker = new EpoxyVisibilityTracker();
        this.title = getTabId().title();
        EpoxyRecyclerView recyclerView = workfileTabNotesBindingBind.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        RelativeLayout fabContainer = workfileTabNotesBindingBind.fabContainer;
        Intrinsics.checkNotNullExpressionValue(fabContainer, "fabContainer");
        this.fabContainer = fabContainer;
        LinearLayout emptyNotesView = workfileTabNotesBindingBind.emptyNotesView;
        Intrinsics.checkNotNullExpressionValue(emptyNotesView, "emptyNotesView");
        this.emptyNotesView = emptyNotesView;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    public final WorkfileNotesViewModel getViewModel() {
        WorkfileNotesViewModel workfileNotesViewModel = this.viewModel;
        if (workfileNotesViewModel != null) {
            return workfileNotesViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WorkfileNotesViewModel workfileNotesViewModel) {
        Intrinsics.checkNotNullParameter(workfileNotesViewModel, "<set-?>");
        this.viewModel = workfileNotesViewModel;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final UINavigator getNavigator() {
        UINavigator uINavigator = this.navigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    public final void setNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.navigator = uINavigator;
    }

    public final ResourceResolver getResolver() {
        ResourceResolver resourceResolver = this.resolver;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    public final void setResolver(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resolver = resourceResolver;
    }

    public final int getItemSpacing() {
        return this.itemSpacing;
    }

    public final void setItemSpacing(int i) {
        this.itemSpacing = i;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        super.onPreExecute();
        this.cardDefaultElevation = getResolver().getDimensionPixelSize(R.dimen.elevationDepth1);
        this.cardSelectedElevation = getResolver().getDimensionPixelSize(R.dimen.elevationDepth4);
        this.itemSpacing = getResolver().getDimensionPixelSize(R.dimen.card_view_list_item_spacing);
        return true;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.recyclerView.addItemDecoration(new EpoxyItemSpacingDecorator(this.itemSpacing));
        getViewModel().getNotesData().observe((LifecycleOwner) this.activity, new WorkfileNotesTabViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileNotesTabViewController.run$lambda$0(this.f$0, (List) obj);
            }
        }));
        this.recyclerView.setItemAnimator(null);
        this.epoxyVisibilityTracker.attach(this.recyclerView);
        this.fabContainer.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onAddNoteClicked(view);
            }
        });
        this.fabContainer.setVisibility(getAppViewModel().isUserTechnician() ? 8 : 0);
    }

    static final Unit run$lambda$0(WorkfileNotesTabViewController workfileNotesTabViewController, List list) {
        if (list != null) {
            workfileNotesTabViewController.renderNotes(list);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        if (this.epoxyModelsLoaded) {
            this.recyclerView.requestModelBuild();
        }
    }

    private final void renderNotes(List<NoteViewModel> notesList) {
        if (!notesList.isEmpty()) {
            renderCards(notesList);
            if (this.recyclerView.getVisibility() != 0) {
                this.recyclerView.setVisibility(0);
            }
            this.emptyNotesView.setVisibility(8);
            return;
        }
        if (this.emptyNotesView.getVisibility() != 0) {
            this.emptyNotesView.setVisibility(0);
        }
        this.recyclerView.setVisibility(8);
    }

    private final void renderCards(final List<NoteViewModel> notes) {
        this.recyclerView.withModels(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileNotesTabViewController.renderCards$lambda$0(notes, this, (EpoxyController) obj);
            }
        });
        this.epoxyModelsLoaded = true;
    }

    static final Unit renderCards$lambda$0(List list, WorkfileNotesTabViewController workfileNotesTabViewController, EpoxyController withModels) {
        Intrinsics.checkNotNullParameter(withModels, "$this$withModels");
        EpoxyController epoxyController = withModels;
        HeaderPlaceholderBindingModel_ headerPlaceholderBindingModel_ = new HeaderPlaceholderBindingModel_();
        headerPlaceholderBindingModel_.mo10323id((CharSequence) "epoxyHeaderPlaceholder");
        epoxyController.add(headerPlaceholderBindingModel_);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final NoteViewModel noteViewModel = (NoteViewModel) it.next();
            WorkfileCardNoteBindingModel_ workfileCardNoteBindingModel_ = new WorkfileCardNoteBindingModel_();
            WorkfileCardNoteBindingModel_ workfileCardNoteBindingModel_2 = workfileCardNoteBindingModel_;
            workfileCardNoteBindingModel_2.mo10377id(noteViewModel.getNoteID());
            workfileCardNoteBindingModel_2.note(noteViewModel);
            workfileCardNoteBindingModel_2.delegate((NoteActionDelegate) workfileNotesTabViewController);
            workfileCardNoteBindingModel_2.onUnbind(new OnModelUnboundListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController$$ExternalSyntheticLambda2
                @Override // com.airbnb.epoxy.OnModelUnboundListener
                public final void onModelUnbound(EpoxyModel epoxyModel, Object obj) {
                    WorkfileNotesTabViewController.renderCards$lambda$0$1$0$0((WorkfileCardNoteBindingModel_) epoxyModel, (DataBindingEpoxyModel.DataBindingHolder) obj);
                }
            });
            workfileCardNoteBindingModel_2.onVisibilityStateChanged(new OnModelVisibilityStateChangedListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController$$ExternalSyntheticLambda3
                @Override // com.airbnb.epoxy.OnModelVisibilityStateChangedListener
                public final void onVisibilityStateChanged(EpoxyModel epoxyModel, Object obj, int i) {
                    WorkfileNotesTabViewController.renderCards$lambda$0$1$0$1(noteViewModel, (WorkfileCardNoteBindingModel_) epoxyModel, (DataBindingEpoxyModel.DataBindingHolder) obj, i);
                }
            });
            epoxyController.add(workfileCardNoteBindingModel_);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderCards$lambda$0$1$0$1(NoteViewModel noteViewModel, WorkfileCardNoteBindingModel_ workfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        Intrinsics.checkNotNull(dataBindingHolder);
        ViewDataBinding dataBinding = dataBindingHolder.getDataBinding();
        if (dataBinding != null) {
            EpoxyWorkfileCardNoteBinding epoxyWorkfileCardNoteBinding = (EpoxyWorkfileCardNoteBinding) dataBinding;
            if (i != 1 || epoxyWorkfileCardNoteBinding.seeMoreView.getParentVisibilityToggling()) {
                return;
            }
            noteViewModel.setActive(false);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.databinding.EpoxyWorkfileCardNoteBinding");
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        if (this.viewModel != null) {
            getViewModel().getNotesData().removeObservers((LifecycleOwner) this.activity);
        }
        this.epoxyVisibilityTracker.detach(this.recyclerView);
        this.fabContainer.setOnClickListener(null);
        this.recyclerView.setAdapter(null);
        super.onDispose();
    }

    @Subscribe
    public final void handleNewNoteEvent(NewNoteSaved event) {
        Intrinsics.checkNotNullParameter(event, "event");
        handleNewNoteSaved();
    }

    private final void handleNewNoteSaved() {
        getViewModel().refreshNotesList();
        scrolltoTopIfNeeded();
    }

    private final void scrolltoTopIfNeeded() {
        if (getViewModel().getNumNotes() <= 0 || this.recyclerView.getAdapter() == null) {
            return;
        }
        this.recyclerView.post(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.recyclerView.scrollToPosition(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddNoteClicked(View v) {
        this.menuActionsHandler.addNoteFromButton();
    }

    @Override // com.cccis.cccone.views.workFile.areas.notes.NoteActionDelegate
    public void onExpandClick(NoteViewModel note, ExpandableNoteArrowView seeMoreView) {
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(seeMoreView, "seeMoreView");
        CardView cardView = (CardView) seeMoreView.getParent().getParent();
        if (cardView != null) {
            if (note.getIsExpanded()) {
                seeMoreView.collapse();
                cardView.setElevation(this.cardDefaultElevation);
                TextView noteTextView = seeMoreView.getNoteTextView();
                if (noteTextView != null) {
                    noteTextView.setMaxLines(3);
                    return;
                }
                return;
            }
            seeMoreView.expand();
            cardView.setElevation(this.cardSelectedElevation);
            TextView noteTextView2 = seeMoreView.getNoteTextView();
            if (noteTextView2 != null) {
                noteTextView2.setMaxLines(Integer.MAX_VALUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderCards$lambda$0$1$0$0(WorkfileCardNoteBindingModel_ workfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder bindingHolder) {
        Intrinsics.checkNotNullParameter(bindingHolder, "bindingHolder");
        ViewDataBinding dataBinding = bindingHolder.getDataBinding();
        if (dataBinding != null) {
            ((EpoxyWorkfileCardNoteBinding) dataBinding).seeMoreView.unbindView();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.databinding.EpoxyWorkfileCardNoteBinding");
    }
}
