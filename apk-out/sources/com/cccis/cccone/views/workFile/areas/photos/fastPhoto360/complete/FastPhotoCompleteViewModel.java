package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingType;
import com.cccis.cccone.views.workFile.models.ImmutableModelsKt;
import com.cccis.cccone.views.workFile.models.ImmutableWorkfile;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCompleteViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010*\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b,\u0010-R!\u00100\u001a\b\u0012\u0004\u0012\u000202018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b3\u00104R\u001b\u00106\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b8\u00109R\u001b\u0010;\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b=\u0010>R\u001b\u0010@\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\bA\u0010>¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteViewModel;", "Landroidx/lifecycle/ViewModel;", "extra", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteExtra;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteExtra;)V", "photosTime", "", "photosCount", "workFileId", "", "headerRes", "getHeaderRes", "()I", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "getErrorDrawable", "()Landroid/graphics/drawable/Drawable;", "workFileRepo", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkFileRepo", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkFileRepo", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResources", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "resolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "getResolver", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "setResolver", "(Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "workFile", "Lcom/cccis/cccone/views/workFile/models/ImmutableWorkfile;", "getWorkFile", "()Lcom/cccis/cccone/views/workFile/models/ImmutableWorkfile;", "workFile$delegate", "Lkotlin/Lazy;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getAttachments", "()Ljava/util/List;", "attachments$delegate", "exteriorPhotos", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel;", "getExteriorPhotos", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel;", "exteriorPhotos$delegate", "metricText1", "", "getMetricText1", "()Ljava/lang/String;", "metricText1$delegate", "metricText2", "getMetricText2", "metricText2$delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCompleteViewModel extends ViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: attachments$delegate, reason: from kotlin metadata */
    private final Lazy attachments;
    private final Drawable errorDrawable;

    /* JADX INFO: renamed from: exteriorPhotos$delegate, reason: from kotlin metadata */
    private final Lazy exteriorPhotos;
    private final int headerRes;

    @Inject
    public ImageLoader imageLoader;

    /* JADX INFO: renamed from: metricText1$delegate, reason: from kotlin metadata */
    private final Lazy metricText1;

    /* JADX INFO: renamed from: metricText2$delegate, reason: from kotlin metadata */
    private final Lazy metricText2;
    private final int photosCount;
    private final int photosTime;

    @Inject
    public AttachmentResourceResolver resolver;

    @Inject
    public ResourceResolver resources;

    /* JADX INFO: renamed from: workFile$delegate, reason: from kotlin metadata */
    private final Lazy workFile;
    private final long workFileId;

    @Inject
    public IWorkfileRepository workFileRepo;

    public FastPhotoCompleteViewModel(FastPhotoCompleteExtra extra) {
        int i;
        Intrinsics.checkNotNullParameter(extra, "extra");
        int photosTime = extra.getPhotosTime();
        this.photosTime = photosTime;
        this.photosCount = extra.getPhotosCount();
        this.workFileId = extra.getWorkFileId();
        if (photosTime <= 60) {
            i = R.string.photo_complete_under_60_title;
        } else if (photosTime <= 90) {
            i = R.string.photo_complete_under_90_title;
        } else {
            i = R.string.photo_complete_over_90_title;
        }
        this.headerRes = i;
        this.errorDrawable = new ColorDrawable(0);
        this.workFile = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FastPhotoCompleteViewModel.workFile_delegate$lambda$0(this.f$0);
            }
        });
        this.attachments = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FastPhotoCompleteViewModel.attachments_delegate$lambda$0(this.f$0);
            }
        });
        this.exteriorPhotos = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FastPhotoCompleteViewModel fastPhotoCompleteViewModel = this.f$0;
                return ExteriorPhotosViewModel.Companion.create$default(ExteriorPhotosViewModel.INSTANCE, PhotoSharingType.FastPhoto.INSTANCE, false, fastPhotoCompleteViewModel.getWorkFile().getVehicle(), fastPhotoCompleteViewModel.getAttachments(), fastPhotoCompleteViewModel.getResources(), false, 32, null);
            }
        });
        this.metricText1 = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FastPhotoCompleteViewModel.metricText1_delegate$lambda$0(this.f$0);
            }
        });
        this.metricText2 = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FastPhotoCompleteViewModel.metricText2_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final int getHeaderRes() {
        return this.headerRes;
    }

    public final Drawable getErrorDrawable() {
        return this.errorDrawable;
    }

    public final IWorkfileRepository getWorkFileRepo() {
        IWorkfileRepository iWorkfileRepository = this.workFileRepo;
        if (iWorkfileRepository != null) {
            return iWorkfileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workFileRepo");
        return null;
    }

    public final void setWorkFileRepo(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workFileRepo = iWorkfileRepository;
    }

    public final ImageLoader getImageLoader() {
        ImageLoader imageLoader = this.imageLoader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    public final void setImageLoader(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.imageLoader = imageLoader;
    }

    public final ResourceResolver getResources() {
        ResourceResolver resourceResolver = this.resources;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resources");
        return null;
    }

    public final void setResources(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resources = resourceResolver;
    }

    public final AttachmentResourceResolver getResolver() {
        AttachmentResourceResolver attachmentResourceResolver = this.resolver;
        if (attachmentResourceResolver != null) {
            return attachmentResourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    public final void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        Intrinsics.checkNotNullParameter(attachmentResourceResolver, "<set-?>");
        this.resolver = attachmentResourceResolver;
    }

    private final ImmutableWorkfile getWorkFile() {
        return (ImmutableWorkfile) this.workFile.getValue();
    }

    static final ImmutableWorkfile workFile_delegate$lambda$0(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
        WorkFile workfile = fastPhotoCompleteViewModel.getWorkFileRepo().getWorkfile(fastPhotoCompleteViewModel.workFileId, true);
        Intrinsics.checkNotNull(workfile);
        return ImmutableModelsKt.immutable(workfile);
    }

    static final List attachments_delegate$lambda$0(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
        List<WorkFileAttachment> attachments = fastPhotoCompleteViewModel.getWorkFile().getAttachments();
        return attachments == null ? CollectionsKt.emptyList() : attachments;
    }

    private final List<WorkFileAttachment> getAttachments() {
        return (List) this.attachments.getValue();
    }

    public final ExteriorPhotosViewModel getExteriorPhotos() {
        return (ExteriorPhotosViewModel) this.exteriorPhotos.getValue();
    }

    public final String getMetricText1() {
        return (String) this.metricText1.getValue();
    }

    static final String metricText1_delegate$lambda$0(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
        return fastPhotoCompleteViewModel.photosCount > 1 ? fastPhotoCompleteViewModel.getResources().getString(R.string.you_capture_photos, Integer.valueOf(fastPhotoCompleteViewModel.photosCount)) : fastPhotoCompleteViewModel.getResources().getString(R.string.you_capture_one_photo);
    }

    public final String getMetricText2() {
        return (String) this.metricText2.getValue();
    }

    static final String metricText2_delegate$lambda$0(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
        return fastPhotoCompleteViewModel.photosTime > 90 ? fastPhotoCompleteViewModel.getResources().getString(R.string.in_seconds, "90+") : fastPhotoCompleteViewModel.getResources().getString(R.string.in_seconds, Integer.valueOf(fastPhotoCompleteViewModel.photosTime));
    }
}
