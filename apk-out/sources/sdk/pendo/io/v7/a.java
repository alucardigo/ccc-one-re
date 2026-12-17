package sdk.pendo.io.v7;

import android.graphics.Rect;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.m;
import sdk.pendo.io.l7.t;
import sdk.pendo.io.l7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.w7.g1;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/v7/a;", "Lsdk/pendo/io/v7/h;", "", "Lsdk/pendo/io/w7/g1$a;", "roots", "Lsdk/pendo/io/l7/t;", "privacyConfig", "Lsdk/pendo/io/l7/v;", "displayData", "Lsdk/pendo/io/z6/e;", "displayLayout", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a implements h {
    @Override // sdk.pendo.io.v7.h
    public List<Rect> a() {
        return h.a.a(this);
    }

    @Override // sdk.pendo.io.v7.h
    public void b() {
        h.a.b(this);
    }

    @Override // sdk.pendo.io.v7.h
    public List<w> a(List<? extends g1.a> list, m mVar, v vVar, sdk.pendo.io.z6.e eVar) {
        return h.a.a(this, list, mVar, vVar, eVar);
    }

    @Override // sdk.pendo.io.v7.h
    public List<w> a(List<? extends g1.a> roots, t privacyConfig, v displayData, sdk.pendo.io.z6.e displayLayout) {
        Intrinsics.checkNotNullParameter(roots, "roots");
        Intrinsics.checkNotNullParameter(privacyConfig, "privacyConfig");
        Intrinsics.checkNotNullParameter(displayData, "displayData");
        Intrinsics.checkNotNullParameter(displayLayout, "displayLayout");
        return CollectionsKt.emptyList();
    }
}
