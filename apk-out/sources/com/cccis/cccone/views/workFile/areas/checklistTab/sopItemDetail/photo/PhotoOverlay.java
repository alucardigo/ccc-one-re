package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photo;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.async.AsyncProvider;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.Overlay;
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

/* JADX INFO: compiled from: PhotoOverlay.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/photo/PhotoOverlay;", "Lcom/cccis/framework/ui/android/Overlay;", "ctx", "Landroid/content/Context;", "bitmapProvider", "Lcom/cccis/framework/core/common/async/AsyncProvider;", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/common/async/AsyncProvider;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoOverlay extends Overlay {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoOverlay(Context ctx, AsyncProvider<Bitmap> bitmapProvider) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bitmapProvider, "bitmapProvider");
        PhotoView photoView = new PhotoView(ctx);
        setContentView(photoView);
        setTapToDismiss(true);
        setShouldHideActionBar(false);
        setFullScreen(false);
        setEntranceAnimation(R.anim.slide_in_bottom);
        setExitAnimation(R.anim.slide_out_bottom);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(bitmapProvider, this, photoView, null), 3, null);
        photoView.getImageView().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photo.PhotoOverlay$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.dismiss();
            }
        });
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photo.PhotoOverlay$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoOverlay.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photo.PhotoOverlay$1", f = "PhotoOverlay.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, nl = {38}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AsyncProvider<Bitmap> $bitmapProvider;
        final /* synthetic */ PhotoView $photoView;
        int label;
        final /* synthetic */ PhotoOverlay this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AsyncProvider<Bitmap> asyncProvider, PhotoOverlay photoOverlay, PhotoView photoView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bitmapProvider = asyncProvider;
            this.this$0 = photoOverlay;
            this.$photoView = photoView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bitmapProvider, this.this$0, this.$photoView, continuation);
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
                    this.label = 1;
                    obj = this.$bitmapProvider.getAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$photoView.getImageView().setImageBitmap((Bitmap) obj);
            } catch (Exception e) {
                Tracer.traceError(e, "image download failed", new Object[0]);
                this.this$0.dismiss();
            }
            return Unit.INSTANCE;
        }
    }
}
