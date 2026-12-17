package com.cccis.framework.core.common.logs;

import android.content.Context;
import android.widget.Toast;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import androidx.webkit.Profile;
import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForApplication;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import timber.log.Timber;

/* JADX INFO: compiled from: TraceWatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0016J5\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\n2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010%J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nH&J\u0018\u0010(\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nH&J-\u0010\u001e\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\n2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010)J,\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J/\u0010-\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\n2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010)J/\u0010.\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\n2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010)J/\u0010/\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\n2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010)J/\u00100\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\n2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010)R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00061"}, d2 = {"Lcom/cccis/framework/core/common/logs/TraceWatcher;", "Ltimber/log/Timber$Tree;", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "currentCategory", "", "getCurrentCategory", "()Ljava/lang/String;", "setCurrentCategory", "(Ljava/lang/String;)V", FirebaseAnalytics.Param.ITEMS, "Landroidx/databinding/ObservableArrayList;", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "getItems", "()Landroidx/databinding/ObservableArrayList;", "errorCount", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "getErrorCount", "()Landroidx/lifecycle/MutableLiveData;", "addItem", "", "item", "clearAll", "e", "t", "", "message", "args", "", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "onUnexpectedError", "", "onExpectedError", "(Ljava/lang/String;[Ljava/lang/Object;)V", "log", "priority", "tag", "w", "v", "d", "i", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TraceWatcher extends Timber.Tree implements ITraceWatcher {
    private final Context context;
    private String currentCategory;
    private final MutableLiveData<Integer> errorCount;
    private final ObservableArrayList<ITraceLogItem> items;

    @Override // timber.log.Timber.Tree
    protected void log(int priority, String tag, String message, Throwable t) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public abstract void onExpectedError(Throwable t, String message);

    public abstract boolean onUnexpectedError(Throwable t, String message);

    public TraceWatcher(@ForApplication Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.currentCategory = Profile.DEFAULT_PROFILE_NAME;
        this.items = new ObservableArrayList<>();
        this.errorCount = new MutableLiveData<>(0);
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public /* bridge */ String getFormattedMessage(String str, Object... objArr) {
        return super.getFormattedMessage(str, objArr);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public String getCurrentCategory() {
        return this.currentCategory;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public void setCurrentCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentCategory = str;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public ObservableArrayList<ITraceLogItem> getItems() {
        return this.items;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public MutableLiveData<Integer> getErrorCount() {
        return this.errorCount;
    }

    private final void addItem(ITraceLogItem item) {
        getItems().add(item);
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public void clearAll() {
        getItems().clear();
    }

    @Override // timber.log.Timber.Tree
    public void e(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        ITraceLogItem iTraceLogItemCreateTraceLogItem = createTraceLogItem(new Date(), t.getLocalizedMessage() + "\n" + getFormattedMessage(message, Arrays.copyOf(args, args.length)), getCurrentCategory(), EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, t);
        addItem(iTraceLogItemCreateTraceLogItem);
        if (!iTraceLogItemCreateTraceLogItem.isExpectedError()) {
            if (onUnexpectedError(t, message)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(message, null), 3, null);
            return;
        }
        onExpectedError(t, message);
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.common.logs.TraceWatcher$e$1, reason: invalid class name */
    /* JADX INFO: compiled from: TraceWatcher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.core.common.logs.TraceWatcher$e$1", f = "TraceWatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TraceWatcher.this.new AnonymousClass1(this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Integer value = TraceWatcher.this.getErrorCount().getValue();
            TraceWatcher.this.getErrorCount().setValue(Boxing.boxInt((value != null ? value.intValue() : 0) + 1));
            Toast.makeText(TraceWatcher.this.getContext(), "An unexpected error was encountered.  " + this.$message, 1).show();
            return Unit.INSTANCE;
        }
    }

    @Override // timber.log.Timber.Tree
    public void e(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        e(new Throwable(message), message, args);
    }

    @Override // timber.log.Timber.Tree
    public void w(String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (message != null) {
            addItem(ITraceWatcher.createTraceLogItem$default(this, new Date(), getFormattedMessage(message, Arrays.copyOf(args, args.length)), getCurrentCategory(), "Warning", null, 16, null));
        }
        super.w(message, Arrays.copyOf(args, args.length));
    }

    @Override // timber.log.Timber.Tree
    public void v(String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (message != null) {
            addItem(ITraceWatcher.createTraceLogItem$default(this, new Date(), getFormattedMessage(message, Arrays.copyOf(args, args.length)), getCurrentCategory(), "Verbose", null, 16, null));
        }
        super.v(message, Arrays.copyOf(args, args.length));
    }

    @Override // timber.log.Timber.Tree
    public void d(String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (message != null) {
            addItem(ITraceWatcher.createTraceLogItem$default(this, new Date(), getFormattedMessage(message, Arrays.copyOf(args, args.length)), getCurrentCategory(), "Debug", null, 16, null));
        }
        super.d(message, Arrays.copyOf(args, args.length));
    }

    @Override // timber.log.Timber.Tree
    public void i(String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (message != null) {
            addItem(ITraceWatcher.createTraceLogItem$default(this, new Date(), getFormattedMessage(message, Arrays.copyOf(args, args.length)), getCurrentCategory(), "Info", null, 16, null));
        }
        super.i(message, Arrays.copyOf(args, args.length));
    }
}
