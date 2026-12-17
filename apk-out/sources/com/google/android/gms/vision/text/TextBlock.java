package com.google.android.gms.vision.text;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import com.google.android.gms.internal.vision.zzac;
import com.google.android.gms.internal.vision.zzw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.0.0 */
/* JADX INFO: loaded from: classes7.dex */
public class TextBlock implements Text {
    private Point[] cornerPoints;
    private zzac[] zzeb;
    private List<Line> zzec;
    private String zzed;
    private Rect zzee;

    TextBlock(SparseArray<zzac> sparseArray) {
        this.zzeb = new zzac[sparseArray.size()];
        int i = 0;
        while (true) {
            zzac[] zzacVarArr = this.zzeb;
            if (i >= zzacVarArr.length) {
                return;
            }
            zzacVarArr[i] = sparseArray.valueAt(i);
            i++;
        }
    }

    @Override // com.google.android.gms.vision.text.Text
    public String getLanguage() {
        String str = this.zzed;
        if (str != null) {
            return str;
        }
        HashMap map = new HashMap();
        for (zzac zzacVar : this.zzeb) {
            map.put(zzacVar.zzed, Integer.valueOf((map.containsKey(zzacVar.zzed) ? ((Integer) map.get(zzacVar.zzed)).intValue() : 0) + 1));
        }
        String str2 = (String) ((Map.Entry) Collections.max(map.entrySet(), new zza(this))).getKey();
        this.zzed = str2;
        if (str2 == null || str2.isEmpty()) {
            this.zzed = "und";
        }
        return this.zzed;
    }

    @Override // com.google.android.gms.vision.text.Text
    public String getValue() {
        if (this.zzeb.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(this.zzeb[0].zzem);
        for (int i = 1; i < this.zzeb.length; i++) {
            sb.append("\n");
            sb.append(this.zzeb[i].zzem);
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.vision.text.Text
    public Point[] getCornerPoints() {
        zzac[] zzacVarArr;
        if (this.cornerPoints == null) {
            int i = 0;
            if (this.zzeb.length == 0) {
                this.cornerPoints = new Point[0];
            } else {
                int iMax = Integer.MIN_VALUE;
                int i2 = 0;
                int iMin = Integer.MAX_VALUE;
                int iMin2 = Integer.MAX_VALUE;
                int iMax2 = Integer.MIN_VALUE;
                while (true) {
                    zzacVarArr = this.zzeb;
                    if (i2 >= zzacVarArr.length) {
                        break;
                    }
                    zzw zzwVar = zzacVarArr[i2].zzej;
                    zzw zzwVar2 = this.zzeb[i].zzej;
                    int i3 = -zzwVar2.left;
                    int i4 = -zzwVar2.top;
                    double dSin = Math.sin(Math.toRadians(zzwVar2.zzeh));
                    double dCos = Math.cos(Math.toRadians(zzwVar2.zzeh));
                    Point[] pointArr = new Point[4];
                    int i5 = i;
                    int i6 = i2;
                    Point point = new Point(zzwVar.left, zzwVar.top);
                    pointArr[i5] = point;
                    point.offset(i3, i4);
                    int i7 = (int) ((((double) pointArr[i5].x) * dCos) + (((double) pointArr[i5].y) * dSin));
                    int i8 = (int) ((((double) (-pointArr[i5].x)) * dSin) + (((double) pointArr[i5].y) * dCos));
                    pointArr[i5].x = i7;
                    pointArr[i5].y = i8;
                    pointArr[1] = new Point(zzwVar.width + i7, i8);
                    pointArr[2] = new Point(zzwVar.width + i7, zzwVar.height + i8);
                    pointArr[3] = new Point(i7, i8 + zzwVar.height);
                    for (int i9 = i5; i9 < 4; i9++) {
                        Point point2 = pointArr[i9];
                        iMin = Math.min(iMin, point2.x);
                        iMax = Math.max(iMax, point2.x);
                        iMin2 = Math.min(iMin2, point2.y);
                        iMax2 = Math.max(iMax2, point2.y);
                    }
                    i2 = i6 + 1;
                    i = i5;
                }
                int i10 = i;
                zzw zzwVar3 = zzacVarArr[i10].zzej;
                int i11 = zzwVar3.left;
                int i12 = zzwVar3.top;
                double dSin2 = Math.sin(Math.toRadians(zzwVar3.zzeh));
                double dCos2 = Math.cos(Math.toRadians(zzwVar3.zzeh));
                Point[] pointArr2 = {new Point(iMin, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(iMin, iMax2)};
                for (int i13 = i10; i13 < 4; i13++) {
                    int i14 = (int) ((((double) pointArr2[i13].x) * dCos2) - (((double) pointArr2[i13].y) * dSin2));
                    int i15 = (int) ((((double) pointArr2[i13].x) * dSin2) + (((double) pointArr2[i13].y) * dCos2));
                    pointArr2[i13].x = i14;
                    pointArr2[i13].y = i15;
                    pointArr2[i13].offset(i11, i12);
                }
                this.cornerPoints = pointArr2;
            }
        }
        return this.cornerPoints;
    }

    @Override // com.google.android.gms.vision.text.Text
    public List<? extends Text> getComponents() {
        if (this.zzeb.length == 0) {
            return new ArrayList(0);
        }
        if (this.zzec == null) {
            this.zzec = new ArrayList(this.zzeb.length);
            for (zzac zzacVar : this.zzeb) {
                this.zzec.add(new Line(zzacVar));
            }
        }
        return this.zzec;
    }

    @Override // com.google.android.gms.vision.text.Text
    public Rect getBoundingBox() {
        if (this.zzee == null) {
            this.zzee = zzc.zza(this);
        }
        return this.zzee;
    }
}
