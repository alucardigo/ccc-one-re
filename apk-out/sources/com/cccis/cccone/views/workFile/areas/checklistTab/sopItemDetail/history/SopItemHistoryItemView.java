package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemHistoryItemBinding;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SopItemHistoryViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemHistoryItemBinding;", "primaryBgColor", "", "getPrimaryBgColor", "()I", "createdByTextView", "Landroid/widget/TextView;", "getCreatedByTextView", "()Landroid/widget/TextView;", "notesTextView", "getNotesTextView", "dateTextView", "getDateTextView", "statusIndicatorView", "Landroid/view/View;", "getStatusIndicatorView", "()Landroid/view/View;", "cloudImageView", "Lcom/cccis/framework/ui/CloudImageView;", "getCloudImageView", "()Lcom/cccis/framework/ui/CloudImageView;", "guid", "", "getGuid", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "bindData", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemModel;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemHistoryItemView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final WorkFileChecklistSopitemHistoryItemBinding binding;
    private String guid;
    private final int primaryBgColor;

    /* JADX INFO: compiled from: SopItemHistoryViews.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkFileSopItemStatusType.values().length];
            try {
                iArr[WorkFileSopItemStatusType.Negative.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkFileSopItemStatusType.Positive.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemHistoryItemView(Context ctx) {
        super(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkFileChecklistSopitemHistoryItemBinding workFileChecklistSopitemHistoryItemBindingInflate = WorkFileChecklistSopitemHistoryItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSopitemHistoryItemBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSopitemHistoryItemBindingInflate;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.primaryBgColor = companion.getOrResolve(context, R.color.primaryBg);
    }

    public final int getPrimaryBgColor() {
        return this.primaryBgColor;
    }

    private final TextView getCreatedByTextView() {
        TextView createdByTextView = this.binding.createdByTextView;
        Intrinsics.checkNotNullExpressionValue(createdByTextView, "createdByTextView");
        return createdByTextView;
    }

    private final TextView getNotesTextView() {
        TextView notesTextView = this.binding.notesTextView;
        Intrinsics.checkNotNullExpressionValue(notesTextView, "notesTextView");
        return notesTextView;
    }

    private final TextView getDateTextView() {
        TextView dateTextView = this.binding.dateTextView;
        Intrinsics.checkNotNullExpressionValue(dateTextView, "dateTextView");
        return dateTextView;
    }

    private final View getStatusIndicatorView() {
        View statusIndicatorView = this.binding.statusIndicatorView;
        Intrinsics.checkNotNullExpressionValue(statusIndicatorView, "statusIndicatorView");
        return statusIndicatorView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CloudImageView getCloudImageView() {
        CloudImageView cloudImageView = this.binding.cloudImageView;
        Intrinsics.checkNotNullExpressionValue(cloudImageView, "cloudImageView");
        return cloudImageView;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final void setGuid(String str) {
        this.guid = str;
    }

    public final void bindData(SopItemHistoryItemModel viewModel, BitmapProviderFactory bitmapProviderFactory) {
        int i;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        getCreatedByTextView().setText(viewModel.getCreatedByFullName());
        getNotesTextView().setText(viewModel.getNotes());
        getDateTextView().setText(viewModel.getCreatedDateText());
        WorkFileSopItemStatusType status = viewModel.getStatus();
        if (status == WorkFileSopItemStatusType.Unknown || status == WorkFileSopItemStatusType.NotTriggered) {
            getStatusIndicatorView().setVisibility(4);
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
            if (i2 == 1) {
                i = R.color.indicator_red;
            } else {
                i = i2 != 2 ? 0 : R.color.secondaryGreen;
            }
            getStatusIndicatorView().setVisibility(0);
            View statusIndicatorView = getStatusIndicatorView();
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            statusIndicatorView.setBackgroundColor(companion.getOrResolve(context, i));
        }
        String attachmentGuid = viewModel.getAttachmentGuid();
        this.guid = attachmentGuid;
        String str = attachmentGuid;
        if (str == null || str.length() == 0) {
            getCloudImageView().setBackgroundColor(this.primaryBgColor);
            getCloudImageView().resetImage();
            return;
        }
        getCloudImageView().setBackgroundColor(0);
        CloudImageView cloudImageView = getCloudImageView();
        String str2 = this.guid;
        Intrinsics.checkNotNull(str2);
        cloudImageView.setImageProvider(bitmapProviderFactory.create(str2, true));
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryItemView$bindData$1, reason: invalid class name */
    /* JADX INFO: compiled from: SopItemHistoryViews.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryItemView$bindData$1", f = "SopItemHistoryViews.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, nl = {109}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SopItemHistoryItemView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objBeginDownloadAsync = SopItemHistoryItemView.this.getCloudImageView().beginDownloadAsync(this);
                    this = objBeginDownloadAsync;
                    if (objBeginDownloadAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to download checklist history item photo by guid: " + SopItemHistoryItemView.this.getGuid(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }
}
