package com.google.android.gms.vision.label.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-image-label@@18.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class ImageLabelerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ImageLabelerOptions> CREATOR = new zzg();
    private int zzdt;
    public int zzdu;
    public float zzdv;
    public int zzdw;

    public static int zza(String str) {
        str.equals(Locale.ENGLISH.getLanguage());
        return 1;
    }

    public ImageLabelerOptions(int i, int i2, float f, int i3) {
        if (i != 1) {
            throw new IllegalArgumentException("Unknown language.");
        }
        this.zzdt = i;
        this.zzdu = i2;
        this.zzdv = f;
        this.zzdw = i3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.zzdt);
        SafeParcelWriter.writeInt(parcel, 3, this.zzdu);
        SafeParcelWriter.writeFloat(parcel, 4, this.zzdv);
        SafeParcelWriter.writeInt(parcel, 5, this.zzdw);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
