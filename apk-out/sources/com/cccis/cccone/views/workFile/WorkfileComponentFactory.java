package com.cccis.cccone.views.workFile;

import com.cccis.cccone.rfmobilex.workfile.IWorkfileComponentFactory;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.xrfmobile.services.EaasServiceWrapper;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileComponentFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileComponentFactory;", "Lcom/cccis/cccone/rfmobilex/workfile/IWorkfileComponentFactory;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "photoProcessor", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "photoUploader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "<init>", "(Lcom/cccis/cccone/services/estimating/IEstimatingService;Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;)V", "eaasService", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "workfileId", "", "isWorkfileNative", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileComponentFactory implements IWorkfileComponentFactory {
    public static final int $stable = 8;
    private final IEstimatingService estimatingService;
    private final IPhotoProcessor photoProcessor;
    private final IPhotoUploader photoUploader;

    public WorkfileComponentFactory(IEstimatingService estimatingService, IPhotoProcessor photoProcessor, IPhotoUploader photoUploader) {
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(photoProcessor, "photoProcessor");
        Intrinsics.checkNotNullParameter(photoUploader, "photoUploader");
        this.estimatingService = estimatingService;
        this.photoProcessor = photoProcessor;
        this.photoUploader = photoUploader;
    }

    @Override // com.cccis.cccone.rfmobilex.workfile.IWorkfileComponentFactory
    public IEaasService eaasService(long workfileId, boolean isWorkfileNative) {
        return new EaasServiceWrapper(this.estimatingService, workfileId);
    }

    @Override // com.cccis.cccone.rfmobilex.workfile.IWorkfileComponentFactory
    /* JADX INFO: renamed from: photoProcessor, reason: from getter */
    public IPhotoProcessor getPhotoProcessor() {
        return this.photoProcessor;
    }

    @Override // com.cccis.cccone.rfmobilex.workfile.IWorkfileComponentFactory
    /* JADX INFO: renamed from: photoUploader, reason: from getter */
    public IPhotoUploader getPhotoUploader() {
        return this.photoUploader;
    }
}
