package androidx.camera.camera2.pipe.internal;

import android.os.Build;
import androidx.camera.camera2.pipe.CameraStream;
import androidx.camera.camera2.pipe.FrameInfo;
import androidx.camera.camera2.pipe.FrameReference;
import androidx.camera.camera2.pipe.ImageSourceConfig;
import androidx.camera.camera2.pipe.OutputId;
import androidx.camera.camera2.pipe.OutputStatus;
import androidx.camera.camera2.pipe.OutputStream;
import androidx.camera.camera2.pipe.Request;
import androidx.camera.camera2.pipe.RequestFailure;
import androidx.camera.camera2.pipe.RequestMetadata;
import androidx.camera.camera2.pipe.StreamId;
import androidx.camera.camera2.pipe.core.Log;
import androidx.camera.camera2.pipe.graph.StreamGraphImpl;
import androidx.camera.camera2.pipe.media.ClosingFinalizer;
import androidx.camera.camera2.pipe.media.ExpectedOutputsListener;
import androidx.camera.camera2.pipe.media.ImageListener;
import androidx.camera.camera2.pipe.media.ImageSource;
import androidx.camera.camera2.pipe.media.ImageWrapper;
import androidx.camera.camera2.pipe.media.NoOpFinalizer;
import androidx.camera.camera2.pipe.media.OutputImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameDistributor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 <2\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0002;<B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ'\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010,J/\u0010-\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u0014H\u0016¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u00103\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020 2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020 H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0011\u001a \u0012\u0004\u0012\u00020\u0013\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006="}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameDistributor;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroidx/camera/camera2/pipe/Request$Listener;", "streamGraphImpl", "Landroidx/camera/camera2/pipe/graph/StreamGraphImpl;", "frameCaptureQueue", "Landroidx/camera/camera2/pipe/internal/FrameCaptureQueue;", "isCameraTimebaseRealtime", "", "realtimeToMonotonicOffsetNs", "", "<init>", "(Landroidx/camera/camera2/pipe/graph/StreamGraphImpl;Landroidx/camera/camera2/pipe/internal/FrameCaptureQueue;ZJ)V", "frameInfoDistributor", "Landroidx/camera/camera2/pipe/internal/OutputDistributor;", "Landroidx/camera/camera2/pipe/FrameInfo;", "imageDistributors", "", "Landroidx/camera/camera2/pipe/StreamId;", "Landroidx/camera/camera2/pipe/OutputId;", "Landroidx/camera/camera2/pipe/media/OutputImage;", "imageStreams", "", "Landroidx/camera/camera2/pipe/CameraStream;", "frameStartedListener", "Landroidx/camera/camera2/pipe/internal/FrameDistributor$FrameStartedListener;", "getFrameStartedListener", "()Landroidx/camera/camera2/pipe/internal/FrameDistributor$FrameStartedListener;", "setFrameStartedListener", "(Landroidx/camera/camera2/pipe/internal/FrameDistributor$FrameStartedListener;)V", "onStarted", "", "requestMetadata", "Landroidx/camera/camera2/pipe/RequestMetadata;", "frameNumber", "Landroidx/camera/camera2/pipe/FrameNumber;", "timestamp", "Landroidx/camera/camera2/pipe/CameraTimestamp;", "onStarted-uGKBvU4", "(Landroidx/camera/camera2/pipe/RequestMetadata;JJ)V", "onComplete", "result", "onComplete-CcXjc1I", "(Landroidx/camera/camera2/pipe/RequestMetadata;JLandroidx/camera/camera2/pipe/FrameInfo;)V", "onBufferLost", "streamId", "outputId", "onBufferLost-iiEMlm4", "(Landroidx/camera/camera2/pipe/RequestMetadata;JII)V", "onFailed", "requestFailure", "Landroidx/camera/camera2/pipe/RequestFailure;", "onFailed-CcXjc1I", "(Landroidx/camera/camera2/pipe/RequestMetadata;JLandroidx/camera/camera2/pipe/RequestFailure;)V", "onAborted", "request", "Landroidx/camera/camera2/pipe/Request;", "close", "FrameStartedListener", "Companion", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameDistributor implements AutoCloseable, Request.Listener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FrameCaptureQueue frameCaptureQueue;
    private final OutputDistributor<FrameInfo> frameInfoDistributor;
    private FrameStartedListener frameStartedListener;
    private final Map<StreamId, Map<OutputId, OutputDistributor<OutputImage>>> imageDistributors;
    private final Set<CameraStream> imageStreams;
    private final StreamGraphImpl streamGraphImpl;

    /* JADX INFO: compiled from: FrameDistributor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameDistributor$FrameStartedListener;", "", "onFrameStarted", "", "frameReference", "Landroidx/camera/camera2/pipe/FrameReference;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface FrameStartedListener {
        void onFrameStarted(FrameReference frameReference);
    }

    @JvmStatic
    /* JADX INFO: renamed from: selectTimestampMatcher-5y4XNsE, reason: not valid java name */
    private static final OutputMatcher m1008selectTimestampMatcher5y4XNsE(int i, CameraStream.Config config, ImageSourceConfig imageSourceConfig, boolean z, long j) {
        return INSTANCE.m1010selectTimestampMatcher5y4XNsE(i, config, imageSourceConfig, z, j);
    }

    public FrameDistributor(StreamGraphImpl streamGraphImpl, FrameCaptureQueue frameCaptureQueue, boolean z, long j) {
        Intrinsics.checkNotNullParameter(streamGraphImpl, "streamGraphImpl");
        Intrinsics.checkNotNullParameter(frameCaptureQueue, "frameCaptureQueue");
        this.streamGraphImpl = streamGraphImpl;
        this.frameCaptureQueue = frameCaptureQueue;
        this.frameInfoDistributor = new OutputDistributor<>(0, NoOpFinalizer.INSTANCE, OutputMatcher.INSTANCE.getEXACT(), 1, null);
        Map<StreamId, ImageSource> imageSourceMap$camera_camera2_pipe = streamGraphImpl.getImageSourceMap$camera_camera2_pipe();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(imageSourceMap$camera_camera2_pipe.size()));
        Iterator<T> it = imageSourceMap$camera_camera2_pipe.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            int iM778unboximpl = ((StreamId) entry.getKey()).m778unboximpl();
            final ImageSource imageSource = (ImageSource) entry.getValue();
            final CameraStream cameraStream = this.streamGraphImpl.m765getaKI5c8E(iM778unboximpl);
            if (cameraStream == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            CameraStream.Config configM987getCameraStreamConfigaKI5c8E = this.streamGraphImpl.m987getCameraStreamConfigaKI5c8E(iM778unboximpl);
            Intrinsics.checkNotNull(configM987getCameraStreamConfigaKI5c8E);
            ImageSourceConfig imageSourceConfig = configM987getCameraStreamConfigaKI5c8E.getImageSourceConfig();
            Intrinsics.checkNotNull(imageSourceConfig);
            OutputMatcher outputMatcherM1010selectTimestampMatcher5y4XNsE = INSTANCE.m1010selectTimestampMatcher5y4XNsE(iM778unboximpl, configM987getCameraStreamConfigaKI5c8E, imageSourceConfig, z, j);
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            for (OutputStream outputStream : cameraStream.getOutputs()) {
                mapCreateMapBuilder.put(OutputId.m552boximpl(outputStream.getId()), new OutputDistributor(0, ClosingFinalizer.INSTANCE, outputMatcherM1010selectTimestampMatcher5y4XNsE, 1, null));
            }
            final Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            imageSource.setImageListener(new ImageListener() { // from class: androidx.camera.camera2.pipe.internal.FrameDistributor$imageDistributors$1$1
                @Override // androidx.camera.camera2.pipe.media.ImageListener
                /* JADX INFO: renamed from: onImage-2cgRUCs, reason: not valid java name */
                public final void mo1011onImage2cgRUCs(int i, int i2, long j2, ImageWrapper imageWrapper) {
                    OutputDistributor<OutputImage> outputDistributor = mapBuild.get(OutputId.m552boximpl(i2));
                    ImageSource imageSource2 = imageSource;
                    if (outputDistributor != null) {
                        OutputDistributor<OutputImage> outputDistributor2 = outputDistributor;
                        if (imageWrapper != null) {
                            OutputResult.Companion companion = OutputResult.INSTANCE;
                            outputDistributor2.m1028onOutputResultDvZWqE8(j2, OutputResult.m1040constructorimpl(OutputImage.INSTANCE.m1063fromAQuxepk(i, i2, imageWrapper)));
                            return;
                        } else {
                            OutputResult.Companion companion2 = OutputResult.INSTANCE;
                            outputDistributor2.m1028onOutputResultDvZWqE8(j2, OutputResult.m1040constructorimpl(OutputStatus.m559boximpl(OutputStatus.INSTANCE.m568getERROR_OUTPUT_DROPPEDU7r42EA())));
                            return;
                        }
                    }
                    throw new IllegalStateException(("Received unexpected images on " + imageSource2 + " from (" + ((Object) StreamId.m777toStringimpl(i)) + ", " + ((Object) OutputId.m557toStringimpl(i2)) + ')').toString());
                }
            });
            imageSource.setExpectedOutputsListener(new ExpectedOutputsListener() { // from class: androidx.camera.camera2.pipe.internal.FrameDistributor$$ExternalSyntheticLambda0
                @Override // androidx.camera.camera2.pipe.media.ExpectedOutputsListener
                public final void onExpectedOutputs(long j2, Set set) {
                    FrameDistributor.imageDistributors$lambda$0$1(cameraStream, mapBuild, j2, set);
                }
            });
            linkedHashMap.put(key, mapBuild);
        }
        this.imageDistributors = linkedHashMap;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            CameraStream cameraStream2 = this.streamGraphImpl.m765getaKI5c8E(((StreamId) it2.next()).m778unboximpl());
            if (cameraStream2 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            arrayList.add(cameraStream2);
        }
        this.imageStreams = CollectionsKt.toSet(arrayList);
        this.frameStartedListener = new FrameStartedListener() { // from class: androidx.camera.camera2.pipe.internal.FrameDistributor$$ExternalSyntheticLambda1
            @Override // androidx.camera.camera2.pipe.internal.FrameDistributor.FrameStartedListener
            public final void onFrameStarted(FrameReference frameReference) {
                Intrinsics.checkNotNullParameter(frameReference, "it");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void imageDistributors$lambda$0$1(CameraStream cameraStream, Map map, long j, Set outputIds) {
        Intrinsics.checkNotNullParameter(outputIds, "outputIds");
        List<OutputStream> outputs = cameraStream.getOutputs();
        int size = outputs.size();
        for (int i = 0; i < size; i++) {
            int id = outputs.get(i).getId();
            if (!outputIds.contains(OutputId.m552boximpl(id))) {
                Object obj = map.get(OutputId.m552boximpl(id));
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                OutputResult.Companion companion = OutputResult.INSTANCE;
                ((OutputDistributor) obj).m1028onOutputResultDvZWqE8(j, OutputResult.m1040constructorimpl(OutputStatus.m559boximpl(OutputStatus.INSTANCE.m572getUNAVAILABLEU7r42EA())));
            }
        }
    }

    public final FrameStartedListener getFrameStartedListener() {
        return this.frameStartedListener;
    }

    public final void setFrameStartedListener(FrameStartedListener frameStartedListener) {
        Intrinsics.checkNotNullParameter(frameStartedListener, "<set-?>");
        this.frameStartedListener = frameStartedListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.camera.camera2.pipe.Request.Listener
    /* JADX INFO: renamed from: onStarted-uGKBvU4 */
    public void mo95onStarteduGKBvU4(RequestMetadata requestMetadata, long frameNumber, long timestamp) throws Exception {
        FrameCaptureQueue.FrameCaptureImpl frameCaptureImplRemove;
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        FrameState frameState = new FrameState(requestMetadata, frameNumber, timestamp, this.imageStreams, null);
        this.frameInfoDistributor.m1029onOutputStartedqGubWw0(frameNumber, timestamp, frameNumber, frameState.getFrameInfoOutput());
        int size = frameState.getImageOutputs().size();
        for (int i = 0; i < size; i++) {
            FrameState.ImageOutput imageOutput = frameState.getImageOutputs().get(i);
            Map<OutputId, OutputDistributor<OutputImage>> map = this.imageDistributors.get(StreamId.m772boximpl(imageOutput.getStreamId()));
            if (map == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            OutputDistributor<OutputImage> outputDistributor = map.get(OutputId.m552boximpl(imageOutput.getOutputId()));
            if (outputDistributor == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            OutputDistributor<OutputImage> outputDistributor2 = outputDistributor;
            outputDistributor2.m1029onOutputStartedqGubWw0(frameNumber, timestamp, timestamp, imageOutput);
            if (!requestMetadata.getStreams().keySet().contains(StreamId.m772boximpl(imageOutput.getStreamId()))) {
                outputDistributor2.m1027onOutputFailureVw7M1qk(frameState.getFrameNumber());
            }
        }
        FrameImpl frameImpl = new FrameImpl(frameState, null, 2, 0 == true ? 1 : 0);
        this.frameStartedListener.onFrameStarted(frameImpl);
        if (!requestMetadata.getRepeating() && (frameCaptureImplRemove = this.frameCaptureQueue.remove(requestMetadata.getRequest())) != null) {
            frameCaptureImplRemove.completeWith(frameImpl);
        } else {
            frameImpl.close();
        }
    }

    @Override // androidx.camera.camera2.pipe.Request.Listener
    /* JADX INFO: renamed from: onComplete-CcXjc1I */
    public void mo57onCompleteCcXjc1I(RequestMetadata requestMetadata, long frameNumber, FrameInfo result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        OutputDistributor<FrameInfo> outputDistributor = this.frameInfoDistributor;
        OutputResult.Companion companion = OutputResult.INSTANCE;
        outputDistributor.m1028onOutputResultDvZWqE8(frameNumber, OutputResult.m1040constructorimpl(result));
    }

    @Override // androidx.camera.camera2.pipe.Request.Listener
    /* JADX INFO: renamed from: onBufferLost-iiEMlm4 */
    public void mo91onBufferLostiiEMlm4(RequestMetadata requestMetadata, long frameNumber, int streamId, int outputId) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Map<OutputId, OutputDistributor<OutputImage>> map = this.imageDistributors.get(StreamId.m772boximpl(streamId));
        if (map == null) {
            return;
        }
        CameraStream.Config configM987getCameraStreamConfigaKI5c8E = this.streamGraphImpl.m987getCameraStreamConfigaKI5c8E(streamId);
        if (configM987getCameraStreamConfigaKI5c8E == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        ImageSourceConfig imageSourceConfig = configM987getCameraStreamConfigaKI5c8E.getImageSourceConfig();
        if (imageSourceConfig != null && imageSourceConfig.getEnableConcurrentOutputs()) {
            OutputDistributor<OutputImage> outputDistributor = map.get(OutputId.m552boximpl(outputId));
            if (outputDistributor == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            outputDistributor.m1027onOutputFailureVw7M1qk(frameNumber);
            return;
        }
        if (!map.containsKey(OutputId.m552boximpl(outputId))) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator<OutputDistributor<OutputImage>> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().m1027onOutputFailureVw7M1qk(frameNumber);
        }
    }

    @Override // androidx.camera.camera2.pipe.Request.Listener
    /* JADX INFO: renamed from: onFailed-CcXjc1I */
    public void mo58onFailedCcXjc1I(RequestMetadata requestMetadata, long frameNumber, RequestFailure requestFailure) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        OutputDistributor<FrameInfo> outputDistributor = this.frameInfoDistributor;
        OutputResult.Companion companion = OutputResult.INSTANCE;
        outputDistributor.m1028onOutputResultDvZWqE8(frameNumber, OutputResult.m1040constructorimpl(OutputStatus.m559boximpl(OutputStatus.INSTANCE.m569getERROR_OUTPUT_FAILEDU7r42EA())));
        if (requestFailure.getWasImageCaptured()) {
            return;
        }
        Iterator<StreamId> it = requestMetadata.getStreams().keySet().iterator();
        while (it.hasNext()) {
            Map<OutputId, OutputDistributor<OutputImage>> map = this.imageDistributors.get(StreamId.m772boximpl(it.next().m778unboximpl()));
            if (map != null) {
                Iterator<OutputDistributor<OutputImage>> it2 = map.values().iterator();
                while (it2.hasNext()) {
                    it2.next().m1027onOutputFailureVw7M1qk(frameNumber);
                }
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.Request.Listener
    public void onAborted(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        FrameCaptureQueue.FrameCaptureImpl frameCaptureImplRemove = this.frameCaptureQueue.remove(request);
        if (frameCaptureImplRemove != null) {
            frameCaptureImplRemove.m1006completeWithFailuretXNfJfc(OutputStatus.INSTANCE.m567getERROR_OUTPUT_ABORTEDU7r42EA());
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.frameCaptureQueue.close();
        this.frameInfoDistributor.close();
        Iterator<Map<OutputId, OutputDistributor<OutputImage>>> it = this.imageDistributors.values().iterator();
        while (it.hasNext()) {
            Iterator<OutputDistributor<OutputImage>> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().close();
            }
        }
    }

    /* JADX INFO: compiled from: FrameDistributor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r*\u00020\tH\u0082\bJ\r\u0010\u0013\u001a\u00020\r*\u00020\tH\u0082\bJ\r\u0010\u0014\u001a\u00020\r*\u00020\tH\u0082\bJ\r\u0010\u0015\u001a\u00020\r*\u00020\u000bH\u0082\bJ\r\u0010\u0016\u001a\u00020\r*\u00020\u000bH\u0082\b¨\u0006\u0017"}, d2 = {"Landroidx/camera/camera2/pipe/internal/FrameDistributor$Companion;", "", "<init>", "()V", "selectTimestampMatcher", "Landroidx/camera/camera2/pipe/internal/OutputMatcher;", "cameraStreamId", "Landroidx/camera/camera2/pipe/StreamId;", "cameraStreamConfig", "Landroidx/camera/camera2/pipe/CameraStream$Config;", "imageSourceConfig", "Landroidx/camera/camera2/pipe/ImageSourceConfig;", "isCameraTimebaseRealtime", "", "realtimeToMonotonicOffsetNs", "", "selectTimestampMatcher-5y4XNsE", "(ILandroidx/camera/camera2/pipe/CameraStream$Config;Landroidx/camera/camera2/pipe/ImageSourceConfig;ZJ)Landroidx/camera/camera2/pipe/internal/OutputMatcher;", "isRealtimeTimebase", "isSensorTimebase", "isDefaultTimebase", "isVideoEncodeUsage", "isHwComposerUsage", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:121:0x00f7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:0x0121 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:125:? A[LOOP:2: B:70:0x00fd->B:125:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:23:0x0053  */
        /* JADX WARN: Code duplicated, block: B:26:0x0057  */
        /* JADX WARN: Code duplicated, block: B:28:0x005f  */
        /* JADX WARN: Code duplicated, block: B:33:0x0076  */
        /* JADX WARN: Code duplicated, block: B:35:0x007a  */
        /* JADX WARN: Code duplicated, block: B:40:0x0091  */
        /* JADX WARN: Code duplicated, block: B:42:0x0094  */
        /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:72:0x0103  */
        /* JADX WARN: Code duplicated, block: B:74:0x0115  */
        /* JADX WARN: Code duplicated, block: B:75:0x0117  */
        /* JADX WARN: Code duplicated, block: B:79:0x0124  */
        /* JADX WARN: Code duplicated, block: B:83:0x012e  */
        /* JADX WARN: Code duplicated, block: B:85:0x0136  */
        /* JADX WARN: Instruction removed from duplicated block: B:85:0x0136, please report this as an issue */
        @JvmStatic
        /* JADX INFO: renamed from: selectTimestampMatcher-5y4XNsE, reason: not valid java name */
        public final OutputMatcher m1010selectTimestampMatcher5y4XNsE(int cameraStreamId, CameraStream.Config cameraStreamConfig, ImageSourceConfig imageSourceConfig, boolean isCameraTimebaseRealtime, long realtimeToMonotonicOffsetNs) {
            boolean z;
            List<OutputStream.Config> outputs;
            Iterator<T> it;
            OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY;
            int iM666getTIMESTAMP_BASE_SENSOR6HVI0MA;
            boolean zM658equalsimpl0;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5 = false;
            if (isCameraTimebaseRealtime) {
                if (Build.VERSION.SDK_INT >= 33) {
                    List<OutputStream.Config> outputs2 = cameraStreamConfig.getOutputs();
                    if (!(outputs2 instanceof Collection) || !outputs2.isEmpty()) {
                        Iterator<T> it2 = outputs2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                OutputStream.Config config = (OutputStream.Config) it2.next();
                                if (config.getTimestampBase() != null) {
                                    OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY2 = config.getTimestampBase();
                                    if (timestampBaseM587getTimestampBasepcPfPbY2 == null ? false : OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY2.m661unboximpl(), OutputStream.TimestampBase.INSTANCE.m663getTIMESTAMP_BASE_DEFAULT6HVI0MA())) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z4 = true;
                                }
                                if (!z4) {
                                }
                            } else if (Build.VERSION.SDK_INT >= 29 || imageSourceConfig.getUsageFlags() == null || (imageSourceConfig.getUsageFlags().longValue() & 65536) == 0) {
                                if (Build.VERSION.SDK_INT >= 33 || imageSourceConfig.getUsageFlags() == null || (imageSourceConfig.getUsageFlags().longValue() & 2048) == 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    return OutputMatcher.INSTANCE.getEXACT();
                                }
                            }
                        }
                    } else if (Build.VERSION.SDK_INT >= 29) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            return OutputMatcher.INSTANCE.getEXACT();
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 33) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            return OutputMatcher.INSTANCE.getEXACT();
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return OutputMatcher.INSTANCE.getEXACT();
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 33) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return OutputMatcher.INSTANCE.getEXACT();
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    List<OutputStream.Config> outputs3 = cameraStreamConfig.getOutputs();
                    if (!(outputs3 instanceof Collection) || !outputs3.isEmpty()) {
                        Iterator<T> it3 = outputs3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = false;
                                break;
                            }
                            OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY3 = ((OutputStream.Config) it3.next()).getTimestampBase();
                            if (timestampBaseM587getTimestampBasepcPfPbY3 == null ? false : OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY3.m661unboximpl(), OutputStream.TimestampBase.INSTANCE.m665getTIMESTAMP_BASE_REALTIME6HVI0MA())) {
                                z3 = true;
                                break;
                            }
                        }
                    } else {
                        z3 = false;
                        break;
                    }
                    if (!z3) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            outputs = cameraStreamConfig.getOutputs();
                            if (!(outputs instanceof Collection) && outputs.isEmpty()) {
                                z2 = false;
                                break;
                            }
                            it = outputs.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                timestampBaseM587getTimestampBasepcPfPbY = ((OutputStream.Config) it.next()).getTimestampBase();
                                iM666getTIMESTAMP_BASE_SENSOR6HVI0MA = OutputStream.TimestampBase.INSTANCE.m666getTIMESTAMP_BASE_SENSOR6HVI0MA();
                                if (timestampBaseM587getTimestampBasepcPfPbY == null) {
                                    zM658equalsimpl0 = false;
                                } else {
                                    zM658equalsimpl0 = OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY.m661unboximpl(), iM666getTIMESTAMP_BASE_SENSOR6HVI0MA);
                                }
                                if (zM658equalsimpl0) {
                                    z2 = true;
                                    break;
                                }
                            }
                            if (z2) {
                                z5 = true;
                            }
                        }
                        if (!z5) {
                            if (Log.INSTANCE.getDEBUG_LOGGABLE()) {
                                android.util.Log.d(Log.TAG, "Configuring " + ((Object) StreamId.m777toStringimpl(cameraStreamId)) + " with inexact realtime-to-monotonic timestamp matching rules.");
                            }
                            return OutputMatcher.Companion.forTimestampsWithOffset$default(OutputMatcher.INSTANCE, realtimeToMonotonicOffsetNs, 0L, 2, null);
                        }
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 33) {
                        outputs = cameraStreamConfig.getOutputs();
                        if (!(outputs instanceof Collection)) {
                            it = outputs.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                timestampBaseM587getTimestampBasepcPfPbY = ((OutputStream.Config) it.next()).getTimestampBase();
                                iM666getTIMESTAMP_BASE_SENSOR6HVI0MA = OutputStream.TimestampBase.INSTANCE.m666getTIMESTAMP_BASE_SENSOR6HVI0MA();
                                if (timestampBaseM587getTimestampBasepcPfPbY == null) {
                                    zM658equalsimpl0 = false;
                                } else {
                                    zM658equalsimpl0 = OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY.m661unboximpl(), iM666getTIMESTAMP_BASE_SENSOR6HVI0MA);
                                }
                                if (zM658equalsimpl0) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            it = outputs.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                timestampBaseM587getTimestampBasepcPfPbY = ((OutputStream.Config) it.next()).getTimestampBase();
                                iM666getTIMESTAMP_BASE_SENSOR6HVI0MA = OutputStream.TimestampBase.INSTANCE.m666getTIMESTAMP_BASE_SENSOR6HVI0MA();
                                if (timestampBaseM587getTimestampBasepcPfPbY == null) {
                                    zM658equalsimpl0 = false;
                                } else {
                                    zM658equalsimpl0 = OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY.m661unboximpl(), iM666getTIMESTAMP_BASE_SENSOR6HVI0MA);
                                }
                                if (zM658equalsimpl0) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        if (z2) {
                            z5 = true;
                        }
                    }
                    if (!z5) {
                        if (Log.INSTANCE.getDEBUG_LOGGABLE()) {
                            android.util.Log.d(Log.TAG, "Configuring " + ((Object) StreamId.m777toStringimpl(cameraStreamId)) + " with inexact realtime-to-monotonic timestamp matching rules.");
                        }
                        return OutputMatcher.Companion.forTimestampsWithOffset$default(OutputMatcher.INSTANCE, realtimeToMonotonicOffsetNs, 0L, 2, null);
                    }
                }
                return OutputMatcher.INSTANCE.getEXACT();
            }
            if (Build.VERSION.SDK_INT >= 33) {
                List<OutputStream.Config> outputs4 = cameraStreamConfig.getOutputs();
                if (!(outputs4 instanceof Collection) || !outputs4.isEmpty()) {
                    Iterator<T> it4 = outputs4.iterator();
                    while (it4.hasNext()) {
                        OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY4 = ((OutputStream.Config) it4.next()).getTimestampBase();
                        if (timestampBaseM587getTimestampBasepcPfPbY4 == null ? false : OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY4.m661unboximpl(), OutputStream.TimestampBase.INSTANCE.m665getTIMESTAMP_BASE_REALTIME6HVI0MA())) {
                            if (Log.INSTANCE.getDEBUG_LOGGABLE()) {
                                android.util.Log.d(Log.TAG, "Configuring " + ((Object) StreamId.m777toStringimpl(cameraStreamId)) + " with inexact monotonic-to-realtime timestamp matching rules.");
                            }
                            return OutputMatcher.Companion.forTimestampsWithOffset$default(OutputMatcher.INSTANCE, -realtimeToMonotonicOffsetNs, 0L, 2, null);
                        }
                    }
                }
            }
            return OutputMatcher.INSTANCE.getEXACT();
        }

        private final boolean isRealtimeTimebase(CameraStream.Config config) {
            if (Build.VERSION.SDK_INT >= 33) {
                List<OutputStream.Config> outputs = config.getOutputs();
                if (!(outputs instanceof Collection) || !outputs.isEmpty()) {
                    Iterator<T> it = outputs.iterator();
                    while (it.hasNext()) {
                        OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY = ((OutputStream.Config) it.next()).getTimestampBase();
                        if (timestampBaseM587getTimestampBasepcPfPbY == null ? false : OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY.m661unboximpl(), OutputStream.TimestampBase.INSTANCE.m665getTIMESTAMP_BASE_REALTIME6HVI0MA())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private final boolean isSensorTimebase(CameraStream.Config config) {
            if (Build.VERSION.SDK_INT >= 33) {
                List<OutputStream.Config> outputs = config.getOutputs();
                if (!(outputs instanceof Collection) || !outputs.isEmpty()) {
                    Iterator<T> it = outputs.iterator();
                    while (it.hasNext()) {
                        OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY = ((OutputStream.Config) it.next()).getTimestampBase();
                        if (timestampBaseM587getTimestampBasepcPfPbY == null ? false : OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY.m661unboximpl(), OutputStream.TimestampBase.INSTANCE.m666getTIMESTAMP_BASE_SENSOR6HVI0MA())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private final boolean isDefaultTimebase(CameraStream.Config config) {
            if (Build.VERSION.SDK_INT < 33) {
                return true;
            }
            List<OutputStream.Config> outputs = config.getOutputs();
            if ((outputs instanceof Collection) && outputs.isEmpty()) {
                return true;
            }
            for (OutputStream.Config config2 : outputs) {
                if (config2.getTimestampBase() != null) {
                    OutputStream.TimestampBase timestampBaseM587getTimestampBasepcPfPbY = config2.getTimestampBase();
                    if (!(timestampBaseM587getTimestampBasepcPfPbY == null ? false : OutputStream.TimestampBase.m658equalsimpl0(timestampBaseM587getTimestampBasepcPfPbY.m661unboximpl(), OutputStream.TimestampBase.INSTANCE.m663getTIMESTAMP_BASE_DEFAULT6HVI0MA()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        private final boolean isVideoEncodeUsage(ImageSourceConfig imageSourceConfig) {
            return (Build.VERSION.SDK_INT < 29 || imageSourceConfig.getUsageFlags() == null || (imageSourceConfig.getUsageFlags().longValue() & 65536) == 0) ? false : true;
        }

        private final boolean isHwComposerUsage(ImageSourceConfig imageSourceConfig) {
            return (Build.VERSION.SDK_INT < 33 || imageSourceConfig.getUsageFlags() == null || (imageSourceConfig.getUsageFlags().longValue() & 2048) == 0) ? false : true;
        }
    }
}
