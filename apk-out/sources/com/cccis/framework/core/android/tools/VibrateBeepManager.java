package com.cccis.framework.core.android.tools;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Vibrator;
import com.cccis.framework.core.R;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.common.api.Tracer;
import io.ktor.http.ContentType;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VibrateBeepManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0013J\u0006\u0010\u0019\u001a\u00020\u0013J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000fJ\u0006\u0010\u001f\u001a\u00020\u0017J\b\u0010 \u001a\u00020\u000bH\u0002J\"\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0016J\u0012\u0010&\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010'\u001a\u00020\u0017H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/cccis/framework/core/android/tools/VibrateBeepManager;", "Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "MIN_BEEP_VOLUME", "", "MAX_BEEP_VOLUME", "BEEP_VOLUME_RANGE", "VIBRATE_DURATION", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "MAX_MEDIA_VOLUME", "", "MIN_MEDIA_VOLUME", "MIN_MEDIA_PERCENT", "vibrateAndBeep", "", "getRingerMode", "getMediaVolume", "restart", "setupMediaPlayer", "buildMediaPlayer", "vibrate", "duration", "beep", "calculatePlayerVolume", "onError", "", "mp", "what", "extra", "onCompletion", "close", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VibrateBeepManager implements IVibrateBeepManager, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private final float BEEP_VOLUME_RANGE;
    private final float MAX_BEEP_VOLUME;
    private final int MAX_MEDIA_VOLUME;
    private final float MIN_BEEP_VOLUME;
    private final float MIN_MEDIA_PERCENT;
    private final int MIN_MEDIA_VOLUME;
    private final long VIBRATE_DURATION;
    private final Context context;
    private MediaPlayer mediaPlayer;

    @Inject
    public VibrateBeepManager(@ForApplication Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.MIN_BEEP_VOLUME = 0.04f;
        this.MAX_BEEP_VOLUME = 0.1f;
        this.BEEP_VOLUME_RANGE = 0.1f - 0.04f;
        this.VIBRATE_DURATION = 200L;
        this.MIN_MEDIA_VOLUME = 1;
        Object systemService = context.getSystemService(ContentType.Audio.TYPE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        int streamMaxVolume = ((AudioManager) systemService).getStreamMaxVolume(3);
        this.MAX_MEDIA_VOLUME = streamMaxVolume;
        this.MIN_MEDIA_PERCENT = (1 + 0.0f) / streamMaxVolume;
        setupMediaPlayer();
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.cccis.framework.core.android.tools.IVibrateBeepManager
    public void vibrateAndBeep() {
        int ringerMode = getRingerMode();
        if (ringerMode == 0 || ringerMode == 1) {
            vibrate(this.VIBRATE_DURATION);
        } else {
            if (ringerMode != 2) {
                return;
            }
            vibrate(this.VIBRATE_DURATION);
            if (getMediaVolume() > 0) {
                beep();
            }
        }
    }

    public final int getRingerMode() {
        Object systemService = this.context.getSystemService(ContentType.Audio.TYPE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return ((AudioManager) systemService).getRingerMode();
    }

    public final int getMediaVolume() {
        Object systemService = this.context.getSystemService(ContentType.Audio.TYPE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return ((AudioManager) systemService).getStreamVolume(3);
    }

    @Override // com.cccis.framework.core.android.tools.IVibrateBeepManager
    public void restart() {
        setupMediaPlayer();
    }

    private final synchronized void setupMediaPlayer() {
        this.mediaPlayer = buildMediaPlayer();
    }

    private final MediaPlayer buildMediaPlayer() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnErrorListener(this);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.context.getResources().openRawResourceFd(R.raw.beep);
            try {
                AssetFileDescriptor assetFileDescriptor = assetFileDescriptorOpenRawResourceFd;
                mediaPlayer.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(assetFileDescriptorOpenRawResourceFd, null);
                float fCalculatePlayerVolume = calculatePlayerVolume();
                mediaPlayer.setVolume(fCalculatePlayerVolume, fCalculatePlayerVolume);
                mediaPlayer.prepare();
                return mediaPlayer;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(assetFileDescriptorOpenRawResourceFd, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            Tracer.traceError(e, "could not create MediaPlayer", new Object[0]);
            mediaPlayer.release();
            return null;
        }
    }

    public final synchronized void vibrate(long duration) {
        Object systemService = this.context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(duration);
        }
    }

    public final synchronized void beep() {
        float fCalculatePlayerVolume = calculatePlayerVolume();
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(fCalculatePlayerVolume, fCalculatePlayerVolume);
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.start();
        }
    }

    private final float calculatePlayerVolume() {
        int mediaVolume = getMediaVolume();
        if (mediaVolume <= 0) {
            return 0.0f;
        }
        return Math.min(this.MIN_BEEP_VOLUME + Math.min(this.BEEP_VOLUME_RANGE * Math.min(mediaVolume / (this.MAX_MEDIA_VOLUME + 0.0f), this.MIN_MEDIA_PERCENT), 0.0f), this.MAX_BEEP_VOLUME);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public synchronized boolean onError(MediaPlayer mp, int what, int extra) {
        try {
            if (what == 100) {
                if (mp != null) {
                    mp.release();
                }
                this.mediaPlayer = null;
                setupMediaPlayer();
                Tracer.traceDebug("media server died, recreating MediaPlayer", new Object[0]);
            } else {
                Tracer.traceWarning("unknown media-player error. code=" + what + " extra=" + extra, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        if (mp != null) {
            mp.seekTo(0);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            this.mediaPlayer = null;
        }
    }
}
