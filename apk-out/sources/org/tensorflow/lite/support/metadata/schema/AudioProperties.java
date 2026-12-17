package org.tensorflow.lite.support.metadata.schema;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public final class AudioProperties extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_23_5_26();
    }

    public static AudioProperties getRootAsAudioProperties(ByteBuffer byteBuffer) {
        return getRootAsAudioProperties(byteBuffer, new AudioProperties());
    }

    public static AudioProperties getRootAsAudioProperties(ByteBuffer byteBuffer, AudioProperties audioProperties) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return audioProperties.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public AudioProperties __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public long sampleRate() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public long channels() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public static int createAudioProperties(FlatBufferBuilder flatBufferBuilder, long j, long j2) {
        flatBufferBuilder.startTable(2);
        addChannels(flatBufferBuilder, j2);
        addSampleRate(flatBufferBuilder, j);
        return endAudioProperties(flatBufferBuilder);
    }

    public static void startAudioProperties(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(2);
    }

    public static void addSampleRate(FlatBufferBuilder flatBufferBuilder, long j) {
        flatBufferBuilder.addInt(0, (int) j, 0);
    }

    public static void addChannels(FlatBufferBuilder flatBufferBuilder, long j) {
        flatBufferBuilder.addInt(1, (int) j, 0);
    }

    public static int endAudioProperties(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AudioProperties get(int i) {
            return get(new AudioProperties(), i);
        }

        public AudioProperties get(AudioProperties audioProperties, int i) {
            return audioProperties.__assign(AudioProperties.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public AudioPropertiesT unpack() {
        AudioPropertiesT audioPropertiesT = new AudioPropertiesT();
        unpackTo(audioPropertiesT);
        return audioPropertiesT;
    }

    public void unpackTo(AudioPropertiesT audioPropertiesT) {
        audioPropertiesT.setSampleRate(sampleRate());
        audioPropertiesT.setChannels(channels());
    }

    public static int pack(FlatBufferBuilder flatBufferBuilder, AudioPropertiesT audioPropertiesT) {
        if (audioPropertiesT == null) {
            return 0;
        }
        return createAudioProperties(flatBufferBuilder, audioPropertiesT.getSampleRate(), audioPropertiesT.getChannels());
    }
}
