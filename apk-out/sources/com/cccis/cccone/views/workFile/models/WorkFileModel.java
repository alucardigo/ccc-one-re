package com.cccis.cccone.views.workFile.models;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.p002domainobjects.CentralReviewStatus;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.EstimateInfo;
import com.cccis.cccone.p002domainobjects.FileStatus;
import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopPhase;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.p002domainobjects.WorkfileDocument;
import com.cccis.cccone.p002domainobjects.workfile.assignmentFeature.AssignmentFeature;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.TotalLossPredictionResult;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bk\b\u0087\b\u0018\u0000 ¤\u00012\u00020\u0001:\u0002¤\u0001BÛ\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010!\u001a\u00020\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020\u001f\u0012\b\b\u0002\u0010#\u001a\u00020\u001f\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0011\u0012\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0011\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010:\u0012\u0006\u0010;\u001a\u00020\u001f\u0012\u0006\u0010<\u001a\u00020\u001f\u0012\u0006\u0010=\u001a\u00020\u001f¢\u0006\u0004\b>\u0010?J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0005HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010}\u001a\u00020\rHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u0010\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0003J\u0010\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011HÆ\u0003J\u0010\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011HÆ\u0003J\u0010\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u001fHÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010%HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010%HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010bJ\u0011\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010eJ\u0011\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010eJ\u0010\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020,0\u0011HÆ\u0003J\u0010\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020.0\u0011HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u000100HÆ\u0003J\u0011\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010eJ\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u000104HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010\u0099\u0001\u001a\u0004\u0018\u000108HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010:HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u001fHÆ\u0003Jî\u0003\u0010\u009e\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020\u001f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00112\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00112\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u00107\u001a\u0004\u0018\u0001082\n\b\u0002\u00109\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010;\u001a\u00020\u001f2\b\b\u0002\u0010<\u001a\u00020\u001f2\b\b\u0002\u0010=\u001a\u00020\u001fHÆ\u0001¢\u0006\u0003\u0010\u009f\u0001J\u0016\u0010 \u0001\u001a\u00020\u001f2\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010¢\u0001\u001a\u00020\u0005HÖ\u0081\u0004J\u000b\u0010£\u0001\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bH\u0010GR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bI\u0010GR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\bP\u0010OR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010OR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011¢\u0006\b\n\u0000\u001a\u0004\bR\u0010OR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011¢\u0006\b\n\u0000\u001a\u0004\bS\u0010OR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bV\u0010GR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010Y\u001a\u0004\bW\u0010XR\u0013\u0010 \u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010ER\u0011\u0010!\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010[R\u0011\u0010\"\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010[R\u0011\u0010#\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010[R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u0010&\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b_\u0010^R\u0013\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b`\u0010ER\u0015\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010c\u001a\u0004\ba\u0010bR\u0015\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010f\u001a\u0004\bd\u0010eR\u0015\u0010*\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010f\u001a\u0004\bg\u0010eR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0011¢\u0006\b\n\u0000\u001a\u0004\bh\u0010OR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0011¢\u0006\b\n\u0000\u001a\u0004\bi\u0010OR\u0013\u0010/\u001a\u0004\u0018\u000100¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0015\u00101\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010f\u001a\u0004\bl\u0010eR\u0013\u00102\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bm\u0010GR\u0013\u00103\u001a\u0004\u0018\u000104¢\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0013\u00105\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bp\u0010GR\u0015\u00106\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010Y\u001a\u0004\bq\u0010XR\u0013\u00107\u001a\u0004\u0018\u000108¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u00109\u001a\u0004\u0018\u00010:¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u0011\u0010;\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010[R\u0011\u0010<\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bv\u0010[R\u0011\u0010=\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010[¨\u0006¥\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "", "id", "", "repairFacilityID", "", "createdDateTime", "Ljava/util/Date;", "primaryPhotoGuid", "", "repairOrderNumber", "jobNumber", "claimInfo", "Lcom/cccis/cccone/domainobjects/Claim;", "estimateInfo", "Lcom/cccis/cccone/domainobjects/EstimateInfo;", "contacts", "", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "notes", "Lcom/cccis/cccone/domainobjects/Note;", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "repairPhases", "Lcom/cccis/cccone/domainobjects/RepairPhase;", "sopPhases", "Lcom/cccis/cccone/domainobjects/WorkFileSopPhase;", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/Vehicle;", "originalVehicleJson", "originalBuildSheetApplied", "", "vehicleScheduledOutDateTime", "isCommunicating", "isCarwiseEnabled", "hasQuickChatMessage", "stage", "Lcom/cccis/cccone/domainobjects/CustomerVisitStageType;", "initialStage", "assignmentReceivedDate", "customerVisitID", "dashboardLightsBefore", "dashboardLightsAfter", "documents", "Lcom/cccis/cccone/domainobjects/WorkfileDocument;", "workerTasks", "Lcom/cccis/cccone/domainobjects/WorkerTask;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/FileStatus;", "serviceWriterWorkerID", "serviceWriterDisplayName", "centralReviewStatus", "Lcom/cccis/cccone/domainobjects/CentralReviewStatus;", "estimateSupplementNumber", "buildSheetApplied", "features", "Lcom/cccis/cccone/domainobjects/workfile/assignmentFeature/AssignmentFeature;", "totalLossPredictionResult", "Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/TotalLossPredictionResult;", "isNative", "linesExist", "isEstimateLocked", "<init>", "(JILjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/Claim;Lcom/cccis/cccone/domainobjects/EstimateInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;ZZZLcom/cccis/cccone/domainobjects/CustomerVisitStageType;Lcom/cccis/cccone/domainobjects/CustomerVisitStageType;Ljava/util/Date;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/FileStatus;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/CentralReviewStatus;Ljava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/domainobjects/workfile/assignmentFeature/AssignmentFeature;Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/TotalLossPredictionResult;ZZZ)V", "getId", "()J", "getRepairFacilityID", "()I", "getCreatedDateTime", "()Ljava/util/Date;", "getPrimaryPhotoGuid", "()Ljava/lang/String;", "getRepairOrderNumber", "getJobNumber", "getClaimInfo", "()Lcom/cccis/cccone/domainobjects/Claim;", "getEstimateInfo", "()Lcom/cccis/cccone/domainobjects/EstimateInfo;", "getContacts", "()Ljava/util/List;", "getNotes", "getAttachments", "getRepairPhases", "getSopPhases", "getVehicleInfo", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "getOriginalVehicleJson", "getOriginalBuildSheetApplied", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVehicleScheduledOutDateTime", "()Z", "getHasQuickChatMessage", "getStage", "()Lcom/cccis/cccone/domainobjects/CustomerVisitStageType;", "getInitialStage", "getAssignmentReceivedDate", "getCustomerVisitID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDashboardLightsBefore", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDashboardLightsAfter", "getDocuments", "getWorkerTasks", "getStatus", "()Lcom/cccis/cccone/domainobjects/FileStatus;", "getServiceWriterWorkerID", "getServiceWriterDisplayName", "getCentralReviewStatus", "()Lcom/cccis/cccone/domainobjects/CentralReviewStatus;", "getEstimateSupplementNumber", "getBuildSheetApplied", "getFeatures", "()Lcom/cccis/cccone/domainobjects/workfile/assignmentFeature/AssignmentFeature;", "getTotalLossPredictionResult", "()Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/TotalLossPredictionResult;", "getLinesExist", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "copy", "(JILjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/Claim;Lcom/cccis/cccone/domainobjects/EstimateInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;ZZZLcom/cccis/cccone/domainobjects/CustomerVisitStageType;Lcom/cccis/cccone/domainobjects/CustomerVisitStageType;Ljava/util/Date;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/FileStatus;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/CentralReviewStatus;Ljava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/domainobjects/workfile/assignmentFeature/AssignmentFeature;Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/TotalLossPredictionResult;ZZZ)Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "equals", "other", "hashCode", "toString", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkFileModel {
    private final Date assignmentReceivedDate;
    private final List<WorkFileAttachment> attachments;
    private final Boolean buildSheetApplied;
    private final CentralReviewStatus centralReviewStatus;
    private final Claim claimInfo;
    private final List<WorkfileContact> contacts;
    private final Date createdDateTime;
    private final Long customerVisitID;
    private final Integer dashboardLightsAfter;
    private final Integer dashboardLightsBefore;
    private final List<WorkfileDocument> documents;
    private final EstimateInfo estimateInfo;
    private final String estimateSupplementNumber;
    private final AssignmentFeature features;
    private final boolean hasQuickChatMessage;
    private final long id;
    private final CustomerVisitStageType initialStage;
    private final boolean isCarwiseEnabled;
    private final boolean isCommunicating;
    private final boolean isEstimateLocked;
    private final boolean isNative;
    private final String jobNumber;
    private final boolean linesExist;
    private final List<Note> notes;
    private final Boolean originalBuildSheetApplied;
    private final String originalVehicleJson;
    private final String primaryPhotoGuid;
    private final int repairFacilityID;
    private final String repairOrderNumber;
    private final List<RepairPhase> repairPhases;
    private final String serviceWriterDisplayName;
    private final Integer serviceWriterWorkerID;
    private final List<WorkFileSopPhase> sopPhases;
    private final CustomerVisitStageType stage;
    private final FileStatus status;
    private final TotalLossPredictionResult totalLossPredictionResult;
    private final Vehicle vehicleInfo;
    private final Date vehicleScheduledOutDateTime;
    private final List<WorkerTask> workerTasks;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkFileModel copy$default(WorkFileModel workFileModel, long j, int i, Date date, String str, String str2, String str3, Claim claim, EstimateInfo estimateInfo, List list, List list2, List list3, List list4, List list5, Vehicle vehicle, String str4, Boolean bool, Date date2, boolean z, boolean z2, boolean z3, CustomerVisitStageType customerVisitStageType, CustomerVisitStageType customerVisitStageType2, Date date3, Long l, Integer num, Integer num2, List list6, List list7, FileStatus fileStatus, Integer num3, String str5, CentralReviewStatus centralReviewStatus, String str6, Boolean bool2, AssignmentFeature assignmentFeature, TotalLossPredictionResult totalLossPredictionResult, boolean z4, boolean z5, boolean z6, int i2, int i3, Object obj) {
        boolean z7;
        boolean z8;
        long j2 = (i2 & 1) != 0 ? workFileModel.id : j;
        int i4 = (i2 & 2) != 0 ? workFileModel.repairFacilityID : i;
        Date date4 = (i2 & 4) != 0 ? workFileModel.createdDateTime : date;
        String str7 = (i2 & 8) != 0 ? workFileModel.primaryPhotoGuid : str;
        String str8 = (i2 & 16) != 0 ? workFileModel.repairOrderNumber : str2;
        String str9 = (i2 & 32) != 0 ? workFileModel.jobNumber : str3;
        Claim claim2 = (i2 & 64) != 0 ? workFileModel.claimInfo : claim;
        EstimateInfo estimateInfo2 = (i2 & 128) != 0 ? workFileModel.estimateInfo : estimateInfo;
        List list8 = (i2 & 256) != 0 ? workFileModel.contacts : list;
        List list9 = (i2 & 512) != 0 ? workFileModel.notes : list2;
        List list10 = (i2 & 1024) != 0 ? workFileModel.attachments : list3;
        List list11 = (i2 & 2048) != 0 ? workFileModel.repairPhases : list4;
        List list12 = (i2 & 4096) != 0 ? workFileModel.sopPhases : list5;
        long j3 = j2;
        Vehicle vehicle2 = (i2 & 8192) != 0 ? workFileModel.vehicleInfo : vehicle;
        String str10 = (i2 & 16384) != 0 ? workFileModel.originalVehicleJson : str4;
        Boolean bool3 = (i2 & 32768) != 0 ? workFileModel.originalBuildSheetApplied : bool;
        Date date5 = (i2 & 65536) != 0 ? workFileModel.vehicleScheduledOutDateTime : date2;
        boolean z9 = (i2 & 131072) != 0 ? workFileModel.isCommunicating : z;
        boolean z10 = (i2 & 262144) != 0 ? workFileModel.isCarwiseEnabled : z2;
        boolean z11 = (i2 & 524288) != 0 ? workFileModel.hasQuickChatMessage : z3;
        CustomerVisitStageType customerVisitStageType3 = (i2 & 1048576) != 0 ? workFileModel.stage : customerVisitStageType;
        CustomerVisitStageType customerVisitStageType4 = (i2 & 2097152) != 0 ? workFileModel.initialStage : customerVisitStageType2;
        Date date6 = (i2 & 4194304) != 0 ? workFileModel.assignmentReceivedDate : date3;
        Long l2 = (i2 & 8388608) != 0 ? workFileModel.customerVisitID : l;
        Integer num4 = (i2 & 16777216) != 0 ? workFileModel.dashboardLightsBefore : num;
        Integer num5 = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? workFileModel.dashboardLightsAfter : num2;
        List list13 = (i2 & 67108864) != 0 ? workFileModel.documents : list6;
        List list14 = (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? workFileModel.workerTasks : list7;
        FileStatus fileStatus2 = (i2 & 268435456) != 0 ? workFileModel.status : fileStatus;
        Integer num6 = (i2 & GroupFlagsKt.HasMovableContentFlag) != 0 ? workFileModel.serviceWriterWorkerID : num3;
        String str11 = (i2 & 1073741824) != 0 ? workFileModel.serviceWriterDisplayName : str5;
        CentralReviewStatus centralReviewStatus2 = (i2 & Integer.MIN_VALUE) != 0 ? workFileModel.centralReviewStatus : centralReviewStatus;
        String str12 = (i3 & 1) != 0 ? workFileModel.estimateSupplementNumber : str6;
        Boolean bool4 = (i3 & 2) != 0 ? workFileModel.buildSheetApplied : bool2;
        AssignmentFeature assignmentFeature2 = (i3 & 4) != 0 ? workFileModel.features : assignmentFeature;
        TotalLossPredictionResult totalLossPredictionResult2 = (i3 & 8) != 0 ? workFileModel.totalLossPredictionResult : totalLossPredictionResult;
        boolean z12 = (i3 & 16) != 0 ? workFileModel.isNative : z4;
        boolean z13 = (i3 & 32) != 0 ? workFileModel.linesExist : z5;
        if ((i3 & 64) != 0) {
            z8 = z13;
            z7 = workFileModel.isEstimateLocked;
        } else {
            z7 = z6;
            z8 = z13;
        }
        return workFileModel.copy(j3, i4, date4, str7, str8, str9, claim2, estimateInfo2, list8, list9, list10, list11, list12, vehicle2, str10, bool3, date5, z9, z10, z11, customerVisitStageType3, customerVisitStageType4, date6, l2, num4, num5, list13, list14, fileStatus2, num6, str11, centralReviewStatus2, str12, bool4, assignmentFeature2, totalLossPredictionResult2, z12, z8, z7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final List<Note> component10() {
        return this.notes;
    }

    public final List<WorkFileAttachment> component11() {
        return this.attachments;
    }

    public final List<RepairPhase> component12() {
        return this.repairPhases;
    }

    public final List<WorkFileSopPhase> component13() {
        return this.sopPhases;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getOriginalVehicleJson() {
        return this.originalVehicleJson;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getOriginalBuildSheetApplied() {
        return this.originalBuildSheetApplied;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Date getVehicleScheduledOutDateTime() {
        return this.vehicleScheduledOutDateTime;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsCommunicating() {
        return this.isCommunicating;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getHasQuickChatMessage() {
        return this.hasQuickChatMessage;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final CustomerVisitStageType getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final CustomerVisitStageType getInitialStage() {
        return this.initialStage;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Date getAssignmentReceivedDate() {
        return this.assignmentReceivedDate;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Long getCustomerVisitID() {
        return this.customerVisitID;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getDashboardLightsBefore() {
        return this.dashboardLightsBefore;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getDashboardLightsAfter() {
        return this.dashboardLightsAfter;
    }

    public final List<WorkfileDocument> component27() {
        return this.documents;
    }

    public final List<WorkerTask> component28() {
        return this.workerTasks;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final FileStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Integer getServiceWriterWorkerID() {
        return this.serviceWriterWorkerID;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final CentralReviewStatus getCentralReviewStatus() {
        return this.centralReviewStatus;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getEstimateSupplementNumber() {
        return this.estimateSupplementNumber;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Boolean getBuildSheetApplied() {
        return this.buildSheetApplied;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final AssignmentFeature getFeatures() {
        return this.features;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final TotalLossPredictionResult getTotalLossPredictionResult() {
        return this.totalLossPredictionResult;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final boolean getIsNative() {
        return this.isNative;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final boolean getLinesExist() {
        return this.linesExist;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final boolean getIsEstimateLocked() {
        return this.isEstimateLocked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getJobNumber() {
        return this.jobNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Claim getClaimInfo() {
        return this.claimInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final EstimateInfo getEstimateInfo() {
        return this.estimateInfo;
    }

    public final List<WorkfileContact> component9() {
        return this.contacts;
    }

    public final WorkFileModel copy(long id, int repairFacilityID, Date createdDateTime, String primaryPhotoGuid, String repairOrderNumber, String jobNumber, Claim claimInfo, EstimateInfo estimateInfo, List<? extends WorkfileContact> contacts, List<Note> notes, List<? extends WorkFileAttachment> attachments, List<? extends RepairPhase> repairPhases, List<? extends WorkFileSopPhase> sopPhases, Vehicle vehicleInfo, String originalVehicleJson, Boolean originalBuildSheetApplied, Date vehicleScheduledOutDateTime, boolean isCommunicating, boolean isCarwiseEnabled, boolean hasQuickChatMessage, CustomerVisitStageType stage, CustomerVisitStageType initialStage, Date assignmentReceivedDate, Long customerVisitID, Integer dashboardLightsBefore, Integer dashboardLightsAfter, List<? extends WorkfileDocument> documents, List<WorkerTask> workerTasks, FileStatus status, Integer serviceWriterWorkerID, String serviceWriterDisplayName, CentralReviewStatus centralReviewStatus, String estimateSupplementNumber, Boolean buildSheetApplied, AssignmentFeature features, TotalLossPredictionResult totalLossPredictionResult, boolean isNative, boolean linesExist, boolean isEstimateLocked) {
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(repairPhases, "repairPhases");
        Intrinsics.checkNotNullParameter(sopPhases, "sopPhases");
        Intrinsics.checkNotNullParameter(documents, "documents");
        Intrinsics.checkNotNullParameter(workerTasks, "workerTasks");
        return new WorkFileModel(id, repairFacilityID, createdDateTime, primaryPhotoGuid, repairOrderNumber, jobNumber, claimInfo, estimateInfo, contacts, notes, attachments, repairPhases, sopPhases, vehicleInfo, originalVehicleJson, originalBuildSheetApplied, vehicleScheduledOutDateTime, isCommunicating, isCarwiseEnabled, hasQuickChatMessage, stage, initialStage, assignmentReceivedDate, customerVisitID, dashboardLightsBefore, dashboardLightsAfter, documents, workerTasks, status, serviceWriterWorkerID, serviceWriterDisplayName, centralReviewStatus, estimateSupplementNumber, buildSheetApplied, features, totalLossPredictionResult, isNative, linesExist, isEstimateLocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkFileModel)) {
            return false;
        }
        WorkFileModel workFileModel = (WorkFileModel) other;
        return this.id == workFileModel.id && this.repairFacilityID == workFileModel.repairFacilityID && Intrinsics.areEqual(this.createdDateTime, workFileModel.createdDateTime) && Intrinsics.areEqual(this.primaryPhotoGuid, workFileModel.primaryPhotoGuid) && Intrinsics.areEqual(this.repairOrderNumber, workFileModel.repairOrderNumber) && Intrinsics.areEqual(this.jobNumber, workFileModel.jobNumber) && Intrinsics.areEqual(this.claimInfo, workFileModel.claimInfo) && Intrinsics.areEqual(this.estimateInfo, workFileModel.estimateInfo) && Intrinsics.areEqual(this.contacts, workFileModel.contacts) && Intrinsics.areEqual(this.notes, workFileModel.notes) && Intrinsics.areEqual(this.attachments, workFileModel.attachments) && Intrinsics.areEqual(this.repairPhases, workFileModel.repairPhases) && Intrinsics.areEqual(this.sopPhases, workFileModel.sopPhases) && Intrinsics.areEqual(this.vehicleInfo, workFileModel.vehicleInfo) && Intrinsics.areEqual(this.originalVehicleJson, workFileModel.originalVehicleJson) && Intrinsics.areEqual(this.originalBuildSheetApplied, workFileModel.originalBuildSheetApplied) && Intrinsics.areEqual(this.vehicleScheduledOutDateTime, workFileModel.vehicleScheduledOutDateTime) && this.isCommunicating == workFileModel.isCommunicating && this.isCarwiseEnabled == workFileModel.isCarwiseEnabled && this.hasQuickChatMessage == workFileModel.hasQuickChatMessage && this.stage == workFileModel.stage && this.initialStage == workFileModel.initialStage && Intrinsics.areEqual(this.assignmentReceivedDate, workFileModel.assignmentReceivedDate) && Intrinsics.areEqual(this.customerVisitID, workFileModel.customerVisitID) && Intrinsics.areEqual(this.dashboardLightsBefore, workFileModel.dashboardLightsBefore) && Intrinsics.areEqual(this.dashboardLightsAfter, workFileModel.dashboardLightsAfter) && Intrinsics.areEqual(this.documents, workFileModel.documents) && Intrinsics.areEqual(this.workerTasks, workFileModel.workerTasks) && this.status == workFileModel.status && Intrinsics.areEqual(this.serviceWriterWorkerID, workFileModel.serviceWriterWorkerID) && Intrinsics.areEqual(this.serviceWriterDisplayName, workFileModel.serviceWriterDisplayName) && this.centralReviewStatus == workFileModel.centralReviewStatus && Intrinsics.areEqual(this.estimateSupplementNumber, workFileModel.estimateSupplementNumber) && Intrinsics.areEqual(this.buildSheetApplied, workFileModel.buildSheetApplied) && Intrinsics.areEqual(this.features, workFileModel.features) && Intrinsics.areEqual(this.totalLossPredictionResult, workFileModel.totalLossPredictionResult) && this.isNative == workFileModel.isNative && this.linesExist == workFileModel.linesExist && this.isEstimateLocked == workFileModel.isEstimateLocked;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + Integer.hashCode(this.repairFacilityID)) * 31;
        Date date = this.createdDateTime;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        String str = this.primaryPhotoGuid;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.repairOrderNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jobNumber;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.claimInfo.hashCode()) * 31;
        EstimateInfo estimateInfo = this.estimateInfo;
        int iHashCode6 = (((((((((((iHashCode5 + (estimateInfo == null ? 0 : estimateInfo.hashCode())) * 31) + this.contacts.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.attachments.hashCode()) * 31) + this.repairPhases.hashCode()) * 31) + this.sopPhases.hashCode()) * 31;
        Vehicle vehicle = this.vehicleInfo;
        int iHashCode7 = (iHashCode6 + (vehicle == null ? 0 : vehicle.hashCode())) * 31;
        String str4 = this.originalVehicleJson;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.originalBuildSheetApplied;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Date date2 = this.vehicleScheduledOutDateTime;
        int iHashCode10 = (((((((iHashCode9 + (date2 == null ? 0 : date2.hashCode())) * 31) + Boolean.hashCode(this.isCommunicating)) * 31) + Boolean.hashCode(this.isCarwiseEnabled)) * 31) + Boolean.hashCode(this.hasQuickChatMessage)) * 31;
        CustomerVisitStageType customerVisitStageType = this.stage;
        int iHashCode11 = (iHashCode10 + (customerVisitStageType == null ? 0 : customerVisitStageType.hashCode())) * 31;
        CustomerVisitStageType customerVisitStageType2 = this.initialStage;
        int iHashCode12 = (iHashCode11 + (customerVisitStageType2 == null ? 0 : customerVisitStageType2.hashCode())) * 31;
        Date date3 = this.assignmentReceivedDate;
        int iHashCode13 = (iHashCode12 + (date3 == null ? 0 : date3.hashCode())) * 31;
        Long l = this.customerVisitID;
        int iHashCode14 = (iHashCode13 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.dashboardLightsBefore;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.dashboardLightsAfter;
        int iHashCode16 = (((((iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.documents.hashCode()) * 31) + this.workerTasks.hashCode()) * 31;
        FileStatus fileStatus = this.status;
        int iHashCode17 = (iHashCode16 + (fileStatus == null ? 0 : fileStatus.hashCode())) * 31;
        Integer num3 = this.serviceWriterWorkerID;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.serviceWriterDisplayName;
        int iHashCode19 = (iHashCode18 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CentralReviewStatus centralReviewStatus = this.centralReviewStatus;
        int iHashCode20 = (iHashCode19 + (centralReviewStatus == null ? 0 : centralReviewStatus.hashCode())) * 31;
        String str6 = this.estimateSupplementNumber;
        int iHashCode21 = (iHashCode20 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.buildSheetApplied;
        int iHashCode22 = (iHashCode21 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        AssignmentFeature assignmentFeature = this.features;
        int iHashCode23 = (iHashCode22 + (assignmentFeature == null ? 0 : assignmentFeature.hashCode())) * 31;
        TotalLossPredictionResult totalLossPredictionResult = this.totalLossPredictionResult;
        return ((((((iHashCode23 + (totalLossPredictionResult != null ? totalLossPredictionResult.hashCode() : 0)) * 31) + Boolean.hashCode(this.isNative)) * 31) + Boolean.hashCode(this.linesExist)) * 31) + Boolean.hashCode(this.isEstimateLocked);
    }

    public String toString() {
        return "WorkFileModel(id=" + this.id + ", repairFacilityID=" + this.repairFacilityID + ", createdDateTime=" + this.createdDateTime + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", repairOrderNumber=" + this.repairOrderNumber + ", jobNumber=" + this.jobNumber + ", claimInfo=" + this.claimInfo + ", estimateInfo=" + this.estimateInfo + ", contacts=" + this.contacts + ", notes=" + this.notes + ", attachments=" + this.attachments + ", repairPhases=" + this.repairPhases + ", sopPhases=" + this.sopPhases + ", vehicleInfo=" + this.vehicleInfo + ", originalVehicleJson=" + this.originalVehicleJson + ", originalBuildSheetApplied=" + this.originalBuildSheetApplied + ", vehicleScheduledOutDateTime=" + this.vehicleScheduledOutDateTime + ", isCommunicating=" + this.isCommunicating + ", isCarwiseEnabled=" + this.isCarwiseEnabled + ", hasQuickChatMessage=" + this.hasQuickChatMessage + ", stage=" + this.stage + ", initialStage=" + this.initialStage + ", assignmentReceivedDate=" + this.assignmentReceivedDate + ", customerVisitID=" + this.customerVisitID + ", dashboardLightsBefore=" + this.dashboardLightsBefore + ", dashboardLightsAfter=" + this.dashboardLightsAfter + ", documents=" + this.documents + ", workerTasks=" + this.workerTasks + ", status=" + this.status + ", serviceWriterWorkerID=" + this.serviceWriterWorkerID + ", serviceWriterDisplayName=" + this.serviceWriterDisplayName + ", centralReviewStatus=" + this.centralReviewStatus + ", estimateSupplementNumber=" + this.estimateSupplementNumber + ", buildSheetApplied=" + this.buildSheetApplied + ", features=" + this.features + ", totalLossPredictionResult=" + this.totalLossPredictionResult + ", isNative=" + this.isNative + ", linesExist=" + this.linesExist + ", isEstimateLocked=" + this.isEstimateLocked + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkFileModel(long j, int i, Date date, String str, String str2, String str3, Claim claimInfo, EstimateInfo estimateInfo, List<? extends WorkfileContact> contacts, List<Note> notes, List<? extends WorkFileAttachment> attachments, List<? extends RepairPhase> repairPhases, List<? extends WorkFileSopPhase> sopPhases, Vehicle vehicle, String str4, Boolean bool, Date date2, boolean z, boolean z2, boolean z3, CustomerVisitStageType customerVisitStageType, CustomerVisitStageType customerVisitStageType2, Date date3, Long l, Integer num, Integer num2, List<? extends WorkfileDocument> documents, List<WorkerTask> workerTasks, FileStatus fileStatus, Integer num3, String str5, CentralReviewStatus centralReviewStatus, String str6, Boolean bool2, AssignmentFeature assignmentFeature, TotalLossPredictionResult totalLossPredictionResult, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(repairPhases, "repairPhases");
        Intrinsics.checkNotNullParameter(sopPhases, "sopPhases");
        Intrinsics.checkNotNullParameter(documents, "documents");
        Intrinsics.checkNotNullParameter(workerTasks, "workerTasks");
        this.id = j;
        this.repairFacilityID = i;
        this.createdDateTime = date;
        this.primaryPhotoGuid = str;
        this.repairOrderNumber = str2;
        this.jobNumber = str3;
        this.claimInfo = claimInfo;
        this.estimateInfo = estimateInfo;
        this.contacts = contacts;
        this.notes = notes;
        this.attachments = attachments;
        this.repairPhases = repairPhases;
        this.sopPhases = sopPhases;
        this.vehicleInfo = vehicle;
        this.originalVehicleJson = str4;
        this.originalBuildSheetApplied = bool;
        this.vehicleScheduledOutDateTime = date2;
        this.isCommunicating = z;
        this.isCarwiseEnabled = z2;
        this.hasQuickChatMessage = z3;
        this.stage = customerVisitStageType;
        this.initialStage = customerVisitStageType2;
        this.assignmentReceivedDate = date3;
        this.customerVisitID = l;
        this.dashboardLightsBefore = num;
        this.dashboardLightsAfter = num2;
        this.documents = documents;
        this.workerTasks = workerTasks;
        this.status = fileStatus;
        this.serviceWriterWorkerID = num3;
        this.serviceWriterDisplayName = str5;
        this.centralReviewStatus = centralReviewStatus;
        this.estimateSupplementNumber = str6;
        this.buildSheetApplied = bool2;
        this.features = assignmentFeature;
        this.totalLossPredictionResult = totalLossPredictionResult;
        this.isNative = z4;
        this.linesExist = z5;
        this.isEstimateLocked = z6;
    }

    public final long getId() {
        return this.id;
    }

    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    public final Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getJobNumber() {
        return this.jobNumber;
    }

    public final Claim getClaimInfo() {
        return this.claimInfo;
    }

    public final EstimateInfo getEstimateInfo() {
        return this.estimateInfo;
    }

    public /* synthetic */ WorkFileModel(long j, int i, Date date, String str, String str2, String str3, Claim claim, EstimateInfo estimateInfo, List list, List list2, List list3, List list4, List list5, Vehicle vehicle, String str4, Boolean bool, Date date2, boolean z, boolean z2, boolean z3, CustomerVisitStageType customerVisitStageType, CustomerVisitStageType customerVisitStageType2, Date date3, Long l, Integer num, Integer num2, List list6, List list7, FileStatus fileStatus, Integer num3, String str5, CentralReviewStatus centralReviewStatus, String str6, Boolean bool2, AssignmentFeature assignmentFeature, TotalLossPredictionResult totalLossPredictionResult, boolean z4, boolean z5, boolean z6, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : date, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, claim, (i2 & 128) != 0 ? null : estimateInfo, (i2 & 256) != 0 ? new ArrayList() : list, (i2 & 512) != 0 ? new ArrayList() : list2, (i2 & 1024) != 0 ? new ArrayList() : list3, (i2 & 2048) != 0 ? new ArrayList() : list4, (i2 & 4096) != 0 ? new ArrayList() : list5, (i2 & 8192) != 0 ? null : vehicle, (i2 & 16384) != 0 ? null : str4, (32768 & i2) != 0 ? null : bool, (65536 & i2) != 0 ? null : date2, (131072 & i2) != 0 ? false : z, (262144 & i2) != 0 ? false : z2, (524288 & i2) != 0 ? false : z3, (1048576 & i2) != 0 ? null : customerVisitStageType, (2097152 & i2) != 0 ? null : customerVisitStageType2, (4194304 & i2) != 0 ? null : date3, (8388608 & i2) != 0 ? null : l, (16777216 & i2) != 0 ? null : num, (33554432 & i2) != 0 ? null : num2, (67108864 & i2) != 0 ? new ArrayList() : list6, (134217728 & i2) != 0 ? new ArrayList() : list7, (268435456 & i2) != 0 ? null : fileStatus, (536870912 & i2) != 0 ? null : num3, (1073741824 & i2) != 0 ? null : str5, (i2 & Integer.MIN_VALUE) != 0 ? null : centralReviewStatus, (i3 & 1) != 0 ? null : str6, (i3 & 2) != 0 ? null : bool2, (i3 & 4) != 0 ? null : assignmentFeature, (i3 & 8) != 0 ? null : totalLossPredictionResult, z4, z5, z6);
    }

    public final List<WorkfileContact> getContacts() {
        return this.contacts;
    }

    public final List<Note> getNotes() {
        return this.notes;
    }

    public final List<WorkFileAttachment> getAttachments() {
        return this.attachments;
    }

    public final List<RepairPhase> getRepairPhases() {
        return this.repairPhases;
    }

    public final List<WorkFileSopPhase> getSopPhases() {
        return this.sopPhases;
    }

    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final String getOriginalVehicleJson() {
        return this.originalVehicleJson;
    }

    public final Boolean getOriginalBuildSheetApplied() {
        return this.originalBuildSheetApplied;
    }

    public final Date getVehicleScheduledOutDateTime() {
        return this.vehicleScheduledOutDateTime;
    }

    public final boolean isCommunicating() {
        return this.isCommunicating;
    }

    public final boolean isCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    public final boolean getHasQuickChatMessage() {
        return this.hasQuickChatMessage;
    }

    public final CustomerVisitStageType getStage() {
        return this.stage;
    }

    public final CustomerVisitStageType getInitialStage() {
        return this.initialStage;
    }

    public final Date getAssignmentReceivedDate() {
        return this.assignmentReceivedDate;
    }

    public final Long getCustomerVisitID() {
        return this.customerVisitID;
    }

    public final Integer getDashboardLightsBefore() {
        return this.dashboardLightsBefore;
    }

    public final Integer getDashboardLightsAfter() {
        return this.dashboardLightsAfter;
    }

    public final List<WorkfileDocument> getDocuments() {
        return this.documents;
    }

    public final List<WorkerTask> getWorkerTasks() {
        return this.workerTasks;
    }

    public final FileStatus getStatus() {
        return this.status;
    }

    public final Integer getServiceWriterWorkerID() {
        return this.serviceWriterWorkerID;
    }

    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    public final CentralReviewStatus getCentralReviewStatus() {
        return this.centralReviewStatus;
    }

    public final String getEstimateSupplementNumber() {
        return this.estimateSupplementNumber;
    }

    public final Boolean getBuildSheetApplied() {
        return this.buildSheetApplied;
    }

    public final AssignmentFeature getFeatures() {
        return this.features;
    }

    public final TotalLossPredictionResult getTotalLossPredictionResult() {
        return this.totalLossPredictionResult;
    }

    public final boolean isNative() {
        return this.isNative;
    }

    public final boolean getLinesExist() {
        return this.linesExist;
    }

    public final boolean isEstimateLocked() {
        return this.isEstimateLocked;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.models.WorkFileModel$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkfileModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/WorkFileModel$Factory;", "", "<init>", "()V", "fromWorkfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkFileModel fromWorkfile(WorkFile workfile) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Long id = workfile.id;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            long jLongValue = id.longValue();
            int i = workfile.repairFacilityID;
            Date date = workfile.createdDateTime;
            String str = workfile.primaryPhotoGuid;
            String str2 = workfile.jobNumber;
            String str3 = workfile.repairOrderNumber;
            Long l = workfile.customerVisitID;
            boolean z = workfile.isCommunicating;
            boolean z2 = workfile.isCarwiseEnabled;
            boolean z3 = workfile.hasQuickChatMessage;
            Claim claimInfo = workfile.claimInfo;
            Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
            EstimateInfo estimateInfo = workfile.estimateInfo;
            Vehicle vehicle = workfile.vehicleInfo;
            Vehicle vehicleCopy = vehicle != null ? WorkfileModelKt.copy(vehicle) : null;
            String str4 = workfile.originalVehicleJson;
            Boolean bool = workfile.originalBuildSheetApplied;
            List<WorkFileAttachment> attachments = workfile.attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
            List list = CollectionsKt.toList(attachments);
            List<Note> notes = workfile.notes;
            Intrinsics.checkNotNullExpressionValue(notes, "notes");
            List list2 = CollectionsKt.toList(notes);
            List<RepairPhase> repairPhases = workfile.repairPhases;
            Intrinsics.checkNotNullExpressionValue(repairPhases, "repairPhases");
            List list3 = CollectionsKt.toList(repairPhases);
            List<WorkFileSopPhase> sopPhases = workfile.sopPhases;
            Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
            List list4 = CollectionsKt.toList(sopPhases);
            List<WorkfileContact> contacts = workfile.contacts;
            Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
            List list5 = CollectionsKt.toList(contacts);
            List<WorkfileDocument> documents = workfile.documents;
            Intrinsics.checkNotNullExpressionValue(documents, "documents");
            List list6 = CollectionsKt.toList(documents);
            List<WorkerTask> workerTasks = workfile.workerTasks;
            Intrinsics.checkNotNullExpressionValue(workerTasks, "workerTasks");
            List list7 = CollectionsKt.toList(workerTasks);
            FileStatus fileStatus = workfile.status;
            CustomerVisitStageType customerVisitStageType = workfile.stage;
            CustomerVisitStageType customerVisitStageType2 = workfile.initialStage;
            Date date2 = workfile.vehicleScheduledOutDateTime;
            Integer num = workfile.serviceWriterWorkerID;
            String str5 = workfile.serviceWriterDisplayName;
            CentralReviewStatus centralReviewStatus = workfile.centralReviewStatus;
            Integer num2 = workfile.dashboardLightsAfter;
            return new WorkFileModel(jLongValue, i, date, str, str3, str2, claimInfo, estimateInfo, list5, list2, list, list3, list4, vehicleCopy, str4, bool, date2, z, z2, z3, customerVisitStageType, customerVisitStageType2, workfile.assignmentReceivedDate, l, workfile.dashboardLightsBefore, num2, list6, list7, fileStatus, num, str5, centralReviewStatus, workfile.estimateSupplementNumber, workfile.buildSheetApplied, workfile.features, workfile.totalLossPredictionResult, workfile.isNative, workfile.linesExist, workfile.isEstimateLocked);
        }
    }
}
