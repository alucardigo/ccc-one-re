package com.cccis.cccone.views.workFile.areas.notes.createNote;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.cccis.cccone.services.workfile.INotesService;
import com.cccis.cccone.services.workfile.INotesServiceFactory;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetCategoryPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.PickerItemCategory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CreateNoteActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001%\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010'\u001a\u00020(H\u0002J\u001a\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0014\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00100\u001a\u00020(2\u0006\u00101\u001a\u000202H\u0002J\u0012\u00103\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u000105H\u0014J\u0016\u00106\u001a\u00020(2\f\u00107\u001a\b\u0012\u0004\u0012\u00020908H\u0002J\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020;082\f\u00107\u001a\b\u0012\u0004\u0012\u00020908H\u0002J\u0010\u0010<\u001a\u00020(2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020(H\u0016J\u000e\u0010@\u001a\u00020(2\u0006\u0010A\u001a\u00020BJ\b\u0010C\u001a\u00020(H\u0014J\u0010\u0010D\u001a\u00020(2\u0006\u0010E\u001a\u00020BH\u0002J\b\u0010F\u001a\u00020(H\u0016J\b\u0010G\u001a\u00020(H\u0002J\b\u0010H\u001a\u00020(H\u0002J\u0010\u0010I\u001a\u00020(2\u0006\u0010J\u001a\u000205H\u0014J\u0010\u0010K\u001a\u00020(2\u0006\u00104\u001a\u000205H\u0014J\u0012\u0010L\u001a\u0004\u0018\u00010B2\u0006\u00104\u001a\u000205H\u0002R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&¨\u0006M"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerListener;", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteBottomSheetListener;", "<init>", "()V", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "notesServiceFactory", "Lcom/cccis/cccone/services/workfile/INotesServiceFactory;", "getNotesServiceFactory", "()Lcom/cccis/cccone/services/workfile/INotesServiceFactory;", "setNotesServiceFactory", "(Lcom/cccis/cccone/services/workfile/INotesServiceFactory;)V", "fragment", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteFragment;", "getFragment", "()Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteFragment;", "setFragment", "(Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteFragment;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteViewModel;)V", "originText", "", "noteTypesDialogList", "Landroidx/recyclerview/widget/RecyclerView;", "noteTypesDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "backPressedCallback", "com/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActivity$backPressedCallback$1;", "proceedWithDefaultBack", "", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "configToolBarTitle", "titleRes", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "initNoteTypeBottomSheet", "noteTypes", "", "Lcom/cccis/cccone/domainobjects/NoteType;", "createNoteTypeCategoryItems", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItemCategory;", "bottomSheetPickerItemSelected", "item", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "onNoteTypeClick", "endActivityWithNoteResult", "newNote", "Lcom/cccis/cccone/domainobjects/Note;", "onDestroy", "setNoteActivityResult", "note", "finishAfterTransition", "showDiscardEditsDialog", "showDiscardOfflineEditsDialog", "onSaveInstanceState", "outState", "onRestoreInstanceState", "restoreNoteFromSaveState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateNoteActivity extends BaseRFActivity implements BottomSheetPickerListener, CreateNoteBottomSheetListener {
    public static final int $stable = 8;
    private final CreateNoteActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            CreateNoteViewModel viewModel = this.this$0.getViewModel();
            Intrinsics.checkNotNull(viewModel);
            Note newNote = viewModel.getNewNote();
            CreateNoteActivity createNoteActivity = this.this$0;
            if (newNote == null) {
                createNoteActivity.proceedWithDefaultBack();
                return;
            }
            boolean zIsDeviceOnline = createNoteActivity.getNetworkService().isDeviceOnline();
            CreateNoteActivity createNoteActivity2 = this.this$0;
            if (zIsDeviceOnline) {
                createNoteActivity2.showDiscardEditsDialog();
            } else {
                createNoteActivity2.showDiscardOfflineEditsDialog();
            }
        }
    };
    public CreateNoteFragment fragment;

    @Inject
    public NetworkConnectivityService networkService;
    private BottomSheetDialog noteTypesDialog;
    private RecyclerView noteTypesDialogList;

    @Inject
    public INotesServiceFactory notesServiceFactory;
    private String originText;
    private CreateNoteViewModel viewModel;

    public final NetworkConnectivityService getNetworkService() {
        NetworkConnectivityService networkConnectivityService = this.networkService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkService");
        return null;
    }

    public final void setNetworkService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkService = networkConnectivityService;
    }

    public final INotesServiceFactory getNotesServiceFactory() {
        INotesServiceFactory iNotesServiceFactory = this.notesServiceFactory;
        if (iNotesServiceFactory != null) {
            return iNotesServiceFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notesServiceFactory");
        return null;
    }

    public final void setNotesServiceFactory(INotesServiceFactory iNotesServiceFactory) {
        Intrinsics.checkNotNullParameter(iNotesServiceFactory, "<set-?>");
        this.notesServiceFactory = iNotesServiceFactory;
    }

    public final CreateNoteFragment getFragment() {
        CreateNoteFragment createNoteFragment = this.fragment;
        if (createNoteFragment != null) {
            return createNoteFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final void setFragment(CreateNoteFragment createNoteFragment) {
        Intrinsics.checkNotNullParameter(createNoteFragment, "<set-?>");
        this.fragment = createNoteFragment;
    }

    public final CreateNoteViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel(CreateNoteViewModel createNoteViewModel) {
        this.viewModel = createNoteViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void proceedWithDefaultBack() {
        setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        setEnabled(true);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof CreateNoteComponent) {
            CreateNoteComponent.INSTANCE.inject(instance, (CreateNoteComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            return ((AuthenticatedActivityComponent) parentComponent).getCreateNoteComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    private final void configToolBarTitle(int titleRes) {
        Toolbar toolbar = getToolbar();
        if (toolbar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ((TextView) toolbar.findViewById(R.id.tb_title)).setText(titleRes);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, 4, null);
        overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_bottom, com.cccis.framework.ui.R.anim.hold);
        setContentView(R.layout.activity_comment_box);
        configToolBarTitle(R.string.createNoteActivityTitle);
        long longExtra = getIntent().getLongExtra(CreateNoteActivityKt.NOTES_WORKFILE_ID_KEY, 0L);
        this.originText = getIntent().getStringExtra(CreateNoteActivityKt.NOTE_CREATE_ORIGIN_KEY);
        INotesService iNotesServiceCreate = getNotesServiceFactory().create(longExtra);
        this.viewModel = new CreateNoteViewModel(iNotesServiceCreate);
        initNoteTypeBottomSheet(iNotesServiceCreate.getNoteTypes());
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("CreateNoteFragment");
        CreateNoteFragment createNoteFragmentNewInstance = fragmentFindFragmentByTag instanceof CreateNoteFragment ? (CreateNoteFragment) fragmentFindFragmentByTag : null;
        if (createNoteFragmentNewInstance == null) {
            createNoteFragmentNewInstance = CreateNoteFragment.INSTANCE.newInstance();
        }
        setFragment(createNoteFragmentNewInstance);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.container, getFragment(), "CreateNoteFragment").commitNow();
        }
        inject(getFragment(), getDaggerComponent());
    }

    private final void initNoteTypeBottomSheet(List<NoteType> noteTypes) {
        CreateNoteActivity createNoteActivity = this;
        BottomSheetPickerView bottomSheetPickerViewInitBottomSheetPickerAdapter = new BottomSheetPickerView(createNoteActivity, R.string.noteTypeSheetTitle).initBottomSheetPickerAdapter(new BottomSheetCategoryPickerAdapter(createNoteTypeCategoryItems(noteTypes), this));
        this.noteTypesDialogList = bottomSheetPickerViewInitBottomSheetPickerAdapter.getRecyclerView();
        this.noteTypesDialog = new CCCBottomSheetDialog(createNoteActivity, R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerViewInitBottomSheetPickerAdapter);
    }

    private final List<PickerItemCategory> createNoteTypeCategoryItems(List<NoteType> noteTypes) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (NoteType noteType : noteTypes) {
            if (!map.containsKey(noteType.getNoteCategoryDescription())) {
                map.put(noteType.getNoteCategoryDescription(), new ArrayList());
            }
            Object obj = map.get(noteType.getNoteCategoryDescription());
            Intrinsics.checkNotNull(obj);
            ((ArrayList) obj).add(noteType);
        }
        for (String str : CollectionsKt.sortedWith(new ArrayList(map.keySet()), new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$createNoteTypeCategoryItems$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String str2 = (String) t;
                Intrinsics.checkNotNull(str2);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str3 = (String) t2;
                Intrinsics.checkNotNull(str3);
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = str3.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        })) {
            Object obj2 = map.get(str);
            Intrinsics.checkNotNull(obj2);
            Iterable<NoteType> iterable = (Iterable) obj2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (NoteType noteType2 : iterable) {
                long noteTypeID = noteType2.getNoteTypeID();
                String name = noteType2.getName();
                Intrinsics.checkNotNull(name);
                arrayList2.add(new BottomSheetPickerItem(noteTypeID, name, noteType2));
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$createNoteTypeCategoryItems$lambda$2$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String display = ((BottomSheetPickerItem) t).getDisplay();
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = display.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String display2 = ((BottomSheetPickerItem) t2).getDisplay();
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = display2.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
            Intrinsics.checkNotNull(str);
            arrayList.add(new PickerItemCategory(str, listSortedWith, null, 4, null));
        }
        return arrayList;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener
    public void bottomSheetPickerItemSelected(BottomSheetPickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        CreateNoteViewModel createNoteViewModel = this.viewModel;
        Intrinsics.checkNotNull(createNoteViewModel);
        MutableLiveData<NoteType> noteTypeObservable = createNoteViewModel.getNoteTypeObservable();
        Object item2 = item.getItem();
        Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.cccis.cccone.domainobjects.NoteType");
        noteTypeObservable.setValue((NoteType) item2);
        BottomSheetDialog bottomSheetDialog = this.noteTypesDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTypesDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.dismiss();
        getFragment().onNoteTypeDialogDismissed();
    }

    @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteBottomSheetListener
    public void onNoteTypeClick() {
        RecyclerView recyclerView = this.noteTypesDialogList;
        BottomSheetDialog bottomSheetDialog = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTypesDialogList");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        BottomSheetCategoryPickerAdapter bottomSheetCategoryPickerAdapter = adapter instanceof BottomSheetCategoryPickerAdapter ? (BottomSheetCategoryPickerAdapter) adapter : null;
        if (bottomSheetCategoryPickerAdapter != null) {
            int selectedPosition = bottomSheetCategoryPickerAdapter.getSelectedPosition();
            RecyclerView recyclerView2 = this.noteTypesDialogList;
            if (selectedPosition <= 0) {
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteTypesDialogList");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(0);
            } else {
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteTypesDialogList");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(selectedPosition);
            }
            BottomSheetDialog bottomSheetDialog2 = this.noteTypesDialog;
            if (bottomSheetDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteTypesDialog");
            } else {
                bottomSheetDialog = bottomSheetDialog2;
            }
            bottomSheetDialog.show();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$endActivityWithNoteResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: CreateNoteActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$endActivityWithNoteResult$1", f = "CreateNoteActivity.kt", i = {}, l = {Token.COMMENT}, m = "invokeSuspend", n = {}, nl = {Token.GENEXPR}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreateNoteActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CreateNoteActivity.this.finishAfterTransition();
            return Unit.INSTANCE;
        }
    }

    public final void endActivityWithNoteResult(Note newNote) {
        Intrinsics.checkNotNullParameter(newNote, "newNote");
        setNoteActivityResult(newNote);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        RecyclerView recyclerView = this.noteTypesDialogList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTypesDialogList");
            recyclerView = null;
        }
        recyclerView.setAdapter(null);
        CreateNoteViewModel createNoteViewModel = this.viewModel;
        Intrinsics.checkNotNull(createNoteViewModel);
        createNoteViewModel.clear();
        this.viewModel = null;
        super.onDestroy();
    }

    private final void setNoteActivityResult(Note note) {
        Intent intent = new Intent();
        intent.putExtra(CreateNoteActivityKt.NOTE_RESULT_KEY, note.toDto());
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(com.cccis.framework.ui.R.anim.hold, R.anim.slide_out_bottom_500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDiscardEditsDialog() {
        getAppDialog().displayNegativePositivePickerDialog(R.string.discardNoteTitle, (CharSequence) null, R.string.continueEditing, R.string.discardButton, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CreateNoteActivity.showDiscardEditsDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
    }

    static final void showDiscardEditsDialog$lambda$0(CreateNoteActivity createNoteActivity, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            dialogInterface.dismiss();
        } else {
            if (i != -1) {
                return;
            }
            dialogInterface.dismiss();
            createNoteActivity.proceedWithDefaultBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDiscardOfflineEditsDialog() {
        getAppDialog().displayNegativePositivePickerDialog(R.string.discardOfflineEditsTitle, R.string.discardOfflineEditsMessage, R.string.discardButton, R.string.cancel_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CreateNoteActivity.showDiscardOfflineEditsDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
    }

    static final void showDiscardOfflineEditsDialog$lambda$0(CreateNoteActivity createNoteActivity, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        dialogInterface.dismiss();
        createNoteActivity.proceedWithDefaultBack();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.viewModel != null) {
            JsonSerializer jsonSerializer = new JsonSerializer();
            CreateNoteViewModel createNoteViewModel = this.viewModel;
            Intrinsics.checkNotNull(createNoteViewModel);
            outState.putString(CreateNoteActivityKt.NOTE_SAVED_STATE_KEY, jsonSerializer.serialize(createNoteViewModel.getNote()));
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Note noteRestoreNoteFromSaveState;
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        if (this.viewModel == null || (noteRestoreNoteFromSaveState = restoreNoteFromSaveState(savedInstanceState)) == null) {
            return;
        }
        CreateNoteViewModel createNoteViewModel = this.viewModel;
        Intrinsics.checkNotNull(createNoteViewModel);
        createNoteViewModel.setNote(noteRestoreNoteFromSaveState);
    }

    private final Note restoreNoteFromSaveState(Bundle savedInstanceState) {
        String string = savedInstanceState.getString(CreateNoteActivityKt.NOTE_SAVED_STATE_KEY);
        if (string != null) {
            return (Note) new JsonSerializer().deserialize(string, Note.class);
        }
        return null;
    }
}
