package com.google.firebase.ml.vision.automl;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseAutoMLRemoteModel extends FirebaseRemoteModel {
    private FirebaseAutoMLRemoteModel(String str) {
        super(str, null);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static class Builder {
        private final String zzbkn;

        public Builder(String str) {
            this.zzbkn = str;
        }

        public FirebaseAutoMLRemoteModel build() {
            Preconditions.checkArgument(!TextUtils.isEmpty(this.zzbkn), "Model name cannot be empty");
            return new FirebaseAutoMLRemoteModel(this.zzbkn);
        }
    }
}
