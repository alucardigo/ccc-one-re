package sdk.pendo.io.l7;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\n\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u001b"}, d2 = {"Lsdk/pendo/io/l7/v;", "", "", "width", "height", "leftInset", "topInset", "rightInset", "bottomInset", "displayId", "a", "", "toString", "hashCode", "other", "", "equals", "I", "g", "()I", "b", "c", "d", "f", "e", "<init>", "(IIIIIII)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final /* data */ class v {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int leftInset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int topInset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int rightInset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int bottomInset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int displayId;

    public v(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.width = i;
        this.height = i2;
        this.leftInset = i3;
        this.topInset = i4;
        this.rightInset = i5;
        this.bottomInset = i6;
        this.displayId = i7;
    }

    public final v a(int width, int height, int leftInset, int topInset, int rightInset, int bottomInset, int displayId) {
        return new v(width, height, leftInset, topInset, rightInset, bottomInset, displayId);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getLeftInset() {
        return this.leftInset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getRightInset() {
        return this.rightInset;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof v)) {
            return false;
        }
        v vVar = (v) other;
        return this.width == vVar.width && this.height == vVar.height && this.leftInset == vVar.leftInset && this.topInset == vVar.topInset && this.rightInset == vVar.rightInset && this.bottomInset == vVar.bottomInset && this.displayId == vVar.displayId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTopInset() {
        return this.topInset;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.leftInset)) * 31) + Integer.hashCode(this.topInset)) * 31) + Integer.hashCode(this.rightInset)) * 31) + Integer.hashCode(this.bottomInset)) * 31) + Integer.hashCode(this.displayId);
    }

    public String toString() {
        return "SRDisplay(width=" + this.width + ", height=" + this.height + ", leftInset=" + this.leftInset + ", topInset=" + this.topInset + ", rightInset=" + this.rightInset + ", bottomInset=" + this.bottomInset + ", displayId=" + this.displayId + ")";
    }

    public /* synthetic */ v(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6, (i8 & 64) != 0 ? 0 : i7);
    }

    public static /* synthetic */ v a(v vVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = vVar.width;
        }
        if ((i8 & 2) != 0) {
            i2 = vVar.height;
        }
        if ((i8 & 4) != 0) {
            i3 = vVar.leftInset;
        }
        if ((i8 & 8) != 0) {
            i4 = vVar.topInset;
        }
        if ((i8 & 16) != 0) {
            i5 = vVar.rightInset;
        }
        if ((i8 & 32) != 0) {
            i6 = vVar.bottomInset;
        }
        if ((i8 & 64) != 0) {
            i7 = vVar.displayId;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = i5;
        int i12 = i3;
        return vVar.a(i, i2, i12, i4, i11, i9, i10);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBottomInset() {
        return this.bottomInset;
    }
}
