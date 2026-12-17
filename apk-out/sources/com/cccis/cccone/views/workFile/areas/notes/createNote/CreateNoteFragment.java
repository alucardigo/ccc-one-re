package com.cccis.cccone.views.workFile.areas.notes.createNote;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.databinding.WorkfileCreateNoteViewBinding;
import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteDto;
import com.cccis.cccone.services.workfile.INotesService;
import com.cccis.cccone.services.workfile.NotesError;
import com.cccis.cccone.services.workfile.NotesResult;
import com.cccis.cccone.views.workFile.areas.notes.NoteCreateError;
import com.cccis.cccone.views.workFile.areas.notes.NoteCreated;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.MaterialTextLayout;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: CreateNoteFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0016J$\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\u0012\u0010D\u001a\u0002092\b\u0010B\u001a\u0004\u0018\u00010CH\u0017J\u0010\u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020CH\u0016J\b\u0010I\u001a\u000209H\u0002J\b\u0010J\u001a\u000209H\u0016J\b\u0010K\u001a\u000209H\u0016J\b\u0010L\u001a\u000209H\u0016J\b\u0010M\u001a\u000209H\u0016J\b\u0010N\u001a\u000209H\u0002J \u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020SH\u0082@¢\u0006\u0002\u0010TJ\u0010\u0010U\u001a\u0002092\u0006\u0010V\u001a\u00020WH\u0002J\b\u0010X\u001a\u00020YH\u0007J\b\u0010Z\u001a\u00020YH\u0007J\b\u0010[\u001a\u00020YH\u0007J\b\u0010\\\u001a\u00020YH\u0007J\b\u0010]\u001a\u000209H\u0002J\b\u0010^\u001a\u000209H\u0002J\b\u0010_\u001a\u000209H\u0002J\u0006\u0010`\u001a\u000209J\u0018\u0010a\u001a\u0002092\u0006\u0010b\u001a\u00020=2\u0006\u0010c\u001a\u00020dH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00101R\u000e\u0010E\u001a\u00020FX\u0082D¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteFragment;", "Landroidx/fragment/app/Fragment;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActionsListener;", "<init>", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "setAppDialog", "(Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileCreateNoteViewBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/WorkfileCreateNoteViewBinding;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteViewModel;", "bottomSheetListener", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteBottomSheetListener;", "noteTypeEditText", "Lcom/google/android/material/textfield/TextInputEditText;", "getNoteTypeEditText", "()Lcom/google/android/material/textfield/TextInputEditText;", "noteTypeLayout", "Lcom/cccis/framework/ui/MaterialTextLayout;", "getNoteTypeLayout", "()Lcom/cccis/framework/ui/MaterialTextLayout;", "noteText", "Landroid/widget/EditText;", "getNoteText", "()Landroid/widget/EditText;", "nsvNote", "Landroidx/core/widget/NestedScrollView;", "getNsvNote", "()Landroidx/core/widget/NestedScrollView;", "criticalIcon", "Landroid/widget/ImageView;", "getCriticalIcon", "()Landroid/widget/ImageView;", "noteTextErrorMessage", "Landroid/widget/TextView;", "getNoteTextErrorMessage", "()Landroid/widget/TextView;", "noteTypeIcon", "getNoteTypeIcon", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "noteStateKey", "", "onSaveInstanceState", "outState", "observeData", "onDestroyView", "onDetach", "onNoteTypeClick", "onCreateNoteClicked", "trySaveNewNote", "saveNote", "Lcom/cccis/cccone/domainobjects/Note;", "newNote", "act", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActivity;", "(Lcom/cccis/cccone/domainobjects/Note;Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleNotesError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "indicatorRed", "", "grey68", "midGrey", "primaryBlue", "clearNoteTypeError", "displayNoteTypeError", "displayNoNoteError", "onNoteTypeDialogDismissed", "onNoteTextFocusChange", Promotion.ACTION_VIEW, "hasFocus", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateNoteFragment extends Fragment implements CoroutineScope, CreateNoteActionsListener {

    @Inject
    public IAnalyticsService analytics;

    @Inject
    public ApplicationDialog appDialog;
    private CreateNoteBottomSheetListener bottomSheetListener;
    private final CoroutineContext coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    private final String noteStateKey = "NOTE_STATE_KEY";
    private CreateNoteViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment$saveNote$1, reason: invalid class name */
    /* JADX INFO: compiled from: CreateNoteFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment", f = "CreateNoteFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {189}, m = "saveNote", n = {"newNote", "act", "$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-CreateNoteFragment$saveNote$2"}, nl = {191}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CreateNoteFragment.this.saveNote(null, null, this);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActionsListener
    public /* bridge */ /* synthetic */ Unit onNoteTypeClick() {
        m11375onNoteTypeClick();
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final IAnalyticsService getAnalytics() {
        IAnalyticsService iAnalyticsService = this.analytics;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analytics = iAnalyticsService;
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

    private final WorkfileCreateNoteViewBinding getBinding() {
        View view = getView();
        Object tag = view != null ? view.getTag() : null;
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.cccis.cccone.databinding.WorkfileCreateNoteViewBinding");
        return (WorkfileCreateNoteViewBinding) tag;
    }

    private final TextInputEditText getNoteTypeEditText() {
        TextInputEditText noteTypeEditText = getBinding().noteTypeEditText;
        Intrinsics.checkNotNullExpressionValue(noteTypeEditText, "noteTypeEditText");
        return noteTypeEditText;
    }

    private final MaterialTextLayout getNoteTypeLayout() {
        MaterialTextLayout noteTypeLayout = getBinding().noteTypeLayout;
        Intrinsics.checkNotNullExpressionValue(noteTypeLayout, "noteTypeLayout");
        return noteTypeLayout;
    }

    private final EditText getNoteText() {
        EditText noteText = getBinding().noteText;
        Intrinsics.checkNotNullExpressionValue(noteText, "noteText");
        return noteText;
    }

    private final NestedScrollView getNsvNote() {
        NestedScrollView nsvNote = getBinding().nsvNote;
        Intrinsics.checkNotNullExpressionValue(nsvNote, "nsvNote");
        return nsvNote;
    }

    private final ImageView getCriticalIcon() {
        ImageView criticalIcon = getBinding().criticalIcon;
        Intrinsics.checkNotNullExpressionValue(criticalIcon, "criticalIcon");
        return criticalIcon;
    }

    private final TextView getNoteTextErrorMessage() {
        TextView noteTextErrorMessage = getBinding().noteTextErrorMessage;
        Intrinsics.checkNotNullExpressionValue(noteTextErrorMessage, "noteTextErrorMessage");
        return noteTextErrorMessage;
    }

    private final ImageView getNoteTypeIcon() {
        ImageView noteTypeIcon = getBinding().noteTypeIcon;
        Intrinsics.checkNotNullExpressionValue(noteTypeIcon, "noteTypeIcon");
        return noteTypeIcon;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof CreateNoteBottomSheetListener) {
            this.bottomSheetListener = (CreateNoteBottomSheetListener) context;
            return;
        }
        throw new IllegalArgumentException(context + " must implement CreateNoteBottomSheetListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WorkfileCreateNoteViewBinding workfileCreateNoteViewBindingInflate = WorkfileCreateNoteViewBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(workfileCreateNoteViewBindingInflate, "inflate(...)");
        workfileCreateNoteViewBindingInflate.getRoot().setTag(workfileCreateNoteViewBindingInflate);
        View root = workfileCreateNoteViewBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        NoteDto noteDto;
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        CreateNoteActivity createNoteActivity = activity instanceof CreateNoteActivity ? (CreateNoteActivity) activity : null;
        if (createNoteActivity != null) {
            this.viewModel = createNoteActivity.getViewModel();
            getBinding().setLifecycleOwner(getViewLifecycleOwner());
            getBinding().setActionsListener(this);
            getBinding().setViewModel(this.viewModel);
            getNoteText().setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CreateNoteFragment.onActivityCreated$lambda$0(this.f$0, view, motionEvent);
                }
            });
            observeData();
            if (savedInstanceState == null || (noteDto = (NoteDto) savedInstanceState.getParcelable(this.noteStateKey)) == null) {
                return;
            }
            CreateNoteViewModel createNoteViewModel = this.viewModel;
            Intrinsics.checkNotNull(createNoteViewModel);
            createNoteViewModel.resetFromUi(noteDto);
        }
    }

    static final boolean onActivityCreated$lambda$0(CreateNoteFragment createNoteFragment, View view, MotionEvent motionEvent) {
        createNoteFragment.getNsvNote().requestDisallowInterceptTouchEvent((motionEvent.getAction() & 255) != 1);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        NoteDto noteDtoStashNote;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        CreateNoteViewModel createNoteViewModel = this.viewModel;
        if (createNoteViewModel == null || (noteDtoStashNote = createNoteViewModel.stashNote()) == null) {
            return;
        }
        outState.putParcelable(this.noteStateKey, noteDtoStashNote);
    }

    private final void observeData() {
        CreateNoteViewModel createNoteViewModel = this.viewModel;
        Intrinsics.checkNotNull(createNoteViewModel);
        createNoteViewModel.getNoteTypeDisplayObservable().observe(getViewLifecycleOwner(), new CreateNoteFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNoteFragment.observeData$lambda$0(this.f$0, (String) obj);
            }
        }));
        CreateNoteViewModel createNoteViewModel2 = this.viewModel;
        Intrinsics.checkNotNull(createNoteViewModel2);
        createNoteViewModel2.isCriticalObservable().observe(getViewLifecycleOwner(), new CreateNoteFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNoteFragment.observeData$lambda$1(this.f$0, ((Boolean) obj).booleanValue());
            }
        }));
    }

    static final Unit observeData$lambda$0(CreateNoteFragment createNoteFragment, String str) {
        Editable text = createNoteFragment.getNoteTypeEditText().getText();
        String string = text != null ? text.toString() : null;
        if (str == null) {
            str = "";
        }
        if (!Intrinsics.areEqual(str, string)) {
            createNoteFragment.getNoteTypeLayout().setHint("Type*");
            createNoteFragment.getNoteTypeEditText().setText(str);
        }
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$1(CreateNoteFragment createNoteFragment, boolean z) {
        if (z) {
            createNoteFragment.getCriticalIcon().setImageTintList(ColorStateList.valueOf(createNoteFragment.indicatorRed()));
        } else {
            createNoteFragment.getCriticalIcon().setImageTintList(ColorStateList.valueOf(createNoteFragment.midGrey()));
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        getBinding().noteText.setOnFocusChangeListener(null);
        getBinding().unbind();
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        CreateNoteViewModel createNoteViewModel = this.viewModel;
        Intrinsics.checkNotNull(createNoteViewModel);
        createNoteViewModel.clear();
        this.viewModel = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.bottomSheetListener = null;
        super.onDetach();
    }

    /* JADX INFO: renamed from: onNoteTypeClick, reason: collision with other method in class */
    public void m11375onNoteTypeClick() {
        clearNoteTypeError();
        FragmentActivity activity = getActivity();
        CreateNoteActivity createNoteActivity = activity instanceof CreateNoteActivity ? (CreateNoteActivity) activity : null;
        if (createNoteActivity != null) {
            createNoteActivity.onNoteTypeClick();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActionsListener
    public void onCreateNoteClicked() {
        String string = StringsKt.trim((CharSequence) String.valueOf(getNoteTypeEditText().getText())).toString();
        String string2 = StringsKt.trim((CharSequence) getNoteText().getText().toString()).toString();
        boolean z = string.length() == 0;
        boolean z2 = string2.length() == 0;
        if (!z && !z2) {
            trySaveNewNote();
            return;
        }
        if (z) {
            displayNoteTypeError();
        }
        if (z2) {
            displayNoNoteError();
        }
    }

    private final void trySaveNewNote() {
        FragmentActivity activity = getActivity();
        CreateNoteActivity createNoteActivity = activity instanceof CreateNoteActivity ? (CreateNoteActivity) activity : null;
        if (createNoteActivity != null) {
            CreateNoteViewModel createNoteViewModel = this.viewModel;
            Intrinsics.checkNotNull(createNoteViewModel);
            Note newNote = createNoteViewModel.getNewNote();
            if (newNote != null) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11681(newNote, createNoteActivity, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment$trySaveNewNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CreateNoteFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment$trySaveNewNote$1", f = "CreateNoteFragment.kt", i = {}, l = {Token.TAGGED_TEMPLATE_LITERAL}, m = "invokeSuspend", n = {}, nl = {175}, s = {}, v = 2)
    static final class C11681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CreateNoteActivity $act;
        final /* synthetic */ Note $newNote;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11681(Note note, CreateNoteActivity createNoteActivity, Continuation<? super C11681> continuation) {
            super(2, continuation);
            this.$newNote = note;
            this.$act = createNoteActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreateNoteFragment.this.new C11681(this.$newNote, this.$act, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CreateNoteFragment.this.saveNote(this.$newNote, this.$act, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Note note = (Note) obj;
            if (note != null) {
                CreateNoteFragment.this.getAnalytics().mo11315track(NoteCreated.INSTANCE);
                this.$act.endActivityWithNoteResult(note);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4 A[Catch: all -> 0x0047, Exception -> 0x004a, TRY_LEAVE, TryCatch #2 {Exception -> 0x004a, blocks: (B:12:0x0043, B:26:0x009c, B:28:0x00a4, B:31:0x00b1), top: B:52:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1 A[Catch: all -> 0x0047, Exception -> 0x004a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x004a, blocks: (B:12:0x0043, B:26:0x009c, B:28:0x00a4, B:31:0x00b1), top: B:52:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.cccis.cccone.domainobjects.Note, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r12v6, types: [com.cccis.framework.core.android.objectModel.IDisposable, java.lang.Object] */
    public final Object saveNote(Note note, CreateNoteActivity createNoteActivity, Continuation<? super Note> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        LoadingViewController loadingViewControllerCreate;
        ?? r11;
        Exception e;
        LoadingViewController loadingViewController;
        ?? r12;
        ?? r13;
        ?? r14;
        NotesResult notesResult;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        Note note2 = null;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    loadingViewControllerCreate = LoadingViewController.INSTANCE.create(createNoteActivity, "Saving note");
                    try {
                        LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                        loadingViewController2.show();
                        try {
                            CreateNoteViewModel createNoteViewModel = this.viewModel;
                            Intrinsics.checkNotNull(createNoteViewModel);
                            INotesService notesService = createNoteViewModel.getNotesService();
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(note);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(createNoteActivity);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                            anonymousClass1.L$3 = loadingViewControllerCreate;
                            anonymousClass1.L$4 = loadingViewController2;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.I$1 = 0;
                            anonymousClass1.I$2 = 0;
                            anonymousClass1.label = 1;
                            Object objCreateNoteAsync = notesService.createNoteAsync(note, anonymousClass1);
                            if (objCreateNoteAsync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r12 = loadingViewControllerCreate;
                            obj = objCreateNoteAsync;
                            loadingViewController = loadingViewController2;
                            notesResult = (NotesResult) obj;
                            if (notesResult.getError() != null) {
                                handleNotesError(notesResult.getError());
                                r14 = r12;
                                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                                r13 = r14;
                            } else {
                                Note result = notesResult.getResult();
                                Intrinsics.checkNotNull(result);
                                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                                note2 = result;
                                r13 = r12;
                            }
                        } catch (Exception e2) {
                            r11 = loadingViewControllerCreate;
                            e = e2;
                            loadingViewController = loadingViewController2;
                            handleNotesError(e);
                            r14 = r11;
                        } catch (Throwable th) {
                            th = th;
                            note = loadingViewController2;
                            LoadingViewController.hide$default(note, false, null, 3, null);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        loadingViewControllerCreate.dispose();
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = anonymousClass1.I$2;
                    int i3 = anonymousClass1.I$1;
                    int i4 = anonymousClass1.I$0;
                    loadingViewController = (LoadingViewController) anonymousClass1.L$4;
                    r11 = (IDisposable) anonymousClass1.L$3;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r12 = r11;
                        notesResult = (NotesResult) obj;
                        if (notesResult.getError() != null) {
                            handleNotesError(notesResult.getError());
                            r14 = r12;
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            r13 = r14;
                        } else {
                            Note result2 = notesResult.getResult();
                            Intrinsics.checkNotNull(result2);
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            note2 = result2;
                            r13 = r12;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        handleNotesError(e);
                        r14 = r11;
                    }
                }
                r13.dispose();
                return note2;
            } catch (Throwable th3) {
                th = th3;
                loadingViewControllerCreate = createNoteActivity;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private final void handleNotesError(Throwable error) {
        if (error instanceof NotesError) {
            NotesError notesError = (NotesError) error;
            if (notesError.getThrowable() != null) {
                error = notesError.getThrowable();
            }
        }
        String message = error.getMessage();
        if (message == null) {
            message = error.toString();
        }
        getAnalytics().mo11315track(new NoteCreateError(message));
        getAppDialog().displayError(error, null, CreateNoteActivityKt.NOTE_SAVE_ERROR_TITLE);
    }

    public final int indicatorRed() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getOrResolve(fragmentActivityRequireActivity, R.color.indicator_red);
    }

    public final int grey68() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getOrResolve(fragmentActivityRequireActivity, R.color.grey68);
    }

    public final int midGrey() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getOrResolve(fragmentActivityRequireActivity, R.color.midGrey);
    }

    public final int primaryBlue() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getOrResolve(fragmentActivityRequireActivity, R.color.primaryBlue);
    }

    private final void clearNoteTypeError() {
        getNoteTypeLayout().setError("");
        getNoteTypeEditText().setHintTextColor(midGrey());
        getNoteTypeIcon().setImageTintList(ColorStateList.valueOf(midGrey()));
    }

    private final void displayNoteTypeError() {
        getNoteTypeLayout().setError("Note Type is required.");
        getNoteTypeLayout().setHint("");
        getNoteTypeEditText().setHint("Type*");
        getNoteTypeEditText().setHintTextColor(indicatorRed());
        getNoteTypeIcon().setImageTintList(ColorStateList.valueOf(indicatorRed()));
    }

    private final void displayNoNoteError() {
        getNoteText().setBackground(ContextCompat.getDrawable(requireActivity(), com.cccis.framework.ui.R.drawable.bkgd_error_create_note));
        getNoteText().setHintTextColor(indicatorRed());
        getNoteTextErrorMessage().setText("Note is required.");
        getNoteTextErrorMessage().setVisibility(0);
    }

    public final void onNoteTypeDialogDismissed() {
        getNoteTypeLayout().setError(null);
        getNoteTypeIcon().setImageTintList(ColorStateList.valueOf(midGrey()));
    }

    @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActionsListener
    public void onNoteTextFocusChange(View view, boolean hasFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        EditText editText = (EditText) view;
        getNoteTextErrorMessage().setVisibility(4);
        getNoteTextErrorMessage().setText("");
        getNoteText().setBackground(ContextCompat.getDrawable(requireActivity(), com.cccis.framework.ui.R.drawable.bkgd_comment));
        getNoteText().setHintTextColor(grey68());
        if (getNoteTextErrorMessage().getVisibility() == 0) {
            getNoteText().setHintTextColor(indicatorRed());
        }
        if (editText.isFocused()) {
            getNoteText().setHintTextColor(primaryBlue());
        }
    }

    /* JADX INFO: compiled from: CreateNoteFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CreateNoteFragment newInstance() {
            return new CreateNoteFragment();
        }
    }
}
