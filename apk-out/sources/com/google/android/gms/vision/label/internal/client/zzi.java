package com.google.android.gms.vision.label.internal.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.vision.zzn;
import com.google.android.gms.internal.vision.zzr;
import com.google.android.gms.vision.label.ImageLabel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-image-label@@18.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzi extends zzn<INativeImageLabeler> {
    private ImageLabelerOptions zzdq;

    public zzi(Context context, ImageLabelerOptions imageLabelerOptions) {
        super(context, "LabelerNativeHandle", "ica");
        this.zzdq = imageLabelerOptions;
        zzp();
    }

    public final ImageLabel[] zza(Bitmap bitmap, LabelOptions labelOptions) {
        if (!isOperational()) {
            return new ImageLabel[0];
        }
        try {
            zzf[] zzfVarArrZza = zzp().zza(ObjectWrapper.wrap(bitmap), labelOptions);
            ImageLabel[] imageLabelArr = new ImageLabel[zzfVarArrZza.length];
            for (int i = 0; i != zzfVarArrZza.length; i++) {
                imageLabelArr[i] = new ImageLabel(zzfVarArrZza[i].zzdo, zzfVarArrZza[i].label, zzfVarArrZza[i].zzdp);
            }
            return imageLabelArr;
        } catch (RemoteException e) {
            Log.e("LabelerNativeHandle", "Error calling native image labeler", e);
            return new ImageLabel[0];
        }
    }

    @Override // com.google.android.gms.internal.vision.zzn
    protected final void zzn() throws RemoteException {
        zzp().zzq();
    }

    @Override // com.google.android.gms.internal.vision.zzn
    protected final /* synthetic */ INativeImageLabeler zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException {
        zza zzaVarAsInterface;
        if (zzr.zza(context, "com.google.android.gms.vision.dynamite.ica")) {
            zzaVarAsInterface = zzd.asInterface(dynamiteModule.instantiate("com.google.android.gms.vision.label.NativeImageLabelerCreator"));
        } else {
            zzaVarAsInterface = zzd.asInterface(dynamiteModule.instantiate("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator"));
        }
        if (zzaVarAsInterface == null) {
            return null;
        }
        return zzaVarAsInterface.newImageLabeler(ObjectWrapper.wrap(context), this.zzdq);
    }
}
