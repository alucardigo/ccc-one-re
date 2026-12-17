package org.tensorflow.lite.support.metadata.schema;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public final class BertTokenizerOptions extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_23_5_26();
    }

    public static BertTokenizerOptions getRootAsBertTokenizerOptions(ByteBuffer byteBuffer) {
        return getRootAsBertTokenizerOptions(byteBuffer, new BertTokenizerOptions());
    }

    public static BertTokenizerOptions getRootAsBertTokenizerOptions(ByteBuffer byteBuffer, BertTokenizerOptions bertTokenizerOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bertTokenizerOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public BertTokenizerOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public AssociatedFile vocabFile(int i) {
        return vocabFile(new AssociatedFile(), i);
    }

    public AssociatedFile vocabFile(AssociatedFile associatedFile, int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return associatedFile.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public int vocabFileLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssociatedFile.Vector vocabFileVector() {
        return vocabFileVector(new AssociatedFile.Vector());
    }

    public AssociatedFile.Vector vocabFileVector(AssociatedFile.Vector vector) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public static int createBertTokenizerOptions(FlatBufferBuilder flatBufferBuilder, int i) {
        flatBufferBuilder.startTable(1);
        addVocabFile(flatBufferBuilder, i);
        return endBertTokenizerOptions(flatBufferBuilder);
    }

    public static void startBertTokenizerOptions(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(1);
    }

    public static void addVocabFile(FlatBufferBuilder flatBufferBuilder, int i) {
        flatBufferBuilder.addOffset(0, i, 0);
    }

    public static int createVocabFileVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static void startVocabFileVector(FlatBufferBuilder flatBufferBuilder, int i) {
        flatBufferBuilder.startVector(4, i, 4);
    }

    public static int endBertTokenizerOptions(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static final class Vector extends BaseVector {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public BertTokenizerOptions get(int i) {
            return get(new BertTokenizerOptions(), i);
        }

        public BertTokenizerOptions get(BertTokenizerOptions bertTokenizerOptions, int i) {
            return bertTokenizerOptions.__assign(BertTokenizerOptions.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public BertTokenizerOptionsT unpack() {
        BertTokenizerOptionsT bertTokenizerOptionsT = new BertTokenizerOptionsT();
        unpackTo(bertTokenizerOptionsT);
        return bertTokenizerOptionsT;
    }

    public void unpackTo(BertTokenizerOptionsT bertTokenizerOptionsT) {
        AssociatedFileT[] associatedFileTArr = new AssociatedFileT[vocabFileLength()];
        for (int i = 0; i < vocabFileLength(); i++) {
            associatedFileTArr[i] = vocabFile(i) != null ? vocabFile(i).unpack() : null;
        }
        bertTokenizerOptionsT.setVocabFile(associatedFileTArr);
    }

    public static int pack(FlatBufferBuilder flatBufferBuilder, BertTokenizerOptionsT bertTokenizerOptionsT) {
        int iCreateVocabFileVector = 0;
        if (bertTokenizerOptionsT == null) {
            return 0;
        }
        if (bertTokenizerOptionsT.getVocabFile() != null) {
            int[] iArr = new int[bertTokenizerOptionsT.getVocabFile().length];
            AssociatedFileT[] vocabFile = bertTokenizerOptionsT.getVocabFile();
            int length = vocabFile.length;
            int i = 0;
            while (iCreateVocabFileVector < length) {
                iArr[i] = AssociatedFile.pack(flatBufferBuilder, vocabFile[iCreateVocabFileVector]);
                i++;
                iCreateVocabFileVector++;
            }
            iCreateVocabFileVector = createVocabFileVector(flatBufferBuilder, iArr);
        }
        return createBertTokenizerOptions(flatBufferBuilder, iCreateVocabFileVector);
    }
}
