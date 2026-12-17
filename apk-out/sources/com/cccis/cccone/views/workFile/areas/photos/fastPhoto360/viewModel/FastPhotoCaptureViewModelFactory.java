package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel;

import android.os.Bundle;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCaptureViewModelFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014¢\u0006\u0002\u0010\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureViewModelFactory;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "isPrimary", "", "owner", "Landroidx/savedstate/SavedStateRegistryOwner;", "defaultArgs", "Landroid/os/Bundle;", "<init>", "(Ljava/util/List;ZLandroidx/savedstate/SavedStateRegistryOwner;Landroid/os/Bundle;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "key", "", "modelClass", "Ljava/lang/Class;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCaptureViewModelFactory extends AbstractSavedStateViewModelFactory {
    public static final int $stable = 8;
    private final List<WorkFileAttachment> attachments;
    private final boolean isPrimary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FastPhotoCaptureViewModelFactory(List<? extends WorkFileAttachment> attachments, boolean z, SavedStateRegistryOwner owner, Bundle bundle) {
        super(owner, bundle);
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.attachments = attachments;
        this.isPrimary = z;
    }

    public /* synthetic */ FastPhotoCaptureViewModelFactory(List list, boolean z, SavedStateRegistryOwner savedStateRegistryOwner, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, z, savedStateRegistryOwner, (i & 8) != 0 ? null : bundle);
    }

    @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
    protected <T extends ViewModel> T create(String key, Class<T> modelClass, SavedStateHandle handle) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        List<AttachmentClassificationType> listListOf = CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.Front, AttachmentClassificationType.LeftFront, AttachmentClassificationType.LeftFender, AttachmentClassificationType.LeftSide, AttachmentClassificationType.LeftQuarterPanel, AttachmentClassificationType.LeftRear, AttachmentClassificationType.Rear, AttachmentClassificationType.RightRear, AttachmentClassificationType.RightQuarterPanel, AttachmentClassificationType.RightSide, AttachmentClassificationType.RightFender, AttachmentClassificationType.RightFront});
        ArrayList arrayList = new ArrayList();
        for (AttachmentClassificationType attachmentClassificationType : listListOf) {
            Iterator<T> it = this.attachments.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((WorkFileAttachment) next).classification != attachmentClassificationType);
            arrayList.add(new FastPhotoCaptureItemModel((WorkFileAttachment) next, attachmentClassificationType.toString(), attachmentClassificationType));
        }
        return new FastPhotoCaptureViewModel(arrayList, this.isPrimary, handle);
    }
}
