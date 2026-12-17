package com.cccis.cccone.views.workFile.common.photoViewer;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CameraAltKt;
import androidx.compose.material.icons.outlined.DeleteKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WorkfilePhotoViewerToolbar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$WorkfilePhotoViewerToolbarKt {
    public static final ComposableSingletons$WorkfilePhotoViewerToolbarKt INSTANCE = new ComposableSingletons$WorkfilePhotoViewerToolbarKt();

    /* JADX INFO: renamed from: lambda$-2130074423, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f186lambda$2130074423 = ComposableLambdaKt.composableLambdaInstance(-2130074423, false, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.ComposableSingletons$WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$WorkfilePhotoViewerToolbarKt.lambda__2130074423$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-895826382, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f187lambda$895826382 = ComposableLambdaKt.composableLambdaInstance(-895826382, false, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.ComposableSingletons$WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$WorkfilePhotoViewerToolbarKt.lambda__895826382$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1396829585 = ComposableLambdaKt.composableLambdaInstance(1396829585, false, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.ComposableSingletons$WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$WorkfilePhotoViewerToolbarKt.lambda_1396829585$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-2130074423$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11464getLambda$2130074423$androidApp() {
        return f186lambda$2130074423;
    }

    /* JADX INFO: renamed from: getLambda$-895826382$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11465getLambda$895826382$androidApp() {
        return f187lambda$895826382;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1396829585$androidApp() {
        return lambda$1396829585;
    }

    static final Unit lambda__2130074423$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@1933L51,48@1893L213:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2130074423, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.ComposableSingletons$WorkfilePhotoViewerToolbarKt.lambda$-2130074423.<anonymous> (WorkfilePhotoViewerToolbar.kt:48)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.sharing_icon_22x22, composer, 0), "Share", (Modifier) null, ColorKt.getSecondaryText(), composer, Painter.$stable | 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__895826382$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2358L83:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-895826382, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.ComposableSingletons$WorkfilePhotoViewerToolbarKt.lambda$-895826382.<anonymous> (WorkfilePhotoViewerToolbar.kt:60)");
            }
            IconKt.m3745Iconww6aTOc(CameraAltKt.getCameraAlt(Icons.Outlined.INSTANCE), "Retake", (Modifier) null, ColorKt.getSecondaryText(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1396829585$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@2693L80:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1396829585, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.ComposableSingletons$WorkfilePhotoViewerToolbarKt.lambda$1396829585.<anonymous> (WorkfilePhotoViewerToolbar.kt:68)");
            }
            IconKt.m3745Iconww6aTOc(DeleteKt.getDelete(Icons.Outlined.INSTANCE), "Delete", (Modifier) null, ColorKt.getSecondaryText(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
