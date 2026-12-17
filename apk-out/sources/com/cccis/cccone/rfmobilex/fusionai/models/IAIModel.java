package com.cccis.cccone.rfmobilex.fusionai.models;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: IAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010 R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0012\u0010\t\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u0004\u0018\u00010\fX¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001a¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/IAIModel;", "", "modelPackageId", "", "getModelPackageId", "()Ljava/lang/String;", "isLoading", "", "()Z", "isDownloaded", "isLoadedIntoMemory", "modelFilePath", "Lkotlinx/io/files/Path;", "getModelFilePath", "()Lkotlinx/io/files/Path;", "deleteEncryptedModelFile", "getDeleteEncryptedModelFile", "lastError", "", "getLastError", "()Ljava/lang/Throwable;", "canLoadFromCache", "getCanLoadFromCache", "cachedModelPath", "getCachedModelPath", "setCachedModelPath", "(Lkotlinx/io/files/Path;)V", "download", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadModel", "modelDirectoryPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAIModel {
    Object download(Continuation<? super Unit> continuation);

    Path getCachedModelPath();

    boolean getCanLoadFromCache();

    boolean getDeleteEncryptedModelFile();

    Throwable getLastError();

    Path getModelFilePath();

    String getModelPackageId();

    boolean isDownloaded();

    boolean isLoadedIntoMemory();

    boolean isLoading();

    Object loadModel(String str, Continuation<? super Unit> continuation);

    void setCachedModelPath(Path path);
}
