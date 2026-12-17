package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.accompanist.insets.WindowInsets;
import com.google.accompanist.insets.WindowInsetsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¨\u0006\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "com/google/accompanist/insets/PaddingKt$statusBarsPadding$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoViewKt$MyAccountPhotoView_TDGSqEk$lambda$0$$inlined$statusBarsPadding$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    public static final MyAccountPhotoViewKt$MyAccountPhotoView_TDGSqEk$lambda$0$$inlined$statusBarsPadding$1 INSTANCE = new MyAccountPhotoViewKt$MyAccountPhotoView_TDGSqEk$lambda$0$$inlined$statusBarsPadding$1();

    public MyAccountPhotoViewKt$MyAccountPhotoView_TDGSqEk$lambda$0$$inlined$statusBarsPadding$1() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return invoke(modifier, composer, num.intValue());
    }

    public final Modifier invoke(Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceableGroup(-1764407723);
        ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
        ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localWindowInsets);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierPadding = PaddingKt.padding(composed, com.google.accompanist.insets.PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume).getStatusBars(), false, true, false, false, 0.0f, 0.0f, 0.0f, 0.0f, composer, 384, TypedValues.PositionType.TYPE_PERCENT_X));
        composer.endReplaceableGroup();
        return modifierPadding;
    }
}
