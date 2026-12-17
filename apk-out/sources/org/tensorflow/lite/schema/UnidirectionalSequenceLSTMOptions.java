package org.tensorflow.lite.schema;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public final class UnidirectionalSequenceLSTMOptions extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_23_5_26();
    }

    public static UnidirectionalSequenceLSTMOptions getRootAsUnidirectionalSequenceLSTMOptions(ByteBuffer byteBuffer) {
        return getRootAsUnidirectionalSequenceLSTMOptions(byteBuffer, new UnidirectionalSequenceLSTMOptions());
    }

    public static UnidirectionalSequenceLSTMOptions getRootAsUnidirectionalSequenceLSTMOptions(ByteBuffer byteBuffer, UnidirectionalSequenceLSTMOptions unidirectionalSequenceLSTMOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return unidirectionalSequenceLSTMOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public UnidirectionalSequenceLSTMOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public byte fusedActivationFunction() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public float cellClip() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public float projClip() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getFloat(i__offset + this.bb_pos);
        }
        return 0.0f;
    }

    public boolean timeMajor() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean asymmetricQuantizeInputs() {
        int i__offset = __offset(12);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public boolean diagonalRecurrentTensors() {
        int i__offset = __offset(14);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public static int createUnidirectionalSequenceLSTMOptions(FlatBufferBuilder flatBufferBuilder, byte b, float f, float f2, boolean z, boolean z2, boolean z3) {
        flatBufferBuilder.startTable(6);
        addProjClip(flatBufferBuilder, f2);
        addCellClip(flatBufferBuilder, f);
        addDiagonalRecurrentTensors(flatBufferBuilder, z3);
        addAsymmetricQuantizeInputs(flatBufferBuilder, z2);
        addTimeMajor(flatBufferBuilder, z);
        addFusedActivationFunction(flatBufferBuilder, b);
        return endUnidirectionalSequenceLSTMOptions(flatBufferBuilder);
    }

    public static void startUnidirectionalSequenceLSTMOptions(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(6);
    }

    public static void addFusedActivationFunction(FlatBufferBuilder flatBufferBuilder, byte b) {
        flatBufferBuilder.addByte(0, b, 0);
    }

    public static void addCellClip(FlatBufferBuilder flatBufferBuilder, float f) {
        flatBufferBuilder.addFloat(1, f, 0.0d);
    }

    public static void addProjClip(FlatBufferBuilder flatBufferBuilder, float f) {
        flatBufferBuilder.addFloat(2, f, 0.0d);
    }

    public static void addTimeMajor(FlatBufferBuilder flatBufferBuilder, boolean z) {
        flatBufferBuilder.addBoolean(3, z, false);
    }

    public static void addAsymmetricQuantizeInputs(FlatBufferBuilder flatBufferBuilder, boolean z) {
        flatBufferBuilder.addBoolean(4, z, false);
    }

    public static void addDiagonalRecurrentTensors(FlatBufferBuilder flatBufferBuilder, boolean z) {
        flatBufferBuilder.addBoolean(5, z, false);
    }

    public static int endUnidirectionalSequenceLSTMOptions(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public UnidirectionalSequenceLSTMOptions get(int i) {
            return get(new UnidirectionalSequenceLSTMOptions(), i);
        }

        public UnidirectionalSequenceLSTMOptions get(UnidirectionalSequenceLSTMOptions unidirectionalSequenceLSTMOptions, int i) {
            return unidirectionalSequenceLSTMOptions.__assign(UnidirectionalSequenceLSTMOptions.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public UnidirectionalSequenceLSTMOptionsT unpack() {
        UnidirectionalSequenceLSTMOptionsT unidirectionalSequenceLSTMOptionsT = new UnidirectionalSequenceLSTMOptionsT();
        unpackTo(unidirectionalSequenceLSTMOptionsT);
        return unidirectionalSequenceLSTMOptionsT;
    }

    public void unpackTo(UnidirectionalSequenceLSTMOptionsT unidirectionalSequenceLSTMOptionsT) {
        unidirectionalSequenceLSTMOptionsT.setFusedActivationFunction(fusedActivationFunction());
        unidirectionalSequenceLSTMOptionsT.setCellClip(cellClip());
        unidirectionalSequenceLSTMOptionsT.setProjClip(projClip());
        unidirectionalSequenceLSTMOptionsT.setTimeMajor(timeMajor());
        unidirectionalSequenceLSTMOptionsT.setAsymmetricQuantizeInputs(asymmetricQuantizeInputs());
        unidirectionalSequenceLSTMOptionsT.setDiagonalRecurrentTensors(diagonalRecurrentTensors());
    }

    public static int pack(FlatBufferBuilder flatBufferBuilder, UnidirectionalSequenceLSTMOptionsT unidirectionalSequenceLSTMOptionsT) {
        if (unidirectionalSequenceLSTMOptionsT == null) {
            return 0;
        }
        return createUnidirectionalSequenceLSTMOptions(flatBufferBuilder, unidirectionalSequenceLSTMOptionsT.getFusedActivationFunction(), unidirectionalSequenceLSTMOptionsT.getCellClip(), unidirectionalSequenceLSTMOptionsT.getProjClip(), unidirectionalSequenceLSTMOptionsT.getTimeMajor(), unidirectionalSequenceLSTMOptionsT.getAsymmetricQuantizeInputs(), unidirectionalSequenceLSTMOptionsT.getDiagonalRecurrentTensors());
    }
}
