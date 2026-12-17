package com.google.android.gms.internal.firebase_ml;

import androidx.collection.SieveCacheKt;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzim extends zzip {
    private static final byte[] zzafi = {13, 10};
    private static final byte[] zzafj = {BuiltinOptions.FloorDivOptions, BuiltinOptions.SquareOptions, BuiltinOptions.ZerosLikeOptions, BuiltinOptions.FillOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.BidirectionalSequenceRNNOptions, BuiltinOptions.UnidirectionalSequenceLSTMOptions, BuiltinOptions.FloorModOptions, BuiltinOptions.RangeOptions, BuiltinOptions.ResizeNearestNeighborOptions, BuiltinOptions.LeakyReluOptions, BuiltinOptions.SquaredDifferenceOptions, BuiltinOptions.MirrorPadOptions, BuiltinOptions.AbsOptions, BuiltinOptions.SplitVOptions, BuiltinOptions.UniqueOptions, BuiltinOptions.ReverseV2Options, BuiltinOptions.AddNOptions, BuiltinOptions.GatherNdOptions, BuiltinOptions.CosOptions, BuiltinOptions.WhereOptions, BuiltinOptions.RankOptions, BuiltinOptions.ReverseSequenceOptions, BuiltinOptions.MatrixDiagOptions, BuiltinOptions.QuantizeOptions, BuiltinOptions.MatrixSetDiagOptions, BuiltinOptions.ScatterNdOptions, BuiltinOptions.SelectV2Options, BuiltinOptions.DensifyOptions, BuiltinOptions.SegmentSumOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.CumsumOptions, BuiltinOptions.CallOnceOptions, BuiltinOptions.BroadcastToOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.Conv3DOptions, BuiltinOptions.HashtableOptions, BuiltinOptions.HashtableFindOptions, BuiltinOptions.HashtableImportOptions, BuiltinOptions.HashtableSizeOptions, BuiltinOptions.VarHandleOptions, BuiltinOptions.ReadVariableOptions, BuiltinOptions.AssignVariableOptions, BuiltinOptions.RandomOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.GeluOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.UnsortedSegmentProdOptions, BuiltinOptions.UnsortedSegmentMaxOptions, BuiltinOptions.UnsortedSegmentMinOptions, BuiltinOptions.UnsortedSegmentSumOptions, BuiltinOptions.ATan2Options, BuiltinOptions.SliceOptions, BuiltinOptions.TransposeConvOptions, BuiltinOptions.SparseToDenseOptions, BuiltinOptions.TileOptions, BuiltinOptions.ExpandDimsOptions, BuiltinOptions.EqualOptions, BuiltinOptions.NotEqualOptions, BuiltinOptions.ShapeOptions, BuiltinOptions.PowOptions, BuiltinOptions.ArgMinOptions, BuiltinOptions.PadV2Options, BuiltinOptions.SelectOptions};
    private static final byte[] zzafk = {BuiltinOptions.FloorDivOptions, BuiltinOptions.SquareOptions, BuiltinOptions.ZerosLikeOptions, BuiltinOptions.FillOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.BidirectionalSequenceRNNOptions, BuiltinOptions.UnidirectionalSequenceLSTMOptions, BuiltinOptions.FloorModOptions, BuiltinOptions.RangeOptions, BuiltinOptions.ResizeNearestNeighborOptions, BuiltinOptions.LeakyReluOptions, BuiltinOptions.SquaredDifferenceOptions, BuiltinOptions.MirrorPadOptions, BuiltinOptions.AbsOptions, BuiltinOptions.SplitVOptions, BuiltinOptions.UniqueOptions, BuiltinOptions.ReverseV2Options, BuiltinOptions.AddNOptions, BuiltinOptions.GatherNdOptions, BuiltinOptions.CosOptions, BuiltinOptions.WhereOptions, BuiltinOptions.RankOptions, BuiltinOptions.ReverseSequenceOptions, BuiltinOptions.MatrixDiagOptions, BuiltinOptions.QuantizeOptions, BuiltinOptions.MatrixSetDiagOptions, BuiltinOptions.ScatterNdOptions, BuiltinOptions.SelectV2Options, BuiltinOptions.DensifyOptions, BuiltinOptions.SegmentSumOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.CumsumOptions, BuiltinOptions.CallOnceOptions, BuiltinOptions.BroadcastToOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.Conv3DOptions, BuiltinOptions.HashtableOptions, BuiltinOptions.HashtableFindOptions, BuiltinOptions.HashtableImportOptions, BuiltinOptions.HashtableSizeOptions, BuiltinOptions.VarHandleOptions, BuiltinOptions.ReadVariableOptions, BuiltinOptions.AssignVariableOptions, BuiltinOptions.RandomOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.GeluOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.UnsortedSegmentProdOptions, BuiltinOptions.UnsortedSegmentMaxOptions, BuiltinOptions.UnsortedSegmentMinOptions, BuiltinOptions.UnsortedSegmentSumOptions, BuiltinOptions.ATan2Options, BuiltinOptions.SliceOptions, BuiltinOptions.TransposeConvOptions, BuiltinOptions.SparseToDenseOptions, BuiltinOptions.TileOptions, BuiltinOptions.ExpandDimsOptions, BuiltinOptions.EqualOptions, BuiltinOptions.NotEqualOptions, BuiltinOptions.ShapeOptions, BuiltinOptions.PowOptions, BuiltinOptions.ArgMinOptions, BuiltinOptions.GreaterEqualOptions, BuiltinOptions.NonMaxSuppressionV4Options};
    private static final byte[] zzafl = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, BuiltinOptions.LogicalAndOptions, -1, BuiltinOptions.LogicalAndOptions, -1, 63, BuiltinOptions.ExpandDimsOptions, BuiltinOptions.EqualOptions, BuiltinOptions.NotEqualOptions, BuiltinOptions.ShapeOptions, BuiltinOptions.PowOptions, BuiltinOptions.ArgMinOptions, BuiltinOptions.FakeQuantOptions, BuiltinOptions.PackOptions, BuiltinOptions.LogicalOrOptions, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, BuiltinOptions.ExpOptions, BuiltinOptions.TopKV2Options, BuiltinOptions.SplitOptions, BuiltinOptions.LogSoftmaxOptions, BuiltinOptions.CastOptions, BuiltinOptions.DequantizeOptions, BuiltinOptions.MaximumMinimumOptions, BuiltinOptions.ArgMaxOptions, BuiltinOptions.LessOptions, BuiltinOptions.NegOptions, BuiltinOptions.PadV2Options, BuiltinOptions.GreaterOptions, BuiltinOptions.GreaterEqualOptions, BuiltinOptions.LessEqualOptions, BuiltinOptions.SelectOptions, BuiltinOptions.SliceOptions, BuiltinOptions.TransposeConvOptions, BuiltinOptions.SparseToDenseOptions, BuiltinOptions.TileOptions};
    private final byte[] zzafm;
    private final byte[] zzafn;
    private final byte[] zzafo;
    private final int zzafp;
    private final int zzafq;

    public zzim() {
        this(0);
    }

    private zzim(int i) {
        this(0, zzafi);
    }

    private zzim(int i, byte[] bArr) {
        this(0, bArr, false);
    }

    private zzim(int i, byte[] bArr, boolean z) {
        super(3, 4, i, bArr == null ? 0 : bArr.length);
        this.zzafn = zzafl;
        if (bArr != null) {
            if (bArr != null) {
                for (byte b : bArr) {
                    if (this.zzafw == b || zza(b)) {
                        throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + zzir.zzd(bArr) + "]");
                    }
                }
            }
            if (i > 0) {
                this.zzafq = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.zzafo = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.zzafq = 4;
                this.zzafo = null;
            }
        } else {
            this.zzafq = 4;
            this.zzafo = null;
        }
        this.zzafp = this.zzafq - 1;
        this.zzafm = z ? zzafk : zzafj;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzip
    final void zza(byte[] bArr, int i, int i2, zzio zzioVar) {
        if (zzioVar.eof) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                byte[] bArrZza = zza(this.zzafq, zzioVar);
                zzioVar.zzafu = (zzioVar.zzafu + 1) % 3;
                int i4 = i + 1;
                int i5 = bArr[i];
                if (i5 < 0) {
                    i5 += 256;
                }
                zzioVar.zzafr = (zzioVar.zzafr << 8) + i5;
                if (zzioVar.zzafu == 0) {
                    int i6 = zzioVar.pos;
                    zzioVar.pos = i6 + 1;
                    bArrZza[i6] = this.zzafm[(zzioVar.zzafr >> 18) & 63];
                    int i7 = zzioVar.pos;
                    zzioVar.pos = i7 + 1;
                    bArrZza[i7] = this.zzafm[(zzioVar.zzafr >> 12) & 63];
                    int i8 = zzioVar.pos;
                    zzioVar.pos = i8 + 1;
                    bArrZza[i8] = this.zzafm[(zzioVar.zzafr >> 6) & 63];
                    int i9 = zzioVar.pos;
                    zzioVar.pos = i9 + 1;
                    bArrZza[i9] = this.zzafm[zzioVar.zzafr & 63];
                    zzioVar.zzaft += 4;
                    if (this.zzafz > 0 && this.zzafz <= zzioVar.zzaft) {
                        System.arraycopy(this.zzafo, 0, bArrZza, zzioVar.pos, this.zzafo.length);
                        zzioVar.pos += this.zzafo.length;
                        zzioVar.zzaft = 0;
                    }
                }
                i3++;
                i = i4;
            }
            return;
        }
        zzioVar.eof = true;
        if (zzioVar.zzafu == 0 && this.zzafz == 0) {
            return;
        }
        byte[] bArrZza2 = zza(this.zzafq, zzioVar);
        int i10 = zzioVar.pos;
        int i11 = zzioVar.zzafu;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = zzioVar.pos;
                zzioVar.pos = i12 + 1;
                bArrZza2[i12] = this.zzafm[(zzioVar.zzafr >> 2) & 63];
                int i13 = zzioVar.pos;
                zzioVar.pos = i13 + 1;
                bArrZza2[i13] = this.zzafm[(zzioVar.zzafr << 4) & 63];
                if (this.zzafm == zzafj) {
                    int i14 = zzioVar.pos;
                    zzioVar.pos = i14 + 1;
                    bArrZza2[i14] = this.zzafw;
                    int i15 = zzioVar.pos;
                    zzioVar.pos = i15 + 1;
                    bArrZza2[i15] = this.zzafw;
                }
            } else if (i11 == 2) {
                int i16 = zzioVar.pos;
                zzioVar.pos = i16 + 1;
                bArrZza2[i16] = this.zzafm[(zzioVar.zzafr >> 10) & 63];
                int i17 = zzioVar.pos;
                zzioVar.pos = i17 + 1;
                bArrZza2[i17] = this.zzafm[(zzioVar.zzafr >> 4) & 63];
                int i18 = zzioVar.pos;
                zzioVar.pos = i18 + 1;
                bArrZza2[i18] = this.zzafm[(zzioVar.zzafr << 2) & 63];
                if (this.zzafm == zzafj) {
                    int i19 = zzioVar.pos;
                    zzioVar.pos = i19 + 1;
                    bArrZza2[i19] = this.zzafw;
                }
            } else {
                throw new IllegalStateException("Impossible modulus " + zzioVar.zzafu);
            }
        }
        zzioVar.zzaft += zzioVar.pos - i10;
        if (this.zzafz <= 0 || zzioVar.zzaft <= 0) {
            return;
        }
        System.arraycopy(this.zzafo, 0, bArrZza2, zzioVar.pos, this.zzafo.length);
        zzioVar.pos += this.zzafo.length;
    }

    public static String zzb(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            zzim zzimVar = new zzim(0, zzafi, true);
            long jZzc = zzimVar.zzc(bArr);
            if (jZzc > SieveCacheKt.NodeLinkMask) {
                throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + jZzc + ") than the specified maximum size of 2147483647");
            }
            if (bArr != null && bArr.length != 0) {
                zzio zzioVar = new zzio();
                zzimVar.zza(bArr, 0, bArr.length, zzioVar);
                zzimVar.zza(bArr, 0, -1, zzioVar);
                int i = zzioVar.pos - zzioVar.zzafs;
                byte[] bArr2 = new byte[i];
                if (zzioVar.buffer != null) {
                    int iMin = Math.min(zzioVar.buffer != null ? zzioVar.pos - zzioVar.zzafs : 0, i);
                    System.arraycopy(zzioVar.buffer, zzioVar.zzafs, bArr2, 0, iMin);
                    zzioVar.zzafs += iMin;
                    if (zzioVar.zzafs >= zzioVar.pos) {
                        zzioVar.buffer = null;
                    }
                } else {
                    boolean z = zzioVar.eof;
                }
                bArr = bArr2;
            }
        }
        return zzir.zzd(bArr);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzip
    protected final boolean zza(byte b) {
        if (b < 0) {
            return false;
        }
        byte[] bArr = this.zzafn;
        return b < bArr.length && bArr[b] != -1;
    }
}
