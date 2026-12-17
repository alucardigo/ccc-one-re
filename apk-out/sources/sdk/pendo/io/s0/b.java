package sdk.pendo.io.s0;

import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes10.dex */
class b {
    private static final sdk.pendo.io.v4.a a;
    private static Class<c> b;

    static {
        sdk.pendo.io.v4.a aVarA = sdk.pendo.io.v4.b.a((Class<?>) b.class);
        a = aVarA;
        String property = System.getProperty("external.sdk.pendo.io.jose4j.jwe.kdf.ConcatenationKeyDerivationFunctionWithSha256");
        if (property != null) {
            try {
                Class cls = Class.forName(property);
                b = cls;
                c cVar = (c) cls.newInstance();
                cVar.a(new byte[]{BuiltinOptions.BitcastOptions, -81, BuiltinOptions.PadV2Options, 14, -71, -72, -84, BuiltinOptions.LeakyReluOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.RangeOptions, -52, -39, BuiltinOptions.ResizeNearestNeighborOptions, -58, BuiltinOptions.MirrorPadOptions, -83}, 512, new byte[8]);
                aVarA.a("Using custom ConcatenationKeyDerivationFunctionWithSha256 implementation: " + cVar.getClass());
            } catch (Throwable th) {
                b = null;
                a.a("Using jose4j's concatenation key derivation function implementation because of problems with " + property, th);
            }
        }
    }

    b() {
    }

    static c a(String str) {
        Class<c> cls = b;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                a.a("Unable to create new instance of " + b, (Throwable) e);
            }
        }
        return new a("SHA-256", str);
    }
}
