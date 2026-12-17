package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.common.modeldownload.FirebaseModelDownloadConditions;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import java.io.File;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public interface RemoteModelManagerInterface<TRemote extends FirebaseRemoteModel> {
    Task<Void> deleteDownloadedModel(TRemote tremote);

    Task<Void> download(TRemote tremote, FirebaseModelDownloadConditions firebaseModelDownloadConditions);

    Task<Set<TRemote>> getDownloadedModels();

    Task<File> getLatestModelFile(TRemote tremote);

    Task<Boolean> isModelDownloaded(TRemote tremote);
}
