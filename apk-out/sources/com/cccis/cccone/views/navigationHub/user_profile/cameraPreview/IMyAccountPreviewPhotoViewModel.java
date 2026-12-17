package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000bH\u0016R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/IMyAccountPreviewPhotoViewModel;", "", "photoFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Landroid/graphics/Bitmap;", "getPhotoFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "checkAcceptedFlow", "", "getCheckAcceptedFlow", "loadPreviewPhoto", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleCheckAccepted", "annotatedAgreementText", "Landroidx/compose/ui/text/AnnotatedString;", "getAnnotatedAgreementText", "()Landroidx/compose/ui/text/AnnotatedString;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMyAccountPreviewPhotoViewModel {
    StateFlow<Boolean> getCheckAcceptedFlow();

    StateFlow<Bitmap> getPhotoFlow();

    default Object loadPreviewPhoto(Continuation<? super Unit> continuation) {
        return loadPreviewPhoto$suspendImpl(this, continuation);
    }

    default void toggleCheckAccepted() {
    }

    /* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object loadPreviewPhoto(IMyAccountPreviewPhotoViewModel iMyAccountPreviewPhotoViewModel, Continuation<? super Unit> continuation) {
            return IMyAccountPreviewPhotoViewModel.super.loadPreviewPhoto(continuation);
        }

        @Deprecated
        public static void toggleCheckAccepted(IMyAccountPreviewPhotoViewModel iMyAccountPreviewPhotoViewModel) {
            IMyAccountPreviewPhotoViewModel.super.toggleCheckAccepted();
        }

        @Deprecated
        public static AnnotatedString getAnnotatedAgreementText(IMyAccountPreviewPhotoViewModel iMyAccountPreviewPhotoViewModel) {
            return IMyAccountPreviewPhotoViewModel.super.getAnnotatedAgreementText();
        }
    }

    static /* synthetic */ Object loadPreviewPhoto$suspendImpl(IMyAccountPreviewPhotoViewModel iMyAccountPreviewPhotoViewModel, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default AnnotatedString getAnnotatedAgreementText() {
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) "I agree to the Name, Image and Likeness Release, available here. I have the rights to publish these images and grant CCC the right to use and publish them as specifically described in the Name, Image, and Likeness Release.", "available here", 0, false, 6, (Object) null);
        builder.append("I agree to the Name, Image and Likeness Release, available here. I have the rights to publish these images and grant CCC the right to use and publish them as specifically described in the Name, Image, and Likeness Release.");
        builder.addStyle(new SpanStyle(ColorKt.Color(4284790262L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null), iIndexOf$default, iIndexOf$default + 14);
        return builder.toAnnotatedString();
    }
}
