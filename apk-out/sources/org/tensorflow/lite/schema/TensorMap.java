package org.tensorflow.lite.schema;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public final class TensorMap extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_23_5_26();
    }

    public static TensorMap getRootAsTensorMap(ByteBuffer byteBuffer) {
        return getRootAsTensorMap(byteBuffer, new TensorMap());
    }

    public static TensorMap getRootAsTensorMap(ByteBuffer byteBuffer, TensorMap tensorMap) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return tensorMap.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public TensorMap __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public long tensorIndex() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public static int createTensorMap(FlatBufferBuilder flatBufferBuilder, int i, long j) {
        flatBufferBuilder.startTable(2);
        addTensorIndex(flatBufferBuilder, j);
        addName(flatBufferBuilder, i);
        return endTensorMap(flatBufferBuilder);
    }

    public static void startTensorMap(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(2);
    }

    public static void addName(FlatBufferBuilder flatBufferBuilder, int i) {
        flatBufferBuilder.addOffset(0, i, 0);
    }

    public static void addTensorIndex(FlatBufferBuilder flatBufferBuilder, long j) {
        flatBufferBuilder.addInt(1, (int) j, 0);
    }

    public static int endTensorMap(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TensorMap get(int i) {
            return get(new TensorMap(), i);
        }

        public TensorMap get(TensorMap tensorMap, int i) {
            return tensorMap.__assign(TensorMap.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public TensorMapT unpack() {
        TensorMapT tensorMapT = new TensorMapT();
        unpackTo(tensorMapT);
        return tensorMapT;
    }

    public void unpackTo(TensorMapT tensorMapT) {
        tensorMapT.setName(name());
        tensorMapT.setTensorIndex(tensorIndex());
    }

    public static int pack(FlatBufferBuilder flatBufferBuilder, TensorMapT tensorMapT) {
        if (tensorMapT == null) {
            return 0;
        }
        return createTensorMap(flatBufferBuilder, tensorMapT.getName() != null ? flatBufferBuilder.createString(tensorMapT.getName()) : 0, tensorMapT.getTensorIndex());
    }
}
