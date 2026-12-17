package external.sdk.pendo.io.mozilla.javascript;

import java.util.Iterator;
import java.util.concurrent.locks.StampedLock;

/* JADX INFO: loaded from: classes9.dex */
class ThreadSafeSlotMapContainer extends SlotMapContainer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final StampedLock lock;

    ThreadSafeSlotMapContainer() {
        this.lock = new StampedLock();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public void add(Slot slot) {
        long jWriteLock = this.lock.writeLock();
        try {
            checkMapSize();
            this.map.add(slot);
        } finally {
            this.lock.unlockWrite(jWriteLock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer
    protected void checkMapSize() {
        super.checkMapSize();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer
    public int dirtySize() {
        return this.map.size();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public boolean isEmpty() {
        long jTryOptimisticRead = this.lock.tryOptimisticRead();
        boolean zIsEmpty = this.map.isEmpty();
        if (this.lock.validate(jTryOptimisticRead)) {
            return zIsEmpty;
        }
        long lock = this.lock.readLock();
        try {
            return this.map.isEmpty();
        } finally {
            this.lock.unlockRead(lock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, java.lang.Iterable
    public Iterator<Slot> iterator() {
        return this.map.iterator();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public Slot modify(Object obj, int i, int i2) {
        long jWriteLock = this.lock.writeLock();
        try {
            checkMapSize();
            return this.map.modify(obj, i, i2);
        } finally {
            this.lock.unlockWrite(jWriteLock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public Slot query(Object obj, int i) {
        long jTryOptimisticRead = this.lock.tryOptimisticRead();
        Slot slotQuery = this.map.query(obj, i);
        if (this.lock.validate(jTryOptimisticRead)) {
            return slotQuery;
        }
        long lock = this.lock.readLock();
        try {
            return this.map.query(obj, i);
        } finally {
            this.lock.unlockRead(lock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer
    public long readLock() {
        return this.lock.readLock();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public void remove(Object obj, int i) {
        long jWriteLock = this.lock.writeLock();
        try {
            this.map.remove(obj, i);
        } finally {
            this.lock.unlockWrite(jWriteLock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public void replace(Slot slot, Slot slot2) {
        long jWriteLock = this.lock.writeLock();
        try {
            this.map.replace(slot, slot2);
        } finally {
            this.lock.unlockWrite(jWriteLock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer, external.sdk.pendo.io.mozilla.javascript.SlotMap
    public int size() {
        long jTryOptimisticRead = this.lock.tryOptimisticRead();
        int size = this.map.size();
        if (this.lock.validate(jTryOptimisticRead)) {
            return size;
        }
        long lock = this.lock.readLock();
        try {
            return this.map.size();
        } finally {
            this.lock.unlockRead(lock);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMapContainer
    public void unlockRead(long j) {
        this.lock.unlockRead(j);
    }

    ThreadSafeSlotMapContainer(int i) {
        super(i);
        this.lock = new StampedLock();
    }
}
