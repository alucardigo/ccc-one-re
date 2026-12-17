package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt;
import com.cccis.cccone.app.ml.TFLiteGpuThread;
import com.cccis.cccone.views.workFile.areas.totalLoss.navigation.TotalLossNavPathKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.common.strings.MaskFormatter;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.sse.ServerSentEventKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Marker;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.Tensor;
import sdk.pendo.io.x6.j;

/* JADX INFO: compiled from: PaddleTextPredictor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u0003123B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0019J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u001d\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0002\u0010#J!\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000f2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0002\u0010&J\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0002\u0010(JG\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010/2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u00064"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;", "", "model", "Lorg/tensorflow/lite/Interpreter;", "<init>", "(Lorg/tensorflow/lite/Interpreter;)V", "lock", "inputBuffer", "Ljava/nio/ByteBuffer;", "inputFloats", "Ljava/nio/FloatBuffer;", "pixelScratch", "", "outShape", "out3d", "", "", "[[[F", "out2d", "[[F", "predict", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor$Result;", "bitmap", "Landroid/graphics/Bitmap;", "allowedCharset", "", "charThreshold", "", "debugTag", "preprocessForRec", "crop", "selectRecOutputTensorIndex", "", "runRecognizerToLogits2D", "recInput", "(Ljava/nio/ByteBuffer;)[[F", "output3dFor", "shape", "([I)[[[F", "output2dFor", "([I)[[F", "ctcDecode", "Lkotlin/Pair;", "", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor$CharProb;", "logits", "allowedTokens", "", "([[FLjava/util/Set;F)Lkotlin/Pair;", "CharProb", TotalLossNavPathKt.ViewResult, "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaddleTextPredictor {
    public static final int INPUT_HEIGHT = 48;
    public static final int INPUT_WIDTH = 320;
    public static final int VOCAB_SIZE = 438;
    private ByteBuffer inputBuffer;
    private FloatBuffer inputFloats;
    private final Object lock;
    private final Interpreter model;
    private float[][] out2d;
    private float[][][] out3d;
    private int[] outShape;
    private int[] pixelScratch;
    public static final int $stable = 8;
    private static final List<String> VOCABULARY = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(""), (Iterable) CollectionsKt.listOf((Object[]) new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "!", "\"", MaskFormatter.MaskEntities.DigitMask, "$", "%", "&", "'", "(", ")", "*", Marker.ANY_NON_NULL_MARKER, ",", "-", ".", "/", ServerSentEventKt.COLON, ";", "<", "=", ">", "?", "@", "[", "\\", "]", "_", "`", "{", j.NEW_DELIMITER, "}", "^", "~", "©", "®", "℉", "№", "Ω", "℮", "™", "∆", "✓", "✔", "✗", "✘", "✕", "☑", "☒", "●", "▪", "▫", "◼", "▶", "◀", "⬆", "¤", "¦", "§", "¨", "ª", "«", "¬", "¯", "°", "²", "³", "´", "µ", "¶", "¸", "¹", "º", "»", "¼", "½", "¾", "¿", "×", "‐", "‑", "‒", "—", "―", "‖", "‗", "‘", "’", "‚", "‛", "“", "”", "„", "‟", "†", "‡", "‣", "․", "…", "‧", "‰", "‴", "‵", "‶", "‷", "‸", "‹", "›", "※", "‼", "‽", "‾", "−", "₤", "₡", "₹", "₽", "₴", "₿", "¢", "€", "£", "¥", "Ⅰ", "Ⅱ", "Ⅲ", "Ⅳ", "Ⅴ", "Ⅵ", "Ⅶ", "Ⅷ", "Ⅸ", "Ⅹ", "Ⅺ", "Ⅻ", "ⅰ", "ⅱ", "ⅲ", "ⅳ", "ⅴ", "ⅵ", "ⅶ", "ⅷ", "ⅸ", "ⅹ", "ⅺ", "ⅻ", "➀", "➁", "➂", "➃", "➄", "➅", "➆", "➇", "➈", "➉", "➊", "➋", "➌", "➍", "➎", "➏", "➐", "➑", "➒", "➓", "❶", "❷", "❸", "❹", "❺", "❻", "❼", "❽", "❾", "❿", "①", "②", "③", "④", "⑤", "⑥", "⑦", "⑧", "⑨", "⑩", "↑", "→", "↓", "↕", "←", "↔", "⇒", "⇐", "⇔", "∀", "∃", "∄", "∴", "∵", "∝", "∞", "∩", "∪", "∂", "∫", "∬", "∭", "∮", "∯", "∰", "∑", "∏", "√", "∛", "∜", "∱", "∲", "∳", "∶", "∷", "∼", "∖", "∗", "≈", "≠", "≡", "≤", "≥", "⊂", "⊃", "⊥", "⊾", "⊿", "□", "∥", "∋", "ƒ", "′", "″", "À", "Á", "Â", "Ã", "Ä", "Å", "Æ", "Ç", "È", "É", "Ê", "Ë", "Ì", "Í", "Î", "Ï", "Ð", "Ñ", "Ò", "Ó", "Ô", "Õ", "Ö", "Ø", "Ù", "Ú", "Û", "Ü", "Ý", "Þ", "à", "á", "â", "ã", "ä", "å", "æ", "ç", "è", "é", "ê", "ë", "ì", "í", "î", "ï", "ð", "ñ", "ò", "ó", "ô", "õ", "ö", "ø", "ù", "ú", "û", "ü", "ý", "þ", "ÿ", "Α", "Β", "Γ", "Δ", "Ε", "Ζ", "Η", "Θ", "Ι", "Κ", "Λ", "Μ", "Ν", "Ξ", "Ο", "Π", "Ρ", "Σ", "Τ", "Υ", "Φ", "Χ", "Ψ", "Ω", "α", "β", "γ", "δ", "ε", "ζ", "η", "θ", "ι", "κ", "λ", "μ", "ν", "ξ", "ο", "π", "ρ", "σ", "ς", "τ", "υ", "φ", "χ", "ψ", "ω", "Å", "ℏ", "⌀", "⍺", "⍵", "𝑢", "𝜓", "०", "‥", "︽", "﹥", "•", "÷", "∕", "∙", "⋅", "·", "±", "∓", "∟", "∠", "∡", "∢", "℧", "☺"})), (Iterable) CollectionsKt.listOf(ServerSentEventKt.SPACE));

    public PaddleTextPredictor(Interpreter model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.lock = new Object();
    }

    /* JADX INFO: compiled from: PaddleTextPredictor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor$CharProb;", "", FirebaseAnalytics.Param.CHARACTER, "", "probability", "", "<init>", "(CF)V", "getCharacter", "()C", "getProbability", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CharProb {
        public static final int $stable = 0;
        private final char character;
        private final float probability;

        public static /* synthetic */ CharProb copy$default(CharProb charProb, char c, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                c = charProb.character;
            }
            if ((i & 2) != 0) {
                f = charProb.probability;
            }
            return charProb.copy(c, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final char getCharacter() {
            return this.character;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getProbability() {
            return this.probability;
        }

        public final CharProb copy(char character, float probability) {
            return new CharProb(character, probability);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharProb)) {
                return false;
            }
            CharProb charProb = (CharProb) other;
            return this.character == charProb.character && Float.compare(this.probability, charProb.probability) == 0;
        }

        public int hashCode() {
            return (Character.hashCode(this.character) * 31) + Float.hashCode(this.probability);
        }

        public String toString() {
            return "CharProb(character=" + this.character + ", probability=" + this.probability + ")";
        }

        public CharProb(char c, float f) {
            this.character = c;
            this.probability = f;
        }

        public final char getCharacter() {
            return this.character;
        }

        public final float getProbability() {
            return this.probability;
        }
    }

    /* JADX INFO: compiled from: PaddleTextPredictor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor$Result;", "", "text", "", "confidence", "", "charProbs", "", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor$CharProb;", "<init>", "(Ljava/lang/String;FLjava/util/List;)V", "getText", "()Ljava/lang/String;", "getConfidence", "()F", "getCharProbs", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final List<CharProb> charProbs;
        private final float confidence;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, String str, float f, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = result.text;
            }
            if ((i & 2) != 0) {
                f = result.confidence;
            }
            if ((i & 4) != 0) {
                list = result.charProbs;
            }
            return result.copy(str, f, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getConfidence() {
            return this.confidence;
        }

        public final List<CharProb> component3() {
            return this.charProbs;
        }

        public final Result copy(String text, float confidence, List<CharProb> charProbs) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(charProbs, "charProbs");
            return new Result(text, confidence, charProbs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.text, result.text) && Float.compare(this.confidence, result.confidence) == 0 && Intrinsics.areEqual(this.charProbs, result.charProbs);
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + Float.hashCode(this.confidence)) * 31) + this.charProbs.hashCode();
        }

        public String toString() {
            return "Result(text=" + this.text + ", confidence=" + this.confidence + ", charProbs=" + this.charProbs + ")";
        }

        public Result(String text, float f, List<CharProb> charProbs) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(charProbs, "charProbs");
            this.text = text;
            this.confidence = f;
            this.charProbs = charProbs;
        }

        public final String getText() {
            return this.text;
        }

        public final float getConfidence() {
            return this.confidence;
        }

        public final List<CharProb> getCharProbs() {
            return this.charProbs;
        }
    }

    public static /* synthetic */ Result predict$default(PaddleTextPredictor paddleTextPredictor, Bitmap bitmap, String str, float f, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            f = 0.5f;
        }
        if ((i & 8) != 0) {
            str2 = "PaddleOCR";
        }
        return paddleTextPredictor.predict(bitmap, str, f, str2);
    }

    public final Result predict(Bitmap bitmap, String allowedCharset, float charThreshold, String debugTag) {
        Set<String> set;
        Result result;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(debugTag, "debugTag");
        synchronized (this.lock) {
            float[][] fArrRunRecognizerToLogits2D = runRecognizerToLogits2D(preprocessForRec(bitmap));
            float fAverageOfFloat = 0.0f;
            if (fArrRunRecognizerToLogits2D == null) {
                TracerKt.getTracerX().traceWarning(debugTag + ": failed to get logits, returning empty result");
                result = new Result("--", 0.0f, CollectionsKt.emptyList());
            } else {
                if (allowedCharset != null) {
                    String str = allowedCharset;
                    ArrayList arrayList = new ArrayList(str.length());
                    for (int i = 0; i < str.length(); i++) {
                        arrayList.add(String.valueOf(str.charAt(i)));
                    }
                    set = CollectionsKt.toSet(arrayList);
                } else {
                    set = null;
                }
                Pair<String, List<CharProb>> pairCtcDecode = ctcDecode(fArrRunRecognizerToLogits2D, set, charThreshold);
                String strComponent1 = pairCtcDecode.component1();
                List<CharProb> listComponent2 = pairCtcDecode.component2();
                if (!listComponent2.isEmpty()) {
                    List<CharProb> list = listComponent2;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Float.valueOf(((CharProb) it.next()).getProbability()));
                    }
                    fAverageOfFloat = (float) CollectionsKt.averageOfFloat(arrayList2);
                }
                ITracer.traceDebug$default(TracerKt.getTracerX(), debugTag + ": text='" + strComponent1 + "' conf=" + fAverageOfFloat + " chars=" + listComponent2.size(), null, 2, null);
                result = new Result(strComponent1, fAverageOfFloat, listComponent2);
            }
        }
        return result;
    }

    private final ByteBuffer preprocessForRec(Bitmap crop) {
        int iMin = Math.min((int) (crop.getWidth() * (48.0f / crop.getHeight())), INPUT_WIDTH);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(crop, iMin, 48, true);
        try {
            ByteBuffer byteBufferOrder = this.inputBuffer;
            if (byteBufferOrder == null) {
                byteBufferOrder = ByteBuffer.allocateDirect(184320).order(ByteOrder.nativeOrder());
                this.inputBuffer = byteBufferOrder;
                this.inputFloats = byteBufferOrder.asFloatBuffer();
            }
            FloatBuffer floatBuffer = this.inputFloats;
            Intrinsics.checkNotNull(floatBuffer);
            int[] iArr = this.pixelScratch;
            if (iArr == null) {
                iArr = new int[15360];
                this.pixelScratch = iArr;
            }
            bitmapCreateScaledBitmap.getPixels(iArr, 0, iMin, 0, 0, iMin, 48);
            byteBufferOrder.clear();
            for (int i = 0; i < 48; i++) {
                for (int i2 = 0; i2 < iMin; i2++) {
                    int i3 = iArr[(i * iMin) + i2];
                    int i4 = ((i * INPUT_WIDTH) + i2) * 3;
                    floatBuffer.put(i4, ((((i3 >> 16) & 255) / 255.0f) - 0.5f) / 0.5f);
                    floatBuffer.put(i4 + 1, ((((i3 >> 8) & 255) / 255.0f) - 0.5f) / 0.5f);
                    floatBuffer.put(i4 + 2, (((i3 & 255) / 255.0f) - 0.5f) / 0.5f);
                }
                for (int i5 = iMin; i5 < 320; i5++) {
                    int i6 = ((i * INPUT_WIDTH) + i5) * 3;
                    floatBuffer.put(i6, 0.0f);
                    floatBuffer.put(i6 + 1, 0.0f);
                    floatBuffer.put(i6 + 2, 0.0f);
                }
            }
            byteBufferOrder.rewind();
            Intrinsics.checkNotNull(byteBufferOrder);
            return byteBufferOrder;
        } finally {
            if (bitmapCreateScaledBitmap != crop) {
                FusionAICameraViewKt.safeRecycle(bitmapCreateScaledBitmap);
            }
        }
    }

    private final int selectRecOutputTensorIndex() {
        String strName;
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"softmax_0.tmp_0", "save_infer_model/scale_0.tmp_1", "logits", "output"});
        int outputTensorCount = this.model.getOutputTensorCount();
        int i = Integer.MIN_VALUE;
        int i2 = 0;
        for (int i3 = 0; i3 < outputTensorCount; i3++) {
            Tensor outputTensor = this.model.getOutputTensor(i3);
            int[] iArrShape = outputTensor.shape();
            Intrinsics.checkNotNull(iArrShape);
            Integer numLastOrNull = ArraysKt.lastOrNull(iArrShape);
            int i4 = -1;
            boolean z = (numLastOrNull != null ? numLastOrNull.intValue() : -1) == 438;
            try {
                strName = outputTensor.name();
            } catch (Throwable unused) {
                strName = "";
            }
            int i5 = z ? 1000 : 0;
            int i6 = 0;
            for (String str : listListOf) {
                Intrinsics.checkNotNull(strName);
                if (StringsKt.contains((CharSequence) strName, (CharSequence) str, true)) {
                    i4 = i6;
                    break;
                }
                i6++;
            }
            if (i4 >= 0) {
                i5 += 500 - i4;
            }
            if (iArrShape.length == 3) {
                i5 += 20;
            }
            if (iArrShape.length == 2) {
                i5 += 10;
            }
            if (i5 > i) {
                i2 = i3;
                i = i5;
            }
        }
        return i2;
    }

    private final float[][] runRecognizerToLogits2D(final ByteBuffer recInput) {
        int iSelectRecOutputTensorIndex = selectRecOutputTensorIndex();
        int[] iArrShape = this.model.getOutputTensor(iSelectRecOutputTensorIndex).shape();
        int length = iArrShape.length;
        if (length == 2) {
            int i = iArrShape[0];
            int i2 = iArrShape[1];
            if (i <= 0 || i2 <= 0) {
                return null;
            }
            Intrinsics.checkNotNull(iArrShape);
            float[][] fArrOutput2dFor = output2dFor(iArrShape);
            final HashMap map = new HashMap(1);
            map.put(Integer.valueOf(iSelectRecOutputTensorIndex), fArrOutput2dFor);
            TFLiteGpuThread.INSTANCE.runOn(this.model, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaddleTextPredictor.runRecognizerToLogits2D$lambda$1(this.f$0, recInput, map);
                }
            });
            return fArrOutput2dFor;
        }
        if (length != 3) {
            return null;
        }
        int i3 = iArrShape[0];
        int i4 = iArrShape[1];
        int i5 = iArrShape[2];
        if (i3 <= 0 || i4 <= 0 || i5 <= 0) {
            return null;
        }
        Intrinsics.checkNotNull(iArrShape);
        float[][][] fArrOutput3dFor = output3dFor(iArrShape);
        final HashMap map2 = new HashMap(1);
        map2.put(Integer.valueOf(iSelectRecOutputTensorIndex), fArrOutput3dFor);
        TFLiteGpuThread.INSTANCE.runOn(this.model, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaddleTextPredictor.runRecognizerToLogits2D$lambda$0(this.f$0, recInput, map2);
            }
        });
        return fArrOutput3dFor[0];
    }

    static final Unit runRecognizerToLogits2D$lambda$0(PaddleTextPredictor paddleTextPredictor, ByteBuffer byteBuffer, HashMap map) {
        paddleTextPredictor.model.runForMultipleInputsOutputs(new ByteBuffer[]{byteBuffer}, map);
        return Unit.INSTANCE;
    }

    static final Unit runRecognizerToLogits2D$lambda$1(PaddleTextPredictor paddleTextPredictor, ByteBuffer byteBuffer, HashMap map) {
        paddleTextPredictor.model.runForMultipleInputsOutputs(new ByteBuffer[]{byteBuffer}, map);
        return Unit.INSTANCE;
    }

    private final float[][][] output3dFor(int[] shape) {
        int[] iArr;
        float[][][] fArr = this.out3d;
        if (fArr != null && (iArr = this.outShape) != null && Arrays.equals(iArr, shape)) {
            return fArr;
        }
        int i = shape[0];
        float[][][] fArr2 = new float[i][][];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = shape[1];
            float[][] fArr3 = new float[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr3[i4] = new float[shape[2]];
            }
            fArr2[i2] = fArr3;
        }
        this.out3d = fArr2;
        this.out2d = null;
        int[] iArrCopyOf = Arrays.copyOf(shape, shape.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.outShape = iArrCopyOf;
        return fArr2;
    }

    private final float[][] output2dFor(int[] shape) {
        int[] iArr;
        float[][] fArr = this.out2d;
        if (fArr != null && (iArr = this.outShape) != null && Arrays.equals(iArr, shape)) {
            return fArr;
        }
        int i = shape[0];
        float[][] fArr2 = new float[i][];
        for (int i2 = 0; i2 < i; i2++) {
            fArr2[i2] = new float[shape[1]];
        }
        this.out2d = fArr2;
        this.out3d = null;
        int[] iArrCopyOf = Arrays.copyOf(shape, shape.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.outShape = iArrCopyOf;
        return fArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Pair ctcDecode$default(PaddleTextPredictor paddleTextPredictor, float[][] fArr, Set set, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            set = null;
        }
        return paddleTextPredictor.ctcDecode(fArr, set, f);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    private final Pair<String, List<CharProb>> ctcDecode(float[][] logits, Set<String> allowedTokens, float charThreshold) {
        String upperCase;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int length = logits.length;
        int i = -1;
        int i2 = 0;
        while (i2 < length) {
            float[] fArr = logits[i2];
            float f = fArr[0];
            int length2 = fArr.length;
            float f2 = f;
            int i3 = 0;
            for (int i4 = 1; i4 < length2; i4++) {
                float f3 = fArr[i4];
                if (f3 > f2) {
                    i3 = i4;
                    f2 = f3;
                }
            }
            if (i3 != i && i3 != 0 && f2 >= charThreshold) {
                List<String> list = VOCABULARY;
                String str = (i3 < 0 || i3 >= list.size()) ? "[" + i3 + "]" : list.get(i3);
                if (allowedTokens != null) {
                    upperCase = str.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = str;
                }
                if (allowedTokens != null && !allowedTokens.contains(str)) {
                    String upperCase2 = str.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    if (allowedTokens.contains(upperCase2)) {
                        sb.append(upperCase);
                        arrayList.add(new CharProb(upperCase.charAt(0), f2));
                    }
                } else {
                    sb.append(upperCase);
                    arrayList.add(new CharProb(upperCase.charAt(0), f2));
                }
            }
            i2++;
            i = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, ServerSentEventKt.SPACE, "", false, 4, (Object) null);
        if (strReplace$default.length() == 0) {
            strReplace$default = "--";
        }
        return new Pair<>(strReplace$default, arrayList);
    }
}
