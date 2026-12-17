package sdk.pendo.io.l7;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\f\u0003B\u0089\u0001\u0012\u0006\u0010\u001d\u001a\u00020\u0019\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b<\u0010=J\b\u0010\u0003\u001a\u00020\u0002H\u0002J@\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0006\u0010\f\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0002J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010'\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010)\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b(\u0010&R\u0019\u0010+\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b*\u0010&R\u0019\u0010-\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b,\u0010&R\u0019\u00100\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R\u0019\u00102\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b1\u0010&R\u0019\u00105\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b3\u0010$\u001a\u0004\b4\u0010&R\u0019\u00108\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010$\u001a\u0004\b7\u0010&R\u0019\u0010;\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b:\u0010&¨\u0006>"}, d2 = {"Lsdk/pendo/io/l7/g;", "", "", "b", "", "sx", "sy", "ex", "ey", "angleDeg", "w", "h", "a", "c", "e", "d", "", TypedValues.Custom.S_COLOR, "v", "f", "toString", "hashCode", "other", "", "equals", "Lsdk/pendo/io/l7/g$b;", "Lsdk/pendo/io/l7/g$b;", "getType", "()Lsdk/pendo/io/l7/g$b;", "type", "", "Lsdk/pendo/io/l7/g$a;", "Ljava/util/List;", "getStops", "()Ljava/util/List;", "stops", "Ljava/lang/Float;", "getStartX", "()Ljava/lang/Float;", "startX", "getStartY", "startY", "getEndX", "endX", "getEndY", "endY", "g", "getCenterX", "centerX", "getCenterY", "centerY", "i", "getRadius", "radius", "j", "getBoxWidth", "boxWidth", "k", "getBoxHeight", "boxHeight", "<init>", "(Lsdk/pendo/io/l7/g$b;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<a> stops;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Float startX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Float startY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Float endX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Float endY;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Float centerX;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Float centerY;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Float radius;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Float boxWidth;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Float boxHeight;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Lsdk/pendo/io/l7/g$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", TypedValues.Custom.S_COLOR, "", "b", "Ljava/lang/Float;", "()Ljava/lang/Float;", "position", "<init>", "(ILjava/lang/Float;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int color;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Float position;

        public a(int i, Float f) {
            this.color = i;
            this.position = f;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Float getPosition() {
            return this.position;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return this.color == aVar.color && Intrinsics.areEqual((Object) this.position, (Object) aVar.position);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.color) * 31;
            Float f = this.position;
            return iHashCode + (f == null ? 0 : f.hashCode());
        }

        public String toString() {
            return "Stop(color=" + this.color + ", position=" + this.position + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lsdk/pendo/io/l7/g$b;", "", "<init>", "(Ljava/lang/String;I)V", "LINEAR", "RADIAL", "SWEEP", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public enum b {
        LINEAR,
        RADIAL,
        SWEEP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(a());
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.RADIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.SWEEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsdk/pendo/io/l7/g$a;", "stop", "", "a", "(Lsdk/pendo/io/l7/g$a;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0})
    static final class d extends Lambda implements Function1<a, CharSequence> {
        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(a stop) {
            Intrinsics.checkNotNullParameter(stop, "stop");
            String strA = g.this.a(stop.getColor());
            if (stop.getPosition() == null) {
                return strA;
            }
            return strA + ServerSentEventKt.SPACE + g.this.a(stop.getPosition().floatValue() * 100.0f) + "%";
        }
    }

    public g(b type, List<a> stops, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stops, "stops");
        this.type = type;
        this.stops = stops;
        this.startX = f;
        this.startY = f2;
        this.endX = f3;
        this.endY = f4;
        this.centerX = f5;
        this.centerY = f6;
        this.radius = f7;
        this.boxWidth = f8;
        this.boxHeight = f9;
    }

    private final String b(float v) {
        return a(v) + "px";
    }

    private final String c() {
        String str;
        String str2;
        Float f = this.centerX;
        if (f == null || this.centerY == null) {
            str = "50% 50%";
        } else {
            str = b(f.floatValue()) + ServerSentEventKt.SPACE + b(this.centerY.floatValue());
        }
        Float f2 = this.radius;
        if (f2 == null || Float.isInfinite(f2.floatValue()) || Float.isNaN(f2.floatValue())) {
            str2 = "at " + str;
        } else {
            str2 = "circle " + b(f2.floatValue()) + " at " + str;
        }
        return "radial-gradient(" + str2 + ", " + d() + ")";
    }

    private final String d() {
        return CollectionsKt.joinToString$default(this.stops, ", ", null, null, 0, null, new d(), 30, null);
    }

    private final String e() {
        String str;
        Float f = this.centerX;
        if (f == null || this.centerY == null) {
            str = "50% 50%";
        } else {
            str = b(f.floatValue()) + ServerSentEventKt.SPACE + b(this.centerY.floatValue());
        }
        return "conic-gradient(from 90deg at " + str + ", " + d() + ")";
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof g)) {
            return false;
        }
        g gVar = (g) other;
        return this.type == gVar.type && Intrinsics.areEqual(this.stops, gVar.stops) && Intrinsics.areEqual((Object) this.startX, (Object) gVar.startX) && Intrinsics.areEqual((Object) this.startY, (Object) gVar.startY) && Intrinsics.areEqual((Object) this.endX, (Object) gVar.endX) && Intrinsics.areEqual((Object) this.endY, (Object) gVar.endY) && Intrinsics.areEqual((Object) this.centerX, (Object) gVar.centerX) && Intrinsics.areEqual((Object) this.centerY, (Object) gVar.centerY) && Intrinsics.areEqual((Object) this.radius, (Object) gVar.radius) && Intrinsics.areEqual((Object) this.boxWidth, (Object) gVar.boxWidth) && Intrinsics.areEqual((Object) this.boxHeight, (Object) gVar.boxHeight);
    }

    public final String f() {
        int i = c.a[this.type.ordinal()];
        if (i == 1) {
            return b();
        }
        if (i == 2) {
            return c();
        }
        if (i == 3) {
            return e();
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.stops.hashCode()) * 31;
        Float f = this.startX;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.startY;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.endX;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.endY;
        int iHashCode5 = (iHashCode4 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.centerX;
        int iHashCode6 = (iHashCode5 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.centerY;
        int iHashCode7 = (iHashCode6 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.radius;
        int iHashCode8 = (iHashCode7 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.boxWidth;
        int iHashCode9 = (iHashCode8 + (f8 == null ? 0 : f8.hashCode())) * 31;
        Float f9 = this.boxHeight;
        return iHashCode9 + (f9 != null ? f9.hashCode() : 0);
    }

    public String toString() {
        return "Gradient(type=" + this.type + ", stops=" + this.stops + ", startX=" + this.startX + ", startY=" + this.startY + ", endX=" + this.endX + ", endY=" + this.endY + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", radius=" + this.radius + ", boxWidth=" + this.boxWidth + ", boxHeight=" + this.boxHeight + ")";
    }

    public /* synthetic */ g(b bVar, List list, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, list, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : f2, (i & 16) != 0 ? null : f3, (i & 32) != 0 ? null : f4, (i & 64) != 0 ? null : f5, (i & 128) != 0 ? null : f6, (i & 256) != 0 ? null : f7, (i & 512) != 0 ? null : f8, (i & 1024) != 0 ? null : f9);
    }

    private final String b() {
        g gVar;
        String strD;
        Float f = this.startX;
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        Float f2 = this.startY;
        float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
        Float f3 = this.endX;
        float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
        Float f4 = this.endY;
        float fFloatValue4 = f4 != null ? f4.floatValue() : 0.0f;
        float degrees = (float) ((Math.toDegrees(Math.atan2(fFloatValue3 - fFloatValue, -(fFloatValue4 - fFloatValue2))) + 360.0d) % 360.0d);
        Float f5 = this.boxWidth;
        Float f6 = this.boxHeight;
        if (f5 == null || f6 == null || f5.floatValue() <= 0.0f || f6.floatValue() <= 0.0f) {
            gVar = this;
            strD = gVar.d();
        } else {
            float fFloatValue5 = f5.floatValue();
            float fFloatValue6 = f6.floatValue();
            gVar = this;
            strD = gVar.a(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, degrees, fFloatValue5, fFloatValue6);
        }
        return "linear-gradient(" + gVar.a(degrees) + "deg, " + strD + ")";
    }

    public final int a() {
        return ((a) CollectionsKt.first((List) this.stops)).getColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(float v) {
        int i = (int) v;
        if (v == i) {
            return String.valueOf(i);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(v)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    private final String a(float sx, float sy, float ex, float ey, float angleDeg, float w, float h) {
        double radians = Math.toRadians(angleDeg);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float fAbs = Math.abs(w * fSin) + Math.abs(h * fCos);
        if (fAbs <= 0.0f) {
            return d();
        }
        float f = w / 2.0f;
        float f2 = h / 2.0f;
        float f3 = fAbs / 2.0f;
        float f4 = -fCos;
        float f5 = ((((sx - f) * fSin) + ((sy - f2) * f4)) + f3) / fAbs;
        float f6 = (((((ex - f) * fSin) + ((ey - f2) * f4)) + f3) / fAbs) - f5;
        if (Math.abs(f6) < 1.0E-4f) {
            return d();
        }
        int size = this.stops.size();
        List<a> list = this.stops;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            a aVar = (a) obj;
            Float position = aVar.getPosition();
            arrayList.add(a(aVar.getColor()) + ServerSentEventKt.SPACE + a((((position != null ? position.floatValue() : size > 1 ? i / (size - 1) : 0.0f) * f6) + f5) * 100.0f) + "%");
            i = i2;
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(int color) {
        String str;
        int i = (color >>> 24) & 255;
        int i2 = (color >>> 16) & 255;
        int i3 = (color >>> 8) & 255;
        int i4 = color & 255;
        if (i < 255) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(Locale.ROOT, "#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i)}, 4));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(Locale.ROOT, "#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 3));
        }
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }
}
