package com.cccis.cccone.rfmobilex.fusionai.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoLabelModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/AutoLabelModel;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/BaseAIModel;", "modelPath", "", "deleteEncryptedModel", "", "packageId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AutoLabelModel extends BaseAIModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoLabelModel(String str, boolean z, String packageId) {
        super(str, z, packageId);
        Intrinsics.checkNotNullParameter(packageId, "packageId");
    }

    public /* synthetic */ AutoLabelModel(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, str2);
    }
}
