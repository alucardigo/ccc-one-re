package com.cccis.cccone.views.workFile.areas.notes;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.app.ui.ViewExtensionsKt;
import com.cccis.cccone.databinding.WorkfileCardExpandArrowViewBinding;
import com.cccis.framework.core.android.objectModel.IDisposable;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u001e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0012J\u000f\u0010)\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0002J\b\u0010.\u001a\u00020!H\u0002J\b\u00102\u001a\u00020!H\u0002J\u0018\u00103\u001a\u00020!2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205H\u0002J\u0010\u00107\u001a\u00020!2\u0006\u00108\u001a\u000205H\u0002J$\u00109\u001a\u00020!2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020!0;2\u0006\u00108\u001a\u000205H\u0002J$\u0010A\u001a\u00020!2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020!0;2\u0006\u0010B\u001a\u000205H\u0002J\b\u0010D\u001a\u00020*H\u0016J\b\u0010E\u001a\u00020!H\u0016J\b\u0010F\u001a\u00020!H\u0002J\u0006\u0010G\u001a\u00020!J\b\u0010H\u001a\u00020!H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u000e\u0010C\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/ExpandableNoteArrowView;", "Landroid/widget/FrameLayout;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileCardExpandArrowViewBinding;", "expandArrow", "Landroid/widget/ImageView;", "seeMoreViewContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "noteTextView", "Landroid/widget/TextView;", "getNoteTextView", "()Landroid/widget/TextView;", "setNoteTextView", "(Landroid/widget/TextView;)V", "noteModel", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel;", "actionDelegate", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteActionDelegate;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "scope", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "expand", "", "collapse", "clickListener", "Landroid/view/View$OnClickListener;", "bindAndConfigure", "viewModel", "delegate", "textView", "configureData", "", "()Ljava/lang/Boolean;", "configureView", "configureInvisible", "configureVisible", "globalLayoutListenerAttached", "textViewLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "attachTextLayoutListener", "forceTriggerGlobalLayoutChange", "delay1", "", "delay2", "configureTextViewLater", "delayMs", "triggerGlobalLayoutByMaxLines", "completion", "Lkotlin/Function1;", "parentVisibilityToggling", "getParentVisibilityToggling", "()Z", "setParentVisibilityToggling", "(Z)V", "triggerGlobalLayoutParentVisibility", "delay", "disposed", "isDisposed", "dispose", "clearForRebinding", "unbindView", "clearTextLayoutListener", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandableNoteArrowView extends FrameLayout implements IDisposable {
    public static final int $stable = 8;
    private NoteActionDelegate actionDelegate;
    private final WorkfileCardExpandArrowViewBinding binding;
    private final View.OnClickListener clickListener;
    private CoroutineScope coroutineScope;
    private boolean disposed;
    private final ImageView expandArrow;
    private boolean globalLayoutListenerAttached;
    private NoteViewModel noteModel;
    private TextView noteTextView;
    private boolean parentVisibilityToggling;
    private final ConstraintLayout seeMoreViewContent;
    private final ViewTreeObserver.OnGlobalLayoutListener textViewLayoutListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableNoteArrowView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableNoteArrowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExpandableNoteArrowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        WorkfileCardExpandArrowViewBinding workfileCardExpandArrowViewBindingInflate = WorkfileCardExpandArrowViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileCardExpandArrowViewBindingInflate, "inflate(...)");
        this.binding = workfileCardExpandArrowViewBindingInflate;
        ImageView expandArrow = workfileCardExpandArrowViewBindingInflate.expandArrow;
        Intrinsics.checkNotNullExpressionValue(expandArrow, "expandArrow");
        this.expandArrow = expandArrow;
        ConstraintLayout seeMoreViewContent = workfileCardExpandArrowViewBindingInflate.seeMoreViewContent;
        Intrinsics.checkNotNullExpressionValue(seeMoreViewContent, "seeMoreViewContent");
        this.seeMoreViewContent = seeMoreViewContent;
        this.coroutineScope = (CoroutineScope) context;
        this.clickListener = new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpandableNoteArrowView.clickListener$lambda$0(this.f$0, view);
            }
        };
        this.textViewLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ExpandableNoteArrowView.textViewLayoutListener$lambda$0(this.f$0);
            }
        };
    }

    public /* synthetic */ ExpandableNoteArrowView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getNoteTextView() {
        return this.noteTextView;
    }

    public final void setNoteTextView(TextView textView) {
        this.noteTextView = textView;
    }

    private final CoroutineScope getScope() {
        CoroutineScope coroutineScope = this.coroutineScope;
        Intrinsics.checkNotNull(coroutineScope);
        return coroutineScope;
    }

    public final void expand() {
        NoteViewModel noteViewModel = this.noteModel;
        if (noteViewModel != null) {
            noteViewModel.setExpanded(true);
        }
        if (this.expandArrow.getRotation() == 90.0f) {
            return;
        }
        this.expandArrow.setRotation(90.0f);
    }

    public final void collapse() {
        NoteViewModel noteViewModel = this.noteModel;
        if (noteViewModel != null) {
            noteViewModel.setExpanded(false);
        }
        if (this.expandArrow.getRotation() == -90.0f) {
            return;
        }
        this.expandArrow.setRotation(-90.0f);
    }

    static final void clickListener$lambda$0(ExpandableNoteArrowView expandableNoteArrowView, View view) {
        NoteViewModel noteViewModel = expandableNoteArrowView.noteModel;
        NoteActionDelegate noteActionDelegate = expandableNoteArrowView.actionDelegate;
        if (noteViewModel == null || noteActionDelegate == null) {
            return;
        }
        noteActionDelegate.onExpandClick(noteViewModel, expandableNoteArrowView);
    }

    public final void bindAndConfigure(NoteViewModel viewModel, NoteActionDelegate delegate, TextView textView) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(textView, "textView");
        clearForRebinding();
        this.noteModel = viewModel;
        this.actionDelegate = delegate;
        this.noteTextView = textView;
        collapse();
        if (this.coroutineScope == null) {
            return;
        }
        viewModel.setActive(true);
        if (viewModel.getCanOverflow() == null || Intrinsics.areEqual((Object) viewModel.getCanOverflow(), (Object) true)) {
            this.seeMoreViewContent.setOnClickListener(this.clickListener);
            attachTextLayoutListener();
            forceTriggerGlobalLayoutChange(51L, 55L);
        } else {
            configureInvisible();
        }
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new AnonymousClass1(viewModel, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$bindAndConfigure$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$bindAndConfigure$1", f = "ExpandableNoteArrowView.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, nl = {81}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NoteViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NoteViewModel noteViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$viewModel = noteViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$viewModel, continuation);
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
                if (DelayKt.delay(1L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$viewModel.setActive(true);
            return Unit.INSTANCE;
        }
    }

    private final Boolean configureData() {
        NoteViewModel noteViewModel = this.noteModel;
        TextView textView = this.noteTextView;
        if (noteViewModel == null || textView == null) {
            return null;
        }
        Boolean boolIsEllipsized = ViewExtensionsKt.isEllipsized(textView);
        if (Intrinsics.areEqual((Object) boolIsEllipsized, (Object) true) && !Intrinsics.areEqual((Object) noteViewModel.getCanOverflow(), (Object) true)) {
            noteViewModel.setCanOverflow(true);
            return boolIsEllipsized;
        }
        if (Intrinsics.areEqual((Object) boolIsEllipsized, (Object) false) && noteViewModel.getCanOverflow() == null) {
            noteViewModel.setCanOverflow(false);
        }
        return boolIsEllipsized;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureView() {
        NoteViewModel noteViewModel = this.noteModel;
        if (noteViewModel == null || !noteViewModel.getIsActive()) {
            return;
        }
        Boolean boolConfigureData = configureData();
        if ((Intrinsics.areEqual((Object) boolConfigureData, (Object) false) || boolConfigureData == null) && Intrinsics.areEqual((Object) noteViewModel.getCanOverflow(), (Object) false)) {
            configureInvisible();
        } else if (boolConfigureData == null || noteViewModel.getCanOverflow() == null) {
            forceTriggerGlobalLayoutChange(83L, 88L);
        } else {
            configureVisible();
        }
    }

    private final void configureInvisible() {
        if (getVisibility() != 8) {
            setVisibility(8);
        }
        if (this.seeMoreViewContent.hasOnClickListeners()) {
            this.seeMoreViewContent.setOnClickListener(null);
        }
    }

    private final void configureVisible() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        if (this.seeMoreViewContent.hasOnClickListeners()) {
            return;
        }
        this.seeMoreViewContent.setOnClickListener(this.clickListener);
    }

    static final void textViewLayoutListener$lambda$0(ExpandableNoteArrowView expandableNoteArrowView) {
        NoteViewModel noteViewModel = expandableNoteArrowView.noteModel;
        if (noteViewModel != null) {
            Intrinsics.checkNotNull(noteViewModel);
            if (noteViewModel.getIsActive()) {
                expandableNoteArrowView.configureData();
                expandableNoteArrowView.configureView();
            }
        }
    }

    private final void attachTextLayoutListener() {
        TextView textView = this.noteTextView;
        if (textView == null || this.globalLayoutListenerAttached) {
            return;
        }
        this.globalLayoutListenerAttached = true;
        textView.getViewTreeObserver().addOnGlobalLayoutListener(this.textViewLayoutListener);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$forceTriggerGlobalLayoutChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C11651 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        C11651(Object obj) {
            super(1, obj, ExpandableNoteArrowView.class, "configureTextViewLater", "configureTextViewLater(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            ((ExpandableNoteArrowView) this.receiver).configureTextViewLater(j);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$forceTriggerGlobalLayoutChange$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, ExpandableNoteArrowView.class, "configureTextViewLater", "configureTextViewLater(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            ((ExpandableNoteArrowView) this.receiver).configureTextViewLater(j);
        }
    }

    private final void forceTriggerGlobalLayoutChange(long delay1, long delay2) {
        triggerGlobalLayoutByMaxLines(new C11651(this), delay1);
        triggerGlobalLayoutParentVisibility(new AnonymousClass2(this), delay2);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$configureTextViewLater$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$configureTextViewLater$1", f = "ExpandableNoteArrowView.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, nl = {150}, s = {}, v = 2)
    static final class C11641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ ExpandableNoteArrowView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11641(long j, ExpandableNoteArrowView expandableNoteArrowView, Continuation<? super C11641> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = expandableNoteArrowView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11641(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$delayMs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.configureView();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureTextViewLater(long delayMs) {
        NoteViewModel noteViewModel = this.noteModel;
        if (noteViewModel == null || !noteViewModel.getIsActive()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new C11641(delayMs, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$triggerGlobalLayoutByMaxLines$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$triggerGlobalLayoutByMaxLines$1", f = "ExpandableNoteArrowView.kt", i = {1, 1}, l = {158, Token.COMMENT}, m = "invokeSuspend", n = {"noteTextView", "$i$a$-let-ExpandableNoteArrowView$triggerGlobalLayoutByMaxLines$1$1"}, nl = {160, Token.METHOD}, s = {"L$1", "I$0"}, v = 2)
    static final class C11661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Long, Unit> $completion;
        final /* synthetic */ long $delayMs;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11661(Function1<? super Long, Unit> function1, long j, Continuation<? super C11661> continuation) {
            super(2, continuation);
            this.$completion = function1;
            this.$delayMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpandableNoteArrowView.this.new C11661(this.$completion, this.$delayMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TextView textView;
            Function1<Long, Unit> function1;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(5L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                textView = (TextView) this.L$1;
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            textView.setMaxLines(3);
            function1.invoke(Boxing.boxLong(j));
            return Unit.INSTANCE;
            TextView noteTextView = ExpandableNoteArrowView.this.getNoteTextView();
            if (noteTextView != null) {
                ExpandableNoteArrowView expandableNoteArrowView = ExpandableNoteArrowView.this;
                Function1<Long, Unit> function2 = this.$completion;
                long j2 = this.$delayMs;
                NoteViewModel noteViewModel = expandableNoteArrowView.noteModel;
                if (noteViewModel != null && noteViewModel.getIsActive()) {
                    noteTextView.setMaxLines(Integer.MAX_VALUE);
                    this.L$0 = function2;
                    this.L$1 = noteTextView;
                    this.J$0 = j2;
                    this.I$0 = 0;
                    this.label = 2;
                    if (DelayKt.delay(1L, this) != coroutine_suspended) {
                        textView = noteTextView;
                        function1 = function2;
                        j = j2;
                        textView.setMaxLines(3);
                        function1.invoke(Boxing.boxLong(j));
                    }
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerGlobalLayoutByMaxLines(Function1<? super Long, Unit> completion, long delayMs) {
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new C11661(completion, delayMs, null), 3, null);
    }

    public final boolean getParentVisibilityToggling() {
        return this.parentVisibilityToggling;
    }

    public final void setParentVisibilityToggling(boolean z) {
        this.parentVisibilityToggling = z;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$triggerGlobalLayoutParentVisibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpandableNoteArrowView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView$triggerGlobalLayoutParentVisibility$1", f = "ExpandableNoteArrowView.kt", i = {1, 1}, l = {178, 186}, m = "invokeSuspend", n = {"parentView", "$i$a$-let-ExpandableNoteArrowView$triggerGlobalLayoutParentVisibility$1$1"}, nl = {external.sdk.pendo.io.mozilla.javascript.Context.VERSION_1_8, 188}, s = {"L$2", "I$0"}, v = 2)
    static final class C11671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Long, Unit> $completion;
        final /* synthetic */ long $delay;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11671(Function1<? super Long, Unit> function1, long j, Continuation<? super C11671> continuation) {
            super(2, continuation);
            this.$completion = function1;
            this.$delay = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpandableNoteArrowView.this.new C11671(this.$completion, this.$delay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ConstraintLayout constraintLayout;
            ConstraintLayout constraintLayout2;
            ExpandableNoteArrowView expandableNoteArrowView;
            Function1<Long, Unit> function1;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(7L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                constraintLayout2 = (ConstraintLayout) this.L$2;
                function1 = (Function1) this.L$1;
                expandableNoteArrowView = (ExpandableNoteArrowView) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            expandableNoteArrowView.setParentVisibilityToggling(false);
            constraintLayout2.setVisibility(0);
            function1.invoke(Boxing.boxLong(j));
            return Unit.INSTANCE;
            NoteViewModel noteViewModel = ExpandableNoteArrowView.this.noteModel;
            if (noteViewModel != null && noteViewModel.getIsActive() && (constraintLayout = (ConstraintLayout) ExpandableNoteArrowView.this.getParent()) != null) {
                ExpandableNoteArrowView expandableNoteArrowView2 = ExpandableNoteArrowView.this;
                Function1<Long, Unit> function2 = this.$completion;
                long j2 = this.$delay;
                expandableNoteArrowView2.setParentVisibilityToggling(true);
                constraintLayout.setVisibility(4);
                this.L$0 = expandableNoteArrowView2;
                this.L$1 = function2;
                this.L$2 = constraintLayout;
                this.J$0 = j2;
                this.I$0 = 0;
                this.label = 2;
                if (DelayKt.delay(1L, this) != coroutine_suspended) {
                    constraintLayout2 = constraintLayout;
                    expandableNoteArrowView = expandableNoteArrowView2;
                    function1 = function2;
                    j = j2;
                    expandableNoteArrowView.setParentVisibilityToggling(false);
                    constraintLayout2.setVisibility(0);
                    function1.invoke(Boxing.boxLong(j));
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerGlobalLayoutParentVisibility(Function1<? super Long, Unit> completion, long delay) {
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new C11671(completion, delay, null), 3, null);
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getDisposed() {
        return this.disposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        unbindView();
    }

    private final void clearForRebinding() {
        this.noteModel = null;
        this.seeMoreViewContent.setOnClickListener(null);
    }

    public final void unbindView() {
        clearForRebinding();
        clearTextLayoutListener();
        this.actionDelegate = null;
        this.noteTextView = null;
    }

    private final void clearTextLayoutListener() {
        TextView textView = this.noteTextView;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.textViewLayoutListener;
        if (textView == null || onGlobalLayoutListener == null) {
            return;
        }
        this.globalLayoutListenerAttached = false;
        ViewTreeObserver viewTreeObserver = textView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }
}
