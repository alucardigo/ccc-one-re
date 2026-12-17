package sdk.pendo.io.network.interfaces;

import sdk.pendo.io.e2.c0;
import sdk.pendo.io.k3.j;
import sdk.pendo.io.l4.r;
import sdk.pendo.io.models.InitModel;
import sdk.pendo.io.n4.o;
import sdk.pendo.io.n4.t;

/* JADX INFO: loaded from: classes10.dex */
public interface Init {
    @o("v2/devices/init")
    j<r<InitModel>> initSdk(@t("withContent") int i, @sdk.pendo.io.n4.a c0 c0Var);
}
