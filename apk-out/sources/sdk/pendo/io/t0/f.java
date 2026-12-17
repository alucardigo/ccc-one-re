package sdk.pendo.io.t0;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;
import sdk.pendo.io.y0.j;

/* JADX INFO: loaded from: classes10.dex */
public class f extends e {
    public f(RSAPublicKey rSAPublicKey) {
        super(rSAPublicKey);
    }

    @Override // sdk.pendo.io.t0.e
    protected void a(Map<String, Object> map) {
        RSAPrivateKey rSAPrivateKeyI = i();
        if (rSAPrivateKeyI != null) {
            a(map, "d", rSAPrivateKeyI.getPrivateExponent());
            if (rSAPrivateKeyI instanceof RSAPrivateCrtKey) {
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKeyI;
                a(map, "p", rSAPrivateCrtKey.getPrimeP());
                a(map, "q", rSAPrivateCrtKey.getPrimeQ());
                a(map, "dp", rSAPrivateCrtKey.getPrimeExponentP());
                a(map, "dq", rSAPrivateCrtKey.getPrimeExponentQ());
                a(map, "qi", rSAPrivateCrtKey.getCrtCoefficient());
            }
        }
    }

    @Override // sdk.pendo.io.t0.e
    protected void b(Map<String, Object> map) {
        RSAPublicKey rSAPublicKeyJ = j();
        a(map, "n", rSAPublicKeyJ.getModulus());
        a(map, "e", rSAPublicKeyJ.getPublicExponent());
    }

    @Override // sdk.pendo.io.t0.b
    public String c() {
        return "RSA";
    }

    public RSAPrivateKey i() {
        return (RSAPrivateKey) this.h;
    }

    public RSAPublicKey j() {
        return (RSAPublicKey) this.f;
    }

    public f(Map<String, Object> map) {
        this(map, null);
    }

    public f(Map<String, Object> map, String str) {
        super(map, str);
        BigInteger bigIntegerB = b(map, "n", true);
        BigInteger bigIntegerB2 = b(map, "e", true);
        j jVar = new j(str, null);
        this.f = jVar.b(bigIntegerB, bigIntegerB2);
        e();
        if (map.containsKey("d")) {
            BigInteger bigIntegerB3 = b(map, "d", false);
            this.h = map.containsKey("p") ? jVar.a(bigIntegerB, bigIntegerB2, bigIntegerB3, b(map, "p", false), b(map, "q", false), b(map, "dp", false), b(map, "dq", false), b(map, "qi", false)) : jVar.a(bigIntegerB, bigIntegerB3);
        }
        a("n", "e", "d", "p", "q", "dp", "dq", "qi");
    }
}
