package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes10.dex */
public class TransposeConvOptionsT {
    private byte padding = 0;
    private int strideW = 0;
    private int strideH = 0;
    private byte fusedActivationFunction = 0;

    public byte getPadding() {
        return this.padding;
    }

    public void setPadding(byte b) {
        this.padding = b;
    }

    public int getStrideW() {
        return this.strideW;
    }

    public void setStrideW(int i) {
        this.strideW = i;
    }

    public int getStrideH() {
        return this.strideH;
    }

    public void setStrideH(int i) {
        this.strideH = i;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }
}
