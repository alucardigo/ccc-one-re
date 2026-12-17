package com.google.common.base;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
interface PatternCompiler {
    CommonPattern compile(String str);

    boolean isPcreLike();
}
