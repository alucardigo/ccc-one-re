package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: CharacterConfidence.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/CharacterConfidence;", "", FirebaseAnalytics.Param.CHARACTER, "", "probability", "", "<init>", "(CF)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ICFLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCharacter", "()C", "getProbability", "()F", "confidenceBucket", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/ConfidenceBucket;", "getConfidenceBucket", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/ConfidenceBucket;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class CharacterConfidence {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final char character;
    private final float probability;

    public static /* synthetic */ CharacterConfidence copy$default(CharacterConfidence characterConfidence, char c, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            c = characterConfidence.character;
        }
        if ((i & 2) != 0) {
            f = characterConfidence.probability;
        }
        return characterConfidence.copy(c, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final char getCharacter() {
        return this.character;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getProbability() {
        return this.probability;
    }

    public final CharacterConfidence copy(char character, float probability) {
        return new CharacterConfidence(character, probability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacterConfidence)) {
            return false;
        }
        CharacterConfidence characterConfidence = (CharacterConfidence) other;
        return this.character == characterConfidence.character && Float.compare(this.probability, characterConfidence.probability) == 0;
    }

    public int hashCode() {
        return (Character.hashCode(this.character) * 31) + Float.hashCode(this.probability);
    }

    public String toString() {
        return "CharacterConfidence(character=" + this.character + ", probability=" + this.probability + ")";
    }

    /* JADX INFO: compiled from: CharacterConfidence.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/CharacterConfidence$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/CharacterConfidence;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CharacterConfidence> serializer() {
            return CharacterConfidence$$serializer.INSTANCE;
        }
    }

    public CharacterConfidence(char c, float f) {
        this.character = c;
        this.probability = f;
    }

    public /* synthetic */ CharacterConfidence(int i, char c, float f, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, CharacterConfidence$$serializer.INSTANCE.getDescriptor());
        }
        this.character = c;
        this.probability = f;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(CharacterConfidence self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeCharElement(serialDesc, 0, self.character);
        output.encodeFloatElement(serialDesc, 1, self.probability);
    }

    public final char getCharacter() {
        return this.character;
    }

    public final float getProbability() {
        return this.probability;
    }

    public final ConfidenceBucket getConfidenceBucket() {
        float f = this.probability;
        if (f >= 0.85f) {
            return ConfidenceBucket.HIGH;
        }
        if (f >= 0.6f) {
            return ConfidenceBucket.MEDIUM;
        }
        return ConfidenceBucket.LOW;
    }
}
