package com.cccis.cccone.views.home.viewModels;

import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.app.ui.IRefreshableContentLayout;
import com.cccis.cccone.views.home.appointments.AppointmentsViewModel;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.ui.ViewModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TileLayoutViewModelBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u001e2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u001eB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0004J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u000e\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0017J!\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\rH\u0014R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/home/viewModels/TileLayoutViewModelBase;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "", "Lcom/cccis/cccone/views/home/viewModels/ITileLayoutViewModel;", "Lcom/cccis/cccone/app/ui/IRefreshableContentLayout;", "<init>", "()V", "lastRefreshAttemptDateTime", "Ljava/util/Date;", "_tiles", "", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "removeAllTiles", "", "getTiles", "setTiles", "tiles", "isReauthed", "", "()Z", "setReauthed", "(Z)V", "refreshContentAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTile", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "onDispose", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TileLayoutViewModelBase extends ViewModel<Object> implements ITileLayoutViewModel, IRefreshableContentLayout {
    private static final int MINIMUM_TIME_BETWEEEN_REFRESH_ATTEMPTS_SECONDS = 5;
    private List<TileViewModel> _tiles = new ArrayList();
    private volatile boolean isReauthed;
    private Date lastRefreshAttemptDateTime;
    public static final int $stable = 8;

    @Override // com.cccis.cccone.app.ui.IRefreshableContentLayout
    public Object refreshContentAsync(Continuation<? super Unit> continuation) {
        return refreshContentAsync$suspendImpl(this, continuation);
    }

    protected final void removeAllTiles() {
        this._tiles.clear();
    }

    @Override // com.cccis.cccone.views.home.viewModels.ITileLayoutViewModel
    public List<TileViewModel> getTiles() {
        return this._tiles;
    }

    @Override // com.cccis.cccone.views.home.viewModels.ITileLayoutViewModel
    public void setTiles(List<TileViewModel> tiles) {
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        this._tiles.addAll(tiles);
    }

    /* JADX INFO: renamed from: isReauthed, reason: from getter */
    public final boolean getIsReauthed() {
        return this.isReauthed;
    }

    public final void setReauthed(boolean z) {
        this.isReauthed = z;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.viewModels.TileLayoutViewModelBase$refreshContentAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: TileLayoutViewModelBase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.viewModels.TileLayoutViewModelBase$refreshContentAsync$2", f = "TileLayoutViewModelBase.kt", i = {0, 0}, l = {68}, m = "invokeSuspend", n = {"now", "tasks"}, nl = {69}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TileLayoutViewModelBase.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Date date = new Date();
                if (TileLayoutViewModelBase.this.lastRefreshAttemptDateTime != null && !TileLayoutViewModelBase.this.getIsReauthed()) {
                    long time = date.getTime();
                    Date date2 = TileLayoutViewModelBase.this.lastRefreshAttemptDateTime;
                    Intrinsics.checkNotNull(date2);
                    if ((time - date2.getTime()) / 1000 < 5) {
                        Tracer.traceDebug("refreshContentAsync is ignoring request, hasn't been 5 seconds between last refresh attempt", new Object[0]);
                        return Unit.INSTANCE;
                    }
                }
                ArrayList arrayList = new ArrayList();
                List<TileViewModel> tiles = TileLayoutViewModelBase.this.getTiles();
                ArrayList<IDisposable> arrayList2 = new ArrayList();
                for (Object obj2 : tiles) {
                    if (((TileViewModel) obj2) instanceof IRefreshableContent) {
                        arrayList2.add(obj2);
                    }
                }
                TileLayoutViewModelBase tileLayoutViewModelBase = TileLayoutViewModelBase.this;
                for (IDisposable iDisposable : arrayList2) {
                    Intrinsics.checkNotNull(iDisposable, "null cannot be cast to non-null type com.cccis.cccone.app.ui.IRefreshableContent<*>");
                    Deferred refreshTaskAsync = ((IRefreshableContent) iDisposable).getRefreshTaskAsync();
                    if (refreshTaskAsync != null) {
                        if (tileLayoutViewModelBase.getIsReauthed()) {
                            if (!(iDisposable instanceof AppointmentsViewModel)) {
                                arrayList.add(refreshTaskAsync);
                            }
                        } else {
                            Boxing.boxBoolean(arrayList.add(refreshTaskAsync));
                        }
                    }
                }
                TileLayoutViewModelBase.this.lastRefreshAttemptDateTime = date;
                Tracer.traceDebug("refreshing content async...", new Object[0]);
                this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.label = 1;
                if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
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

    static /* synthetic */ Object refreshContentAsync$suspendImpl(TileLayoutViewModelBase tileLayoutViewModelBase, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), tileLayoutViewModelBase.new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.home.viewModels.ITileLayoutViewModel
    public <T> T getTile(final Class<?> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        T t = (T) CollectionUtil.single(getTiles(), new Predicate() { // from class: com.cccis.cccone.views.home.viewModels.TileLayoutViewModelBase$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return TileLayoutViewModelBase.getTile$lambda$0(type, (TileViewModel) obj);
            }
        });
        if (t == null) {
            return null;
        }
        return t;
    }

    static final boolean getTile$lambda$0(Class cls, TileViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item.getClass(), cls);
    }

    @Override // com.cccis.framework.core.android.objectModel.BaseModel
    protected void onDispose() {
        Iterator<TileViewModel> it = getTiles().iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        getTiles().clear();
        super.onDispose();
    }
}
