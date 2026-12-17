package com.cccis.cccone.rfmobilex.workfile;

import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import kotlin.Metadata;

/* JADX INFO: compiled from: IWorkfileComponentFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfile/IWorkfileComponentFactory;", "", "eaasService", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "workfileId", "", "isWorkfileNative", "", "photoProcessor", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "photoUploader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "workfile"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileComponentFactory {
    IEaasService eaasService(long workfileId, boolean isWorkfileNative);

    IPhotoProcessor photoProcessor();

    IPhotoUploader photoUploader();
}
