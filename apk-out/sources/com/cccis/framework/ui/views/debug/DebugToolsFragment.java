package com.cccis.framework.ui.views.debug;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.core.app.ActivityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.databinding.DebugToolsViewBinding;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: DebugToolsFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J-\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00072\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010\u001bJ$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0006\u0010)\u001a\u00020\u0011J\u0006\u0010*\u001a\u00020\u0011J\u0010\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020\u0011H\u0002J\b\u00101\u001a\u00020\u0011H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/cccis/framework/ui/views/debug/DebugToolsFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/cccis/framework/ui/views/debug/IHeapDumpItemHandler;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "WRITE_FILE_PERMISSION_REQUEST_CODE", "", "viewModel", "Lcom/cccis/framework/ui/views/debug/DebugToolsViewModel;", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "onAttach", "", "context", "Landroid/content/Context;", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "_binding", "Lcom/cccis/framework/ui/databinding/DebugToolsViewBinding;", "binding", "getBinding", "()Lcom/cccis/framework/ui/databinding/DebugToolsViewBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDumpHeapClicked", "onClearAllClicked", "onLocateHeapDump", "item", "Lcom/cccis/framework/ui/views/debug/HeapDumpItem;", "hasPermission", "", "requestPermission", "onDestroyView", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DebugToolsFragment extends DialogFragment implements IHeapDumpItemHandler, CoroutineScope {
    private DebugToolsViewBinding _binding;
    private DebugToolsViewModel viewModel;
    private final int WRITE_FILE_PERMISSION_REQUEST_CODE = 1;
    private final CompletableJob job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getMain());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        requestPermission();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == this.WRITE_FILE_PERMISSION_REQUEST_CODE) {
            if (grantResults.length == 0) {
                return;
            }
            DebugToolsViewModel debugToolsViewModel = null;
            if (grantResults[0] == 0) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12701(null), 3, null);
                return;
            }
            DebugToolsViewModel debugToolsViewModel2 = this.viewModel;
            if (debugToolsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                debugToolsViewModel = debugToolsViewModel2;
            }
            debugToolsViewModel.getMessageText().set("You must grant file permissions to read/write heap dumps");
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsFragment$onRequestPermissionsResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsFragment$onRequestPermissionsResult$1", f = "DebugToolsFragment.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, nl = {49}, s = {}, v = 2)
    static final class C12701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12701(Continuation<? super C12701> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsFragment.this.new C12701(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DebugToolsViewModel debugToolsViewModel = DebugToolsFragment.this.viewModel;
                if (debugToolsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    debugToolsViewModel = null;
                }
                this.label = 1;
                if (debugToolsViewModel.loadAll(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final DebugToolsViewBinding getBinding() {
        DebugToolsViewBinding debugToolsViewBinding = this._binding;
        Intrinsics.checkNotNull(debugToolsViewBinding);
        return debugToolsViewBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setStyle(1, 0);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.viewModel = new DebugToolsViewModel(contextRequireContext);
        this._binding = (DebugToolsViewBinding) DataBindingUtil.inflate(LayoutInflater.from(getActivity()), R.layout.debug_tools_view, container, false);
        getBinding().setFragment(this);
        getBinding().listView.setAdapter((ListAdapter) new HeapDumpListAdapter(new ArrayList(), this));
        DebugToolsViewBinding binding = getBinding();
        DebugToolsViewModel debugToolsViewModel = this.viewModel;
        if (debugToolsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            debugToolsViewModel = null;
        }
        binding.setModel(debugToolsViewModel);
        if (hasPermission()) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12671(null), 3, null);
        } else {
            requestPermission();
        }
        View root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsFragment$onCreateView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsFragment$onCreateView$1", f = "DebugToolsFragment.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C12671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12671(Continuation<? super C12671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsFragment.this.new C12671(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DebugToolsViewModel debugToolsViewModel = DebugToolsFragment.this.viewModel;
                if (debugToolsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    debugToolsViewModel = null;
                }
                this.label = 1;
                if (debugToolsViewModel.loadAll(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void onDumpHeapClicked() {
        DebugToolsViewModel debugToolsViewModel = null;
        if (!hasPermission()) {
            DebugToolsViewModel debugToolsViewModel2 = this.viewModel;
            if (debugToolsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                debugToolsViewModel = debugToolsViewModel2;
            }
            debugToolsViewModel.getMessageText().set("You don't have permission to write files.");
            requestPermission();
            return;
        }
        Tracer.traceInfo("Dumping heap...", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12681(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsFragment$onDumpHeapClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsFragment$onDumpHeapClicked$1", f = "DebugToolsFragment.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, nl = {92}, s = {}, v = 2)
    static final class C12681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12681(Continuation<? super C12681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsFragment.this.new C12681(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DebugToolsViewModel debugToolsViewModel = DebugToolsFragment.this.viewModel;
                    if (debugToolsViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        debugToolsViewModel = null;
                    }
                    this.label = 1;
                    if (debugToolsViewModel.dumpHeapAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed dumping heap", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    public final void onClearAllClicked() {
        Tracer.traceInfo("Clearing heap dumps...", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsFragment$onClearAllClicked$1, reason: invalid class name */
    /* JADX INFO: compiled from: DebugToolsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsFragment$onClearAllClicked$1", f = "DebugToolsFragment.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, nl = {104}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DebugToolsViewModel debugToolsViewModel = DebugToolsFragment.this.viewModel;
                    if (debugToolsViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        debugToolsViewModel = null;
                    }
                    this.label = 1;
                    if (debugToolsViewModel.clearAll(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed clearing heap dumps", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsFragment$onLocateHeapDump$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsFragment$onLocateHeapDump$1", f = "DebugToolsFragment.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, nl = {113}, s = {}, v = 2)
    static final class C12691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HeapDumpItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12691(HeapDumpItem heapDumpItem, Continuation<? super C12691> continuation) {
            super(2, continuation);
            this.$item = heapDumpItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsFragment.this.new C12691(this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            DebugToolsViewModel debugToolsViewModel = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DebugToolsViewModel debugToolsViewModel2 = DebugToolsFragment.this.viewModel;
                if (debugToolsViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    debugToolsViewModel2 = null;
                }
                this.label = 1;
                obj = debugToolsViewModel2.getItemLocation(this.$item, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            File file = (File) obj;
            String str = file.getParent() + "/" + file.getName();
            DebugToolsViewModel debugToolsViewModel3 = DebugToolsFragment.this.viewModel;
            if (debugToolsViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                debugToolsViewModel = debugToolsViewModel3;
            }
            debugToolsViewModel.getMessageText().set("Item is located at " + str);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.ui.views.debug.IHeapDumpItemHandler
    public void onLocateHeapDump(HeapDumpItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12691(item, null), 3, null);
    }

    private final boolean hasPermission() {
        return ActivityCompat.checkSelfPermission(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    private final void requestPermission() {
        ActivityCompat.requestPermissions(requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, this.WRITE_FILE_PERMISSION_REQUEST_CODE);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
