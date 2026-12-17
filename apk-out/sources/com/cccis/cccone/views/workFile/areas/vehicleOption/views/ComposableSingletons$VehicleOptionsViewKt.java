package com.cccis.cccone.views.workFile.areas.vehicleOption.views;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VehicleOptionsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$VehicleOptionsViewKt {
    public static final ComposableSingletons$VehicleOptionsViewKt INSTANCE = new ComposableSingletons$VehicleOptionsViewKt();

    /* JADX INFO: renamed from: lambda$-1134332205, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f185lambda$1134332205 = ComposableLambdaKt.composableLambdaInstance(-1134332205, false, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.ComposableSingletons$VehicleOptionsViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VehicleOptionsViewKt.lambda__1134332205$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1134332205$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11454getLambda$1134332205$androidApp() {
        return f185lambda$1134332205;
    }

    static final Unit lambda__1134332205$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2269L39,54@2189L180:VehicleOptionsView.kt#93ztsb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1134332205, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.ComposableSingletons$VehicleOptionsViewKt.lambda$-1134332205.<anonymous> (VehicleOptionsView.kt:54)");
            }
            SpacerKt.Spacer(SizeKt.fillMaxWidth(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, PrimitiveResources_androidKt.dimensionResource(R.dimen.subtabHeight, composer, 0)), 1.0f), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
