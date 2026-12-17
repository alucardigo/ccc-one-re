package com.cccis.framework.core.android.objectModel;

import com.bumptech.glide.Registry;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Resource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0007\u001a\u00020\bH\u0096\u0080\u0004\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/Resource;", "", "<init>", "()V", "equals", "", "other", "hashCode", "", "Platform", "Url", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform;", "Lcom/cccis/framework/core/android/objectModel/Resource$Url;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Resource {
    public /* synthetic */ Resource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Resource.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/Resource$Platform;", "Lcom/cccis/framework/core/android/objectModel/Resource;", "<init>", "()V", "Id", "Drawable", Registry.BUCKET_BITMAP, "Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Bitmap;", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Drawable;", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Platform extends Resource {
        public /* synthetic */ Platform(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: Resource.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform;", "id", "", "<init>", "(I)V", "getId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Id extends Platform {
            private final int id;

            public static /* synthetic */ Id copy$default(Id id, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = id.id;
                }
                return id.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getId() {
                return this.id;
            }

            public final Id copy(int id) {
                return new Id(id);
            }

            @Override // com.cccis.framework.core.android.objectModel.Resource
            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Id) && this.id == ((Id) other).id;
            }

            @Override // com.cccis.framework.core.android.objectModel.Resource
            public int hashCode() {
                return Integer.hashCode(this.id);
            }

            public String toString() {
                return "Id(id=" + this.id + ")";
            }

            public Id(int i) {
                super(null);
                this.id = i;
            }

            public final int getId() {
                return this.id;
            }
        }

        private Platform() {
            super(null);
        }

        /* JADX INFO: compiled from: Resource.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Drawable;", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform;", "drawable", "Landroid/graphics/drawable/Drawable;", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Drawable extends Platform {
            private final android.graphics.drawable.Drawable drawable;

            public static /* synthetic */ Drawable copy$default(Drawable drawable, android.graphics.drawable.Drawable drawable2, int i, Object obj) {
                if ((i & 1) != 0) {
                    drawable2 = drawable.drawable;
                }
                return drawable.copy(drawable2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.graphics.drawable.Drawable getDrawable() {
                return this.drawable;
            }

            public final Drawable copy(android.graphics.drawable.Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                return new Drawable(drawable);
            }

            @Override // com.cccis.framework.core.android.objectModel.Resource
            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Drawable) && Intrinsics.areEqual(this.drawable, ((Drawable) other).drawable);
            }

            @Override // com.cccis.framework.core.android.objectModel.Resource
            public int hashCode() {
                return this.drawable.hashCode();
            }

            public String toString() {
                return "Drawable(drawable=" + this.drawable + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Drawable(android.graphics.drawable.Drawable drawable) {
                super(null);
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                this.drawable = drawable;
            }

            public final android.graphics.drawable.Drawable getDrawable() {
                return this.drawable;
            }
        }

        /* JADX INFO: compiled from: Resource.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Bitmap;", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform;", "bitmap", "Landroid/graphics/Bitmap;", "guid", "", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getGuid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Bitmap extends Platform {
            private final android.graphics.Bitmap bitmap;
            private final String guid;

            public static /* synthetic */ Bitmap copy$default(Bitmap bitmap, android.graphics.Bitmap bitmap2, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    bitmap2 = bitmap.bitmap;
                }
                if ((i & 2) != 0) {
                    str = bitmap.guid;
                }
                return bitmap.copy(bitmap2, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.graphics.Bitmap getBitmap() {
                return this.bitmap;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getGuid() {
                return this.guid;
            }

            public final Bitmap copy(android.graphics.Bitmap bitmap, String guid) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                return new Bitmap(bitmap, guid);
            }

            @Override // com.cccis.framework.core.android.objectModel.Resource
            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Bitmap)) {
                    return false;
                }
                Bitmap bitmap = (Bitmap) other;
                return Intrinsics.areEqual(this.bitmap, bitmap.bitmap) && Intrinsics.areEqual(this.guid, bitmap.guid);
            }

            @Override // com.cccis.framework.core.android.objectModel.Resource
            public int hashCode() {
                int iHashCode = this.bitmap.hashCode() * 31;
                String str = this.guid;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Bitmap(bitmap=" + this.bitmap + ", guid=" + this.guid + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Bitmap(android.graphics.Bitmap bitmap, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                this.bitmap = bitmap;
                this.guid = str;
            }

            public final android.graphics.Bitmap getBitmap() {
                return this.bitmap;
            }

            public final String getGuid() {
                return this.guid;
            }
        }
    }

    private Resource() {
    }

    /* JADX INFO: compiled from: Resource.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/Resource$Url;", "Lcom/cccis/framework/core/android/objectModel/Resource;", ImagesContract.URL, "", "guid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getGuid", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Url extends Resource {
        private final String guid;
        private final String url;

        public static /* synthetic */ Url copy$default(Url url, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = url.url;
            }
            if ((i & 2) != 0) {
                str2 = url.guid;
            }
            return url.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuid() {
            return this.guid;
        }

        public final Url copy(String url, String guid) {
            return new Url(url, guid);
        }

        @Override // com.cccis.framework.core.android.objectModel.Resource
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Url)) {
                return false;
            }
            Url url = (Url) other;
            return Intrinsics.areEqual(this.url, url.url) && Intrinsics.areEqual(this.guid, url.guid);
        }

        @Override // com.cccis.framework.core.android.objectModel.Resource
        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.guid;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Url(url=" + this.url + ", guid=" + this.guid + ")";
        }

        public Url(String str, String str2) {
            super(null);
            this.url = str;
            this.guid = str2;
        }

        public final String getGuid() {
            return this.guid;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, getClass())) {
            return false;
        }
        if ((other instanceof Platform.Id) || (other instanceof Platform.Drawable) || (other instanceof Platform.Bitmap) || (other instanceof Url)) {
            return super.equals(other);
        }
        return false;
    }

    public int hashCode() {
        return getClass().hashCode();
    }
}
