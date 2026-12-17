package external.sdk.pendo.io.daimajia.back;

import external.sdk.pendo.io.daimajia.BaseEasingMethod;

/* JADX INFO: loaded from: classes9.dex */
public class BackEaseInOut extends BaseEasingMethod {
    private float s;

    public BackEaseInOut(float f) {
        super(f);
        this.s = 1.70158f;
    }

    @Override // external.sdk.pendo.io.daimajia.BaseEasingMethod
    public Float calculate(float f, float f2, float f3, float f4) {
        float f5;
        float f6 = f / (f4 / 2.0f);
        float f7 = this.s;
        float f8 = f3 / 2.0f;
        if (f6 < 1.0f) {
            f5 = f8 * f6 * f6 * (((1.0f + f7) * f6) - f7);
        } else {
            float f9 = f6 - 2.0f;
            f5 = f8 * ((f9 * f9 * (((1.0f + f7) * f9) + f7)) + 2.0f);
        }
        return Float.valueOf(f5 + f2);
    }

    public BackEaseInOut(float f, float f2) {
        this(f);
        this.s = f2;
    }
}
