package sdk.pendo.io.g;

import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.util.CloseGuard;
import java.lang.invoke.MethodHandles;
import java.math.BigInteger;
import java.nio.file.attribute.FileAttributeView;
import java.security.interfaces.EdECPrivateKey;
import java.security.interfaces.EdECPublicKey;
import java.security.interfaces.XECPrivateKey;
import java.security.interfaces.XECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.EdECPoint;
import java.security.spec.EdECPrivateKeySpec;
import java.security.spec.EdECPublicKeySpec;
import java.security.spec.NamedParameterSpec;
import java.security.spec.XECPrivateKeySpec;
import java.security.spec.XECPublicKeySpec;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class a$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ AdaptiveIconDrawable m(Object obj) {
        return (AdaptiveIconDrawable) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ AnimatedImageDrawable m14074m(Object obj) {
        return (AnimatedImageDrawable) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ CloseGuard m14075m() {
        return new CloseGuard();
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CloseGuard m14076m(Object obj) {
        return (CloseGuard) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m14077m() {
        return FileAttributeView.class;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ MethodHandles.Lookup m14079m(Object obj) {
        return (MethodHandles.Lookup) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ FileAttributeView m14082m(Object obj) {
        return (FileAttributeView) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ EdECPrivateKey m14084m(Object obj) {
        return (EdECPrivateKey) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ EdECPublicKey m14085m(Object obj) {
        return (EdECPublicKey) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ XECPrivateKey m14086m(Object obj) {
        return (XECPrivateKey) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ XECPublicKey m14087m(Object obj) {
        return (XECPublicKey) obj;
    }

    public static /* synthetic */ EdECPoint m(boolean z, BigInteger bigInteger) {
        return new EdECPoint(z, bigInteger);
    }

    public static /* synthetic */ EdECPrivateKeySpec m(NamedParameterSpec namedParameterSpec, byte[] bArr) {
        return new EdECPrivateKeySpec(namedParameterSpec, bArr);
    }

    public static /* synthetic */ EdECPublicKeySpec m(NamedParameterSpec namedParameterSpec, EdECPoint edECPoint) {
        return new EdECPublicKeySpec(namedParameterSpec, edECPoint);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ NamedParameterSpec m14089m(Object obj) {
        return (NamedParameterSpec) obj;
    }

    public static /* synthetic */ NamedParameterSpec m(String str) {
        return new NamedParameterSpec(str);
    }

    public static /* synthetic */ XECPrivateKeySpec m(AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr) {
        return new XECPrivateKeySpec(algorithmParameterSpec, bArr);
    }

    public static /* synthetic */ XECPublicKeySpec m(AlgorithmParameterSpec algorithmParameterSpec, BigInteger bigInteger) {
        return new XECPublicKeySpec(algorithmParameterSpec, bigInteger);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m14091m() {
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m14094m(Object obj) {
        return obj instanceof AnimatedImageDrawable;
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return MethodHandles.Lookup.class;
    }

    public static /* bridge */ /* synthetic */ boolean m$1(Object obj) {
        return obj instanceof XECPrivateKey;
    }

    public static /* bridge */ /* synthetic */ Class m$2() {
        return EdECPublicKey.class;
    }
}
