package com.google.firebase.ml.vision.document;

import android.graphics.Rect;
import com.google.android.gms.internal.firebase_ml.zzkm;
import com.google.android.gms.internal.firebase_ml.zzkt;
import com.google.android.gms.internal.firebase_ml.zzle;
import com.google.android.gms.internal.firebase_ml.zzlf;
import com.google.android.gms.internal.firebase_ml.zzlk;
import com.google.android.gms.internal.firebase_ml.zzll;
import com.google.android.gms.internal.firebase_ml.zzln;
import com.google.android.gms.internal.firebase_ml.zzlq;
import com.google.android.gms.internal.firebase_ml.zzms;
import com.google.android.gms.internal.firebase_ml.zzmw;
import com.google.android.gms.internal.firebase_ml.zzrq;
import com.google.android.gms.internal.firebase_ml.zzsy;
import com.google.firebase.ml.vision.text.RecognizedLanguage;
import io.ktor.sse.ServerSentEventKt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseVisionDocumentText {
    private static final FirebaseVisionDocumentText zzbsl = new FirebaseVisionDocumentText("", new ArrayList());
    private final List<Block> blocks;
    private final String text;

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static class Block extends DocumentTextBase {
        private final List<Paragraph> paragraphs;

        public List<Paragraph> getParagraphs() {
            return this.paragraphs;
        }

        private Block(List<RecognizedLanguage> list, RecognizedBreak recognizedBreak, Rect rect, List<Paragraph> list2, String str, Float f) {
            super(list, recognizedBreak, rect, str, f);
            this.paragraphs = list2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Block zza(zzkm zzkmVar, float f) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            List<RecognizedLanguage> listZze = zzsy.zze(zzkmVar.zzim());
            if (zzkmVar.getParagraphs() != null) {
                for (zzle zzleVar : zzkmVar.getParagraphs()) {
                    if (zzleVar != null) {
                        Paragraph paragraphZza = Paragraph.zza(zzleVar, f);
                        if (sb.length() != 0) {
                            sb.append("\n");
                        }
                        sb.append(paragraphZza.getText());
                        arrayList.add(paragraphZza);
                    }
                }
            }
            return new Block(listZze, new RecognizedBreak(), zzrq.zza(zzkmVar.zzil(), f), arrayList, sb.toString(), zzkmVar.getConfidence());
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Float getConfidence() {
            return super.getConfidence();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ RecognizedBreak getRecognizedBreak() {
            return super.getRecognizedBreak();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ List getRecognizedLanguages() {
            return super.getRecognizedLanguages();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Rect getBoundingBox() {
            return super.getBoundingBox();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ String getText() {
            return super.getText();
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static class Paragraph extends DocumentTextBase {
        private final List<Word> words;

        public List<Word> getWords() {
            return this.words;
        }

        private Paragraph(List<RecognizedLanguage> list, RecognizedBreak recognizedBreak, Rect rect, List<Word> list2, String str, Float f) {
            super(list, recognizedBreak, rect, str, f);
            this.words = list2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Paragraph zza(zzle zzleVar, float f) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            List<RecognizedLanguage> listZze = zzsy.zze(zzleVar.zzim());
            if (zzleVar.getWords() != null) {
                for (zzlq zzlqVar : zzleVar.getWords()) {
                    if (zzlqVar != null) {
                        Word wordZza = Word.zza(zzlqVar, f);
                        sb.append(wordZza.getText());
                        sb.append(FirebaseVisionDocumentText.zza(wordZza.getRecognizedBreak()));
                        arrayList.add(wordZza);
                    }
                }
            }
            return new Paragraph(listZze, new RecognizedBreak(), zzrq.zza(zzleVar.zzil(), f), arrayList, sb.toString(), zzleVar.getConfidence());
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Float getConfidence() {
            return super.getConfidence();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ RecognizedBreak getRecognizedBreak() {
            return super.getRecognizedBreak();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ List getRecognizedLanguages() {
            return super.getRecognizedLanguages();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Rect getBoundingBox() {
            return super.getBoundingBox();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ String getText() {
            return super.getText();
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static class RecognizedBreak {
        public static final int EOL_SURE_SPACE = 3;
        public static final int HYPHEN = 4;
        public static final int LINE_BREAK = 5;
        public static final int SPACE = 1;
        public static final int SURE_SPACE = 2;
        public static final int UNKNOWN = 0;
        private final int type;
        private final boolean zzbso;

        /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
        @Retention(RetentionPolicy.CLASS)
        public @interface BreakType {
        }

        public int getDetectedBreakType() {
            return this.type;
        }

        public boolean getIsPrefix() {
            return this.zzbso;
        }

        private RecognizedBreak(int i, boolean z) {
            this.type = i;
            this.zzbso = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:37:0x006f  */
        public static RecognizedBreak zzc(zzln zzlnVar) {
            int i;
            if (zzlnVar == null || zzlnVar.zzix() == null) {
                return null;
            }
            if (zzlnVar.zzix().getType() != null) {
                String type = zzlnVar.zzix().getType();
                type.hashCode();
                i = 4;
                switch (type) {
                    case "SURE_SPACE":
                        i = 2;
                        break;
                    case "EOL_SURE_SPACE":
                        i = 3;
                        break;
                    case "SPACE":
                        i = 1;
                        break;
                    case "LINE_BREAK":
                        i = 5;
                        break;
                    case "HYPHEN":
                        break;
                    default:
                        i = 0;
                        break;
                }
            } else {
                i = 0;
            }
            return new RecognizedBreak(i, zzlnVar.zzix().zzip() != null ? zzlnVar.zzix().zzip().booleanValue() : false);
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static class Word extends DocumentTextBase {
        private final List<Symbol> symbols;

        public List<Symbol> getSymbols() {
            return this.symbols;
        }

        private Word(List<RecognizedLanguage> list, RecognizedBreak recognizedBreak, Rect rect, List<Symbol> list2, String str, Float f) {
            super(list, recognizedBreak, rect, str, f);
            this.symbols = list2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Word zza(zzlq zzlqVar, float f) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            List<RecognizedLanguage> listZze = zzsy.zze(zzlqVar.zzim());
            RecognizedBreak recognizedBreak = null;
            if (zzlqVar.getSymbols() != null) {
                for (zzll zzllVar : zzlqVar.getSymbols()) {
                    if (zzllVar != null) {
                        Symbol symbolZza = Symbol.zza(zzllVar, f);
                        RecognizedBreak recognizedBreak2 = symbolZza.getRecognizedBreak();
                        sb.append(symbolZza.getText());
                        arrayList.add(Symbol.zza(zzllVar, f));
                        recognizedBreak = recognizedBreak2;
                    }
                }
            }
            return new Word(listZze, recognizedBreak, zzrq.zza(zzlqVar.zzil(), f), arrayList, sb.toString(), zzlqVar.getConfidence());
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Float getConfidence() {
            return super.getConfidence();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ RecognizedBreak getRecognizedBreak() {
            return super.getRecognizedBreak();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ List getRecognizedLanguages() {
            return super.getRecognizedLanguages();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Rect getBoundingBox() {
            return super.getBoundingBox();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ String getText() {
            return super.getText();
        }
    }

    public List<Block> getBlocks() {
        return this.blocks;
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static class Symbol extends DocumentTextBase {
        private Symbol(List<RecognizedLanguage> list, RecognizedBreak recognizedBreak, Rect rect, String str, Float f) {
            super(list, recognizedBreak, rect, str, f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Symbol zza(zzll zzllVar, float f) {
            return new Symbol(FirebaseVisionDocumentText.zza(zzllVar.zzim()), RecognizedBreak.zzc(zzllVar.zzim()), zzrq.zza(zzllVar.zzil(), f), zzrq.zzcd(zzllVar.getText()), zzllVar.getConfidence());
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Float getConfidence() {
            return super.getConfidence();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ RecognizedBreak getRecognizedBreak() {
            return super.getRecognizedBreak();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ List getRecognizedLanguages() {
            return super.getRecognizedLanguages();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ Rect getBoundingBox() {
            return super.getBoundingBox();
        }

        @Override // com.google.firebase.ml.vision.document.FirebaseVisionDocumentText.DocumentTextBase
        public /* bridge */ /* synthetic */ String getText() {
            return super.getText();
        }
    }

    public String getText() {
        return zzms.zzbb(this.text);
    }

    private FirebaseVisionDocumentText(String str, List<Block> list) {
        this.text = str;
        this.blocks = list;
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    static class DocumentTextBase {
        private final Float confidence;
        private final String text;
        private final Rect zzbrq;
        private final List<RecognizedLanguage> zzbsm;
        private final RecognizedBreak zzbsn;

        DocumentTextBase(List<RecognizedLanguage> list, RecognizedBreak recognizedBreak, Rect rect, String str, Float f) {
            this.text = str;
            this.zzbsm = list;
            this.zzbsn = recognizedBreak;
            this.zzbrq = rect;
            this.confidence = f;
        }

        public String getText() {
            return this.text;
        }

        public Rect getBoundingBox() {
            return this.zzbrq;
        }

        public List<RecognizedLanguage> getRecognizedLanguages() {
            return this.zzbsm;
        }

        public RecognizedBreak getRecognizedBreak() {
            return this.zzbsn;
        }

        public Float getConfidence() {
            return this.confidence;
        }
    }

    static FirebaseVisionDocumentText zza(zzlk zzlkVar, float f) {
        if (zzlkVar == null) {
            return zzbsl;
        }
        String strZzcd = zzrq.zzcd(zzlkVar.getText());
        ArrayList arrayList = new ArrayList();
        if (zzlkVar.getPages() != null) {
            for (zzlf zzlfVar : zzlkVar.getPages()) {
                if (zzlfVar != null) {
                    for (zzkm zzkmVar : zzlfVar.getBlocks()) {
                        if (zzkmVar != null) {
                            arrayList.add(Block.zza(zzkmVar, f));
                        }
                    }
                }
            }
        }
        return new FirebaseVisionDocumentText(strZzcd, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<RecognizedLanguage> zza(zzln zzlnVar) {
        if (zzlnVar == null) {
            return zzmw.zzji();
        }
        ArrayList arrayList = new ArrayList();
        if (zzlnVar.zziy() != null) {
            Iterator<zzkt> it = zzlnVar.zziy().iterator();
            while (it.hasNext()) {
                RecognizedLanguage recognizedLanguageZza = RecognizedLanguage.zza(it.next());
                if (recognizedLanguageZza != null) {
                    arrayList.add(recognizedLanguageZza);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zza(RecognizedBreak recognizedBreak) {
        if (recognizedBreak == null) {
            return "";
        }
        int detectedBreakType = recognizedBreak.getDetectedBreakType();
        if (detectedBreakType == 1 || detectedBreakType == 2) {
            return ServerSentEventKt.SPACE;
        }
        if (detectedBreakType == 3) {
            return "\n";
        }
        if (detectedBreakType == 4) {
            return "-\n";
        }
        if (detectedBreakType != 5) {
            return "";
        }
        return "\n";
    }
}
