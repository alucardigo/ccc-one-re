package com.cccis.cccone.xrfmobile.services.aiModelPackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: IModelPackageService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\fJ.\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\bH&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/IModelPackageService;", "", "downloadModelPackage", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageAttachmentResponse;", "modelPackageGuid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadModelBytes", "Lkotlinx/io/files/Path;", "sasUrl", "modelPackageKey", "packageId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptModelPackage", "", "inputPath", "outputPath", "deleteInputFile", "", "(Lkotlinx/io/files/Path;Lkotlinx/io/files/Path;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptModelPackageInMemory", "", "(Lkotlinx/io/files/Path;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureModelsRoot", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IModelPackageService {
    Object decryptModelPackage(Path path, Path path2, String str, boolean z, Continuation<? super Unit> continuation) throws Exception;

    Object decryptModelPackageInMemory(Path path, String str, boolean z, Continuation<? super byte[]> continuation) throws Exception;

    Object downloadModelBytes(String str, String str2, String str3, Continuation<? super Path> continuation) throws Exception;

    Object downloadModelPackage(String str, Continuation<? super ModelPackageAttachmentResponse> continuation) throws Exception;

    Path ensureModelsRoot();
}
