package com.cccis.cccone.views.workFile.widget;

import androidx.databinding.BindingAdapter;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import io.ktor.http.LinkHeader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdditionalPhotosHeader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"setHeaderTitleAttributes", "", "Lcom/cccis/cccone/views/workFile/widget/AdditionalPhotosHeader;", LinkHeader.Parameters.Title, "", "addFromLibraryButtonIsVisible", "", "delegate", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardDelegate;", "(Lcom/cccis/cccone/views/workFile/widget/AdditionalPhotosHeader;Ljava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardDelegate;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AdditionalPhotosHeaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setHeaderTitleAttributes$lambda$0$0(WeakReference weakReference) {
        PhotosCardDelegate photosCardDelegate = (PhotosCardDelegate) weakReference.get();
        if (photosCardDelegate != null) {
            photosCardDelegate.selectFromLibrary();
        }
        return Unit.INSTANCE;
    }

    @BindingAdapter({LinkHeader.Parameters.Title, "addFromLibraryButtonIsVisible", "delegate"})
    public static final void setHeaderTitleAttributes(AdditionalPhotosHeader additionalPhotosHeader, String str, Boolean bool, PhotosCardDelegate photosCardDelegate) {
        Intrinsics.checkNotNullParameter(additionalPhotosHeader, "<this>");
        if (str == null || bool == null || photosCardDelegate == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        final WeakReference weakReference = new WeakReference(photosCardDelegate);
        additionalPhotosHeader.setTitle(str);
        additionalPhotosHeader.getBinding().addFromLibraryButton.setButtonClickListener(new Function0() { // from class: com.cccis.cccone.views.workFile.widget.AdditionalPhotosHeaderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdditionalPhotosHeaderKt.setHeaderTitleAttributes$lambda$0$0(weakReference);
            }
        });
        additionalPhotosHeader.getBinding().addFromLibraryButton.setButtonEnabled(zBooleanValue);
    }
}
