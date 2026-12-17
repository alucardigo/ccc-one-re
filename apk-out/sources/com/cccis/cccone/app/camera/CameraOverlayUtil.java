package com.cccis.cccone.app.camera;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import com.cccis.cccone.views.parts.invoicing.invoiceCapture.PaperOverlayViewKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CameraOverlayUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/app/camera/CameraOverlayUtil;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraOverlayUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CameraOverlayUtil.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/app/camera/CameraOverlayUtil$Companion;", "", "<init>", "()V", "setOverlay", "", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "overlayType", "Lcom/cccis/cccone/app/camera/CameraOverlayType;", "delegate", "Lcom/cccis/cccone/app/camera/IRfCameraControlsDelegate;", "ensurePortrait", "Lcom/cccis/cccone/app/camera/PortraitBitmapResult;", "bitmap", "Landroid/graphics/Bitmap;", "findCropData", "Lcom/cccis/cccone/app/camera/CropData;", "originalBitmap", "overlayBounds", "Lcom/cccis/cccone/app/camera/CameraOverlayBounds;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: CameraOverlayUtil.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CameraOverlayType.values().length];
                try {
                    iArr[CameraOverlayType.Paper.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CameraOverlayType.None.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setOverlay(ComposeView composeView, final CameraOverlayType overlayType, final IRfCameraControlsDelegate delegate) {
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            Intrinsics.checkNotNullParameter(overlayType, "overlayType");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1481381912, true, new Function2() { // from class: com.cccis.cccone.app.camera.CameraOverlayUtil$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CameraOverlayUtil.Companion.setOverlay$lambda$0(overlayType, delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
            if (overlayType == CameraOverlayType.None) {
                composeView.setVisibility(8);
            }
        }

        static final Unit setOverlay$lambda$0(CameraOverlayType cameraOverlayType, final IRfCameraControlsDelegate iRfCameraControlsDelegate, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C:CameraOverlayUtil.kt#k2hmi7");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1481381912, i, -1, "com.cccis.cccone.app.camera.CameraOverlayUtil.Companion.setOverlay.<anonymous> (CameraOverlayUtil.kt:44)");
                }
                int i2 = WhenMappings.$EnumSwitchMapping$0[cameraOverlayType.ordinal()];
                if (i2 == 1) {
                    composer.startReplaceGroup(1059668823);
                    ComposerKt.sourceInformation(composer, "48@1240L99,46@1106L259");
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 1973850427, "CC(remember):CameraOverlayUtil.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(iRfCameraControlsDelegate);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.camera.CameraOverlayUtil$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraOverlayUtil.Companion.setOverlay$lambda$0$0$0(iRfCameraControlsDelegate, (CameraOverlayBounds) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    PaperOverlayViewKt.PaperOverlayView(modifierFillMaxSize$default, (Function1) objRememberedValue, composer, 6, 0);
                    composer.endReplaceGroup();
                } else {
                    if (i2 != 2) {
                        composer.startReplaceGroup(1973843475);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1060011528);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setOverlay$lambda$0$0$0(IRfCameraControlsDelegate iRfCameraControlsDelegate, CameraOverlayBounds it) {
            Intrinsics.checkNotNullParameter(it, "it");
            iRfCameraControlsDelegate.onOverlayBoundsChanged(it);
            return Unit.INSTANCE;
        }

        public final PortraitBitmapResult ensurePortrait(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (bitmap.getWidth() > bitmap.getHeight()) {
                Matrix matrix = new Matrix();
                matrix.postRotate(90.0f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                return new PortraitBitmapResult(bitmapCreateBitmap, true);
            }
            return new PortraitBitmapResult(bitmap, false);
        }

        public final CropData findCropData(Bitmap originalBitmap, CameraOverlayBounds overlayBounds) {
            Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
            Intrinsics.checkNotNullParameter(overlayBounds, "overlayBounds");
            float width = originalBitmap.getWidth();
            float height = originalBitmap.getHeight();
            float width2 = overlayBounds.getWidth();
            float height2 = overlayBounds.getHeight();
            float fMax = Math.max(width2 / width, height2 / height);
            float f = ((width * fMax) - width2) / 2.0f;
            float f2 = ((height * fMax) - height2) / 2.0f;
            int i = (int) ((overlayBounds.getRect().left + f) / fMax);
            int i2 = (int) ((overlayBounds.getRect().top + f2) / fMax);
            return new CropData(RangesKt.coerceIn(i, 0, originalBitmap.getWidth()), RangesKt.coerceIn(i2, 0, originalBitmap.getHeight()), RangesKt.coerceIn(((int) ((overlayBounds.getRect().right + f) / fMax)) - i, 0, originalBitmap.getWidth() - RangesKt.coerceIn(i, 0, originalBitmap.getWidth())), RangesKt.coerceIn(((int) ((overlayBounds.getRect().bottom + f2) / fMax)) - i2, 0, originalBitmap.getHeight() - RangesKt.coerceIn(i2, 0, originalBitmap.getHeight())));
        }
    }
}
