package com.cccis.cccone.xrfmobile.core.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\nHÖ\u0081\u0004J\n\u0010)\u001a\u00020\bHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017¨\u0006*"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/configuration/BuildConfigInfo;", "", "isDebug", "", "isRelease", "isProd", "isQA", "versionName", "", "versionCode", "", "defaultEnvironment", "<init>", "(ZZZZLjava/lang/String;ILjava/lang/String;)V", "()Z", "setDebug", "(Z)V", "setRelease", "setProd", "setQA", "getVersionName", "()Ljava/lang/String;", "setVersionName", "(Ljava/lang/String;)V", "getVersionCode", "()I", "setVersionCode", "(I)V", "getDefaultEnvironment", "setDefaultEnvironment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BuildConfigInfo {
    private String defaultEnvironment;
    private boolean isDebug;
    private boolean isProd;
    private boolean isQA;
    private boolean isRelease;
    private int versionCode;
    private String versionName;

    public BuildConfigInfo() {
        this(false, false, false, false, null, 0, null, 127, null);
    }

    public static /* synthetic */ BuildConfigInfo copy$default(BuildConfigInfo buildConfigInfo, boolean z, boolean z2, boolean z3, boolean z4, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = buildConfigInfo.isDebug;
        }
        if ((i2 & 2) != 0) {
            z2 = buildConfigInfo.isRelease;
        }
        if ((i2 & 4) != 0) {
            z3 = buildConfigInfo.isProd;
        }
        if ((i2 & 8) != 0) {
            z4 = buildConfigInfo.isQA;
        }
        if ((i2 & 16) != 0) {
            str = buildConfigInfo.versionName;
        }
        if ((i2 & 32) != 0) {
            i = buildConfigInfo.versionCode;
        }
        if ((i2 & 64) != 0) {
            str2 = buildConfigInfo.defaultEnvironment;
        }
        int i3 = i;
        String str3 = str2;
        String str4 = str;
        boolean z5 = z3;
        return buildConfigInfo.copy(z, z2, z5, z4, str4, i3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDebug() {
        return this.isDebug;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRelease() {
        return this.isRelease;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsProd() {
        return this.isProd;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsQA() {
        return this.isQA;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDefaultEnvironment() {
        return this.defaultEnvironment;
    }

    public final BuildConfigInfo copy(boolean isDebug, boolean isRelease, boolean isProd, boolean isQA, String versionName, int versionCode, String defaultEnvironment) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(defaultEnvironment, "defaultEnvironment");
        return new BuildConfigInfo(isDebug, isRelease, isProd, isQA, versionName, versionCode, defaultEnvironment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildConfigInfo)) {
            return false;
        }
        BuildConfigInfo buildConfigInfo = (BuildConfigInfo) other;
        return this.isDebug == buildConfigInfo.isDebug && this.isRelease == buildConfigInfo.isRelease && this.isProd == buildConfigInfo.isProd && this.isQA == buildConfigInfo.isQA && Intrinsics.areEqual(this.versionName, buildConfigInfo.versionName) && this.versionCode == buildConfigInfo.versionCode && Intrinsics.areEqual(this.defaultEnvironment, buildConfigInfo.defaultEnvironment);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isDebug) * 31) + Boolean.hashCode(this.isRelease)) * 31) + Boolean.hashCode(this.isProd)) * 31) + Boolean.hashCode(this.isQA)) * 31) + this.versionName.hashCode()) * 31) + Integer.hashCode(this.versionCode)) * 31) + this.defaultEnvironment.hashCode();
    }

    public String toString() {
        return "BuildConfigInfo(isDebug=" + this.isDebug + ", isRelease=" + this.isRelease + ", isProd=" + this.isProd + ", isQA=" + this.isQA + ", versionName=" + this.versionName + ", versionCode=" + this.versionCode + ", defaultEnvironment=" + this.defaultEnvironment + ")";
    }

    public BuildConfigInfo(boolean z, boolean z2, boolean z3, boolean z4, String versionName, int i, String defaultEnvironment) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(defaultEnvironment, "defaultEnvironment");
        this.isDebug = z;
        this.isRelease = z2;
        this.isProd = z3;
        this.isQA = z4;
        this.versionName = versionName;
        this.versionCode = i;
        this.defaultEnvironment = defaultEnvironment;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public final void setDebug(boolean z) {
        this.isDebug = z;
    }

    public final boolean isRelease() {
        return this.isRelease;
    }

    public final void setRelease(boolean z) {
        this.isRelease = z;
    }

    public final boolean isProd() {
        return this.isProd;
    }

    public final void setProd(boolean z) {
        this.isProd = z;
    }

    public final boolean isQA() {
        return this.isQA;
    }

    public final void setQA(boolean z) {
        this.isQA = z;
    }

    public /* synthetic */ BuildConfigInfo(boolean z, boolean z2, boolean z3, boolean z4, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? "QA" : str2);
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final void setVersionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.versionName = str;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final void setVersionCode(int i) {
        this.versionCode = i;
    }

    public final String getDefaultEnvironment() {
        return this.defaultEnvironment;
    }

    public final void setDefaultEnvironment(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultEnvironment = str;
    }
}
