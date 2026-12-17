package sdk.pendo.io.l1;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c extends j {
    protected boolean c(String str, Object obj, g gVar) {
        if (obj != null) {
            if (gVar.d().e(obj)) {
                return true;
            }
            if (f()) {
                throw new sdk.pendo.io.d1.k(String.format("Filter: %s can only be applied to arrays. Current context is: %s", toString(), obj));
            }
            return false;
        }
        if (!f()) {
            return false;
        }
        throw new sdk.pendo.io.d1.k("The path " + str + " is null");
    }
}
