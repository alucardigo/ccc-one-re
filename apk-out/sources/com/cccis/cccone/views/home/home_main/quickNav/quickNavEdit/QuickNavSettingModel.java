package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.util.Constants;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavSettingModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003JE\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0006\u0010'\u001a\u00020\u001dJ\u0014\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0006HÖ\u0081\u0004J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001dR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0015\u0010\u0014R\u001a\u0010\n\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingModel;", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IQuickNavSettingModel;", "Landroid/os/Parcelable;", "type", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;", LinkHeader.Parameters.Title, "", "isFavorite", "", Constants.ENABLE_DISABLE, "isAvailable", "isNew", "<init>", "(Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;Ljava/lang/String;ZZZZ)V", "getType", "()Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;", "getTitle", "()Ljava/lang/String;", "()Z", "setFavorite", "(Z)V", "setEnabled", "setAvailable", "setNew", "iconInfo", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "getIconInfo", "()Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "id", "", "getId", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuickNavSettingModel implements IQuickNavSettingModel, Parcelable {
    private boolean isAvailable;
    private boolean isEnabled;
    private boolean isFavorite;
    private boolean isNew;
    private final String title;
    private final QuickNavSettingType type;
    public static final Parcelable.Creator<QuickNavSettingModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: QuickNavSettingModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuickNavSettingModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickNavSettingModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            QuickNavSettingType quickNavSettingTypeValueOf = QuickNavSettingType.valueOf(parcel.readString());
            String string = parcel.readString();
            boolean z = true;
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            if (parcel.readInt() != 0) {
                z2 = z;
            }
            return new QuickNavSettingModel(quickNavSettingTypeValueOf, string, z, z2, z2, parcel.readInt() != 0 ? z : false);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickNavSettingModel[] newArray(int i) {
            return new QuickNavSettingModel[i];
        }
    }

    public static /* synthetic */ QuickNavSettingModel copy$default(QuickNavSettingModel quickNavSettingModel, QuickNavSettingType quickNavSettingType, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            quickNavSettingType = quickNavSettingModel.type;
        }
        if ((i & 2) != 0) {
            str = quickNavSettingModel.title;
        }
        if ((i & 4) != 0) {
            z = quickNavSettingModel.isFavorite;
        }
        if ((i & 8) != 0) {
            z2 = quickNavSettingModel.isEnabled;
        }
        if ((i & 16) != 0) {
            z3 = quickNavSettingModel.isAvailable;
        }
        if ((i & 32) != 0) {
            z4 = quickNavSettingModel.isNew;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        return quickNavSettingModel.copy(quickNavSettingType, str, z, z2, z5, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuickNavSettingType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final QuickNavSettingModel copy(QuickNavSettingType type, String title, boolean isFavorite, boolean isEnabled, boolean isAvailable, boolean isNew) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new QuickNavSettingModel(type, title, isFavorite, isEnabled, isAvailable, isNew);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickNavSettingModel)) {
            return false;
        }
        QuickNavSettingModel quickNavSettingModel = (QuickNavSettingModel) other;
        return this.type == quickNavSettingModel.type && Intrinsics.areEqual(this.title, quickNavSettingModel.title) && this.isFavorite == quickNavSettingModel.isFavorite && this.isEnabled == quickNavSettingModel.isEnabled && this.isAvailable == quickNavSettingModel.isAvailable && this.isNew == quickNavSettingModel.isNew;
    }

    public int hashCode() {
        return (((((((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.isFavorite)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isNew);
    }

    public String toString() {
        return "QuickNavSettingModel(type=" + this.type + ", title=" + this.title + ", isFavorite=" + this.isFavorite + ", isEnabled=" + this.isEnabled + ", isAvailable=" + this.isAvailable + ", isNew=" + this.isNew + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeString(this.title);
        dest.writeInt(this.isFavorite ? 1 : 0);
        dest.writeInt(this.isEnabled ? 1 : 0);
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeInt(this.isNew ? 1 : 0);
    }

    public QuickNavSettingModel(QuickNavSettingType type, String title, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.title = title;
        this.isFavorite = z;
        this.isEnabled = z2;
        this.isAvailable = z3;
        this.isNew = z4;
    }

    public /* synthetic */ QuickNavSettingModel(QuickNavSettingType quickNavSettingType, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(quickNavSettingType, str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? true : z3, (i & 32) != 0 ? false : z4);
    }

    public final QuickNavSettingType getType() {
        return this.type;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public boolean isFavorite() {
        return this.isFavorite;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public boolean isEnabled() {
        return this.isEnabled;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public boolean isAvailable() {
        return this.isAvailable;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public boolean isNew() {
        return this.isNew;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public void setNew(boolean z) {
        this.isNew = z;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public IconInfo getIconInfo() {
        return QuickNavSettingModelKt.iconInfoForType(this.type);
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.IQuickNavSettingModel
    public int getId() {
        return this.type.ordinal();
    }
}
