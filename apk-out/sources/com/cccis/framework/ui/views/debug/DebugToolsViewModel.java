package com.cccis.framework.ui.views.debug;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.os.Debug;
import android.os.Environment;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.system.Guid;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DebugToolsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010 \u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\r\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/cccis/framework/ui/views/debug/DebugToolsViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "heapDumpItems", "Landroidx/databinding/ObservableArrayList;", "Lcom/cccis/framework/ui/views/debug/HeapDumpItem;", "getHeapDumpItems", "()Landroidx/databinding/ObservableArrayList;", "messageText", "Landroidx/databinding/ObservableField;", "", "kotlin.jvm.PlatformType", "getMessageText", "()Landroidx/databinding/ObservableField;", "dumpsExist", "Landroidx/databinding/ObservableBoolean;", "getDumpsExist", "()Landroidx/databinding/ObservableBoolean;", "rootDir", "Ljava/io/File;", "buildDumpFolder", "getBuildDumpFolder", "()Ljava/lang/String;", "clearAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAll", "dumpHeapAsync", "getItemLocation", "item", "(Lcom/cccis/framework/ui/views/debug/HeapDumpItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DebugToolsViewModel extends ViewModel {
    private final Context context;
    private final ObservableBoolean dumpsExist;
    private final ObservableArrayList<HeapDumpItem> heapDumpItems;
    private final ObservableField<String> messageText;
    private final File rootDir;

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsViewModel$dumpHeapAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: DebugToolsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsViewModel", f = "DebugToolsViewModel.kt", i = {0, 0, 0}, l = {73}, m = "dumpHeapAsync", n = {"directory", "file", "path"}, nl = {77}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugToolsViewModel.this.dumpHeapAsync(this);
        }
    }

    public DebugToolsViewModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.heapDumpItems = new ObservableArrayList<>();
        this.messageText = new ObservableField<>("");
        this.dumpsExist = new ObservableBoolean(false);
        this.rootDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
    }

    public final Context getContext() {
        return this.context;
    }

    public final ObservableArrayList<HeapDumpItem> getHeapDumpItems() {
        return this.heapDumpItems;
    }

    public final ObservableField<String> getMessageText() {
        return this.messageText;
    }

    public final ObservableBoolean getDumpsExist() {
        return this.dumpsExist;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBuildDumpFolder() {
        return "";
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsViewModel$clearAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: DebugToolsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsViewModel$clearAll$2", f = "DebugToolsViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {40}, m = "invokeSuspend", n = {"directory", "$this$forEach$iv", "element$iv", "file", "$i$f$forEach", "$i$a$-forEach-DebugToolsViewModel$clearAll$2$1"}, nl = {41}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$3"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x006c  */
        /* JADX WARN: Code duplicated, block: B:17:0x00b1 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00af -> B:18:0x00b2). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 219
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.framework.ui.views.debug.DebugToolsViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object clearAll(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsViewModel$loadAll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsViewModel$loadAll$2", f = "DebugToolsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12732(Continuation<? super C12732> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsViewModel.this.new C12732(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12732) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            File file = new File(DebugToolsViewModel.this.rootDir, DebugToolsViewModel.this.getBuildDumpFolder());
            if (!file.exists()) {
                file.mkdirs();
            }
            DebugToolsViewModel.this.getHeapDumpItems().clear();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        arrayList.add(file2);
                    }
                }
                ArrayList<File> arrayList2 = arrayList;
                DebugToolsViewModel debugToolsViewModel = DebugToolsViewModel.this;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                int i = 0;
                for (File file3 : arrayList2) {
                    i++;
                    int iRoundToInt = MathKt.roundToInt(file3.length() / 1000000.0d);
                    ObservableArrayList<HeapDumpItem> heapDumpItems = debugToolsViewModel.getHeapDumpItems();
                    String name = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    arrayList3.add(Boxing.boxBoolean(heapDumpItems.add(new HeapDumpItem(name, iRoundToInt + " mb", i))));
                }
            }
            DebugToolsViewModel.this.getDumpsExist().set(DebugToolsViewModel.this.getHeapDumpItems().size() > 0);
            return Unit.INSTANCE;
        }
    }

    public final Object loadAll(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C12732(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dumpHeapAsync(Continuation<? super Unit> continuation) throws CCCException {
        AnonymousClass1 anonymousClass1;
        File file;
        String str;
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
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            File file2 = new File(this.rootDir, getBuildDumpFolder());
            if (!file2.exists()) {
                file2.mkdirs();
            }
            file = new File(file2, "heap_dump_" + Guid.newGuid() + ".hprof");
            String absolutePath = file.getAbsolutePath();
            this.messageText.set("Dumping heap...Please wait");
            try {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C12712 c12712 = new C12712(absolutePath, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(file2);
                anonymousClass1.L$1 = file;
                anonymousClass1.L$2 = absolutePath;
                anonymousClass1.label = 1;
                if (BuildersKt.withContext(io2, c12712, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = absolutePath;
            } catch (IOException e) {
                e = e;
                str = absolutePath;
                String str2 = "Failed to save heap dump to " + str;
                this.messageText.set(str2);
                throw new CCCException(str2, e);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$2;
            file = (File) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (IOException e2) {
                e = e2;
                String str3 = "Failed to save heap dump to " + str;
                this.messageText.set(str3);
                throw new CCCException(str3, e);
            }
        }
        this.messageText.set("Successfully dumped heap.");
        int size = this.heapDumpItems.size() + 1;
        int iRoundToInt = MathKt.roundToInt(file.length() / 1000000.0d);
        ObservableArrayList<HeapDumpItem> observableArrayList = this.heapDumpItems;
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        observableArrayList.add(new HeapDumpItem(name, iRoundToInt + " mb", size));
        this.dumpsExist.set(true);
        MediaScannerConnection.scanFile(this.context, new String[]{file.getAbsolutePath()}, new String[]{".hprof"}, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsViewModel$dumpHeapAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsViewModel$dumpHeapAsync$2", f = "DebugToolsViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, nl = {75}, s = {}, v = 2)
    static final class C12712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12712(String str, Continuation<? super C12712> continuation) {
            super(2, continuation);
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12712(this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(250L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Debug.dumpHprofData(this.$path);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.debug.DebugToolsViewModel$getItemLocation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugToolsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.debug.DebugToolsViewModel$getItemLocation$2", f = "DebugToolsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ HeapDumpItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12722(HeapDumpItem heapDumpItem, Continuation<? super C12722> continuation) {
            super(2, continuation);
            this.$item = heapDumpItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugToolsViewModel.this.new C12722(this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((C12722) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            File file = new File(DebugToolsViewModel.this.rootDir, DebugToolsViewModel.this.getBuildDumpFolder());
            if (!file.exists()) {
                file.mkdirs();
            }
            return new File(file, this.$item.getLabel());
        }
    }

    public final Object getItemLocation(HeapDumpItem heapDumpItem, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12722(heapDumpItem, null), continuation);
    }
}
