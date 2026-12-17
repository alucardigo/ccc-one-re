package sdk.pendo.io.y0;

import java.math.BigInteger;
import java.security.Key;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.XECPrivateKey;
import java.security.interfaces.XECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.NamedParameterSpec;
import java.util.Arrays;
import sdk.pendo.io.g.a$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes10.dex */
public class l extends i {
    private static final BigInteger c = new BigInteger("57896044618658097711785492504343953926634992332820282019728792003956564819949");
    private static final BigInteger d = new BigInteger("726838724295606890549323807888004534353641360687318060281490199180612328166730772686396383698676545930088884461843637361053498018365439");

    public l(String str, SecureRandom secureRandom) {
        super(str, secureRandom);
    }

    public static boolean b(Key key) {
        try {
            return a$$ExternalSyntheticApiModelOutline0.m$1(key);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    @Override // sdk.pendo.io.y0.g
    String a() {
        return "XDH";
    }

    @Override // sdk.pendo.io.y0.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public XECPrivateKey a(byte[] bArr, String str) throws sdk.pendo.io.a1.g {
        try {
            return a$$ExternalSyntheticApiModelOutline0.m14086m((Object) b().generatePrivate(a$$ExternalSyntheticApiModelOutline0.m((AlgorithmParameterSpec) a(str), bArr)));
        } catch (InvalidKeySpecException e) {
            throw new sdk.pendo.io.a1.g("Invalid key spec: " + e, e);
        }
    }

    @Override // sdk.pendo.io.y0.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public XECPublicKey b(byte[] bArr, String str) throws sdk.pendo.io.a1.g {
        NamedParameterSpec namedParameterSpecA = a(str);
        byte[] bArrD = sdk.pendo.io.a1.a.d(bArr);
        int i = ("X25519".equals(str) ? 255 : 448) % 8;
        if (i != 0) {
            bArrD[0] = (byte) (((1 << i) - 1) & bArrD[0]);
        }
        try {
            return a$$ExternalSyntheticApiModelOutline0.m14087m((Object) b().generatePublic(a$$ExternalSyntheticApiModelOutline0.m(namedParameterSpecA, new BigInteger(1, bArrD))));
        } catch (InvalidKeySpecException e) {
            throw new sdk.pendo.io.a1.g("Invalid key spec: " + e, e);
        }
    }

    @Override // sdk.pendo.io.y0.i
    public byte[] a(PrivateKey privateKey) {
        return (byte[]) a$$ExternalSyntheticApiModelOutline0.m14086m((Object) privateKey).getScalar().orElse(sdk.pendo.io.a1.a.a);
    }

    @Override // sdk.pendo.io.y0.i
    public byte[] a(Key key) {
        XECPublicKey xECPublicKeyM14087m = a$$ExternalSyntheticApiModelOutline0.m14087m((Object) key);
        BigInteger u = xECPublicKeyM14087m.getU();
        boolean zEquals = "X25519".equals(a$$ExternalSyntheticApiModelOutline0.m14089m((Object) xECPublicKeyM14087m.getParams()).getName());
        byte[] bArrD = sdk.pendo.io.a1.a.d(u.mod(zEquals ? c : d).toByteArray());
        int i = zEquals ? 32 : 57;
        return bArrD.length != i ? Arrays.copyOf(bArrD, i) : bArrD;
    }
}
