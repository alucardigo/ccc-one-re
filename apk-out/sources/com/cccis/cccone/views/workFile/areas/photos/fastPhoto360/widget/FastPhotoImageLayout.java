package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.FastPhotoImageLayoutBinding;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.framework.core.android.tools.ViewExtensionsKt;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.AttachmentNotFoundException;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FastPhotoImageLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\"\u001a\u00020#J;\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&2+\b\u0002\u0010'\u001a%\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020#\u0018\u00010(j\u0004\u0018\u0001`-J\u0010\u0010.\u001a\u00020/2\u0006\u0010%\u001a\u00020&H\u0002J\b\u00100\u001a\u00020#H\u0002J@\u00101\u001a\u00020#2(\u00102\u001a$\b\u0001\u0012\u0004\u0012\u000204\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010605\u0012\u0006\u0012\u0004\u0018\u00010703j\u0002`82\u0006\u00109\u001a\u000204H\u0082@¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020#H\u0002J\u0012\u0010<\u001a\u00020#2\b\u0010=\u001a\u0004\u0018\u000106H\u0002J\u0012\u0010>\u001a\u00020#2\b\b\u0001\u0010?\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006@"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoImageLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/FastPhotoImageLayoutBinding;", "backgroundView", "Landroid/view/View;", "getBackgroundView", "()Landroid/view/View;", "errorImageView", "Landroid/widget/ImageView;", "getErrorImageView", "()Landroid/widget/ImageView;", "imageView", "getImageView", "infoStepView", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoImageInfoStep;", "getInfoStepView", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoImageInfoStep;", "titleLabel", "Landroid/widget/TextView;", "getTitleLabel", "()Landroid/widget/TextView;", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "clear", "", "render", "model", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;", "onError", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/app/callback/OnError;", "shouldInvalidateImage", "", "onRenderError", "loadImageAsync", "bitmapLoader", "Lkotlin/Function2;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "Lkotlin/coroutines/Continuation;", "Landroid/graphics/Bitmap;", "", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/BitmapLoader;", "item", "(Lkotlin/jvm/functions/Function2;Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearImage", "displayImage", "bitmap", "displayErrorImage", "imageTint", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoImageLayout extends ConstraintLayout {
    public static final int $stable = 8;
    private final FastPhotoImageLayoutBinding binding;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoImageLayout$loadImageAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: FastPhotoImageLayout.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoImageLayout", f = "FastPhotoImageLayout.kt", i = {0, 0}, l = {98}, m = "loadImageAsync", n = {"bitmapLoader", "item"}, nl = {99}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FastPhotoImageLayout.this.loadImageAsync(null, null, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastPhotoImageLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastPhotoImageLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastPhotoImageLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FastPhotoImageLayoutBinding fastPhotoImageLayoutBindingInflate = FastPhotoImageLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fastPhotoImageLayoutBindingInflate, "inflate(...)");
        this.binding = fastPhotoImageLayoutBindingInflate;
    }

    public /* synthetic */ FastPhotoImageLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final View getBackgroundView() {
        View backgroundView = this.binding.backgroundView;
        Intrinsics.checkNotNullExpressionValue(backgroundView, "backgroundView");
        return backgroundView;
    }

    public final ImageView getErrorImageView() {
        ImageView errorImageView = this.binding.errorImageView;
        Intrinsics.checkNotNullExpressionValue(errorImageView, "errorImageView");
        return errorImageView;
    }

    public final ImageView getImageView() {
        ImageView imageView = this.binding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        return imageView;
    }

    public final FastPhotoImageInfoStep getInfoStepView() {
        FastPhotoImageInfoStep infoStepView = this.binding.infoStepView;
        Intrinsics.checkNotNullExpressionValue(infoStepView, "infoStepView");
        return infoStepView;
    }

    public final TextView getTitleLabel() {
        TextView photoTitleLabel = this.binding.photoTitleLabel;
        Intrinsics.checkNotNullExpressionValue(photoTitleLabel, "photoTitleLabel");
        return photoTitleLabel;
    }

    public final ProgressBar getProgressBar() {
        ProgressBar progressBar = this.binding.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        return progressBar;
    }

    public final void clear() {
        ViewExtensionsKt.setViewsInvisible(getBackgroundView(), getInfoStepView(), getProgressBar(), getErrorImageView());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void render$default(FastPhotoImageLayout fastPhotoImageLayout, FastPhotoTransitionItemModel fastPhotoTransitionItemModel, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        fastPhotoImageLayout.render(fastPhotoTransitionItemModel, function1);
    }

    public final void render(FastPhotoTransitionItemModel model, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(model, "model");
        clear();
        if (shouldInvalidateImage(model)) {
            clearImage();
        }
        getTitleLabel().setText(model.getFastPhotoItem().getLabel());
        setVisibility(0);
        if (model.getShowInfoView()) {
            getImageView().setVisibility(4);
            getInfoStepView().setVisibility(0);
            getInfoStepView().render(model.getFastPhotoItem(), model.getIsTransitioningLeft());
            return;
        }
        if (model.getBitmap() != null) {
            displayImage(model.getBitmap());
            ImageView imageView = getImageView();
            WorkFileAttachment attachment = model.getFastPhotoItem().getAttachment();
            imageView.setTag(attachment != null ? attachment.guid : null);
            return;
        }
        if (model.getBitmapLoader() != null) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) context, null, null, new C11801(model, onError, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoImageLayout$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastPhotoImageLayout.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoImageLayout$render$1", f = "FastPhotoImageLayout.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {72}, s = {}, v = 2)
    static final class C11801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FastPhotoTransitionItemModel $model;
        final /* synthetic */ Function1<Throwable, Unit> $onError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11801(FastPhotoTransitionItemModel fastPhotoTransitionItemModel, Function1<? super Throwable, Unit> function1, Continuation<? super C11801> continuation) {
            super(2, continuation);
            this.$model = fastPhotoTransitionItemModel;
            this.$onError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoImageLayout.this.new C11801(this.$model, this.$onError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objLoadImageAsync = FastPhotoImageLayout.this.loadImageAsync(this.$model.getBitmapLoader(), this.$model.getFastPhotoItem(), this);
                    this = objLoadImageAsync;
                    if (objLoadImageAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (AttachmentNotFoundException e) {
                AttachmentNotFoundException attachmentNotFoundException = e;
                WorkFileAttachment attachment = this.$model.getFastPhotoItem().getAttachment();
                Tracer.traceError(attachmentNotFoundException, "Failed to download 360 Fast Photo image for guid: " + (attachment != null ? attachment.guid : null), new Object[0]);
                FastPhotoImageLayout.this.onRenderError();
            } catch (Exception e2) {
                FastPhotoImageLayout.this.onRenderError();
                Function1<Throwable, Unit> function1 = this.$onError;
                if (function1 != null) {
                    function1.invoke(e2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final boolean shouldInvalidateImage(FastPhotoTransitionItemModel model) {
        Object tag = getImageView().getTag();
        WorkFileAttachment attachment = model.getFastPhotoItem().getAttachment();
        return !Intrinsics.areEqual(tag, attachment != null ? attachment.guid : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRenderError() {
        displayErrorImage(getResources().getColor(R.color.error_red, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadImageAsync(Function2<? super FastPhotoCaptureItemModel, ? super Continuation<? super Bitmap>, ? extends Object> function2, FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (fastPhotoCaptureItemModel.getAttachment() != null) {
                Object tag = getImageView().getTag();
                WorkFileAttachment attachment = fastPhotoCaptureItemModel.getAttachment();
                if (!Intrinsics.areEqual(tag, attachment != null ? attachment.guid : null)) {
                    getImageView().setVisibility(4);
                    getProgressBar().setVisibility(0);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    FastPhotoImageLayout$loadImageAsync$bitmap$1 fastPhotoImageLayout$loadImageAsync$bitmap$1 = new FastPhotoImageLayout$loadImageAsync$bitmap$1(function2, fastPhotoCaptureItemModel, null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.L$1 = fastPhotoCaptureItemModel;
                    anonymousClass1.label = 1;
                    objWithContext = BuildersKt.withContext(io2, fastPhotoImageLayout$loadImageAsync$bitmap$1, anonymousClass1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                clearImage();
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fastPhotoCaptureItemModel = (FastPhotoCaptureItemModel) anonymousClass1.L$1;
        ResultKt.throwOnFailure(objWithContext);
        displayImage((Bitmap) objWithContext);
        ImageView imageView = getImageView();
        WorkFileAttachment attachment2 = fastPhotoCaptureItemModel.getAttachment();
        imageView.setTag(attachment2 != null ? attachment2.guid : null);
        return Unit.INSTANCE;
    }

    private final void clearImage() {
        getImageView().setImageBitmap(null);
        getImageView().setTag(null);
    }

    private final void displayImage(Bitmap bitmap) {
        getImageView().setVisibility(0);
        getImageView().setImageBitmap(bitmap);
        ViewExtensionsKt.setViewsInvisible(getProgressBar(), getInfoStepView());
    }

    private final void displayErrorImage(int imageTint) {
        getErrorImageView().setImageTintList(ColorStateList.valueOf(imageTint));
        ViewExtensionsKt.setViewsInvisible(getProgressBar(), getInfoStepView(), getImageView());
        getBackgroundView().setVisibility(0);
        getErrorImageView().setVisibility(0);
    }
}
