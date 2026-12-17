package com.airbnb.epoxy;

import android.os.Handler;
import androidx.recyclerview.widget.DiffUtil;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
class AsyncEpoxyDiffer {
    private final DiffUtil.ItemCallback<EpoxyModel<?>> diffCallback;
    private final Executor executor;
    private volatile List<? extends EpoxyModel<?>> list;
    private final ResultCallback resultCallback;
    private final GenerationTracker generationTracker = new GenerationTracker();
    private volatile List<? extends EpoxyModel<?>> readOnlyList = Collections.EMPTY_LIST;

    interface ResultCallback {
        void onResult(DiffResult diffResult);
    }

    AsyncEpoxyDiffer(Handler handler, ResultCallback resultCallback, DiffUtil.ItemCallback<EpoxyModel<?>> itemCallback) {
        this.executor = new HandlerExecutor(handler);
        this.resultCallback = resultCallback;
        this.diffCallback = itemCallback;
    }

    public List<? extends EpoxyModel<?>> getCurrentList() {
        return this.readOnlyList;
    }

    public boolean cancelDiff() {
        return this.generationTracker.finishMaxGeneration();
    }

    public boolean isDiffInProgress() {
        return this.generationTracker.hasUnfinishedGeneration();
    }

    public synchronized boolean forceListOverride(List<EpoxyModel<?>> list) {
        boolean zCancelDiff;
        zCancelDiff = cancelDiff();
        tryLatchList(list, this.generationTracker.incrementAndGetNextScheduled());
        return zCancelDiff;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void submitList(final java.util.List<? extends com.airbnb.epoxy.EpoxyModel<?>> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            monitor-enter(r7)
            com.airbnb.epoxy.AsyncEpoxyDiffer$GenerationTracker r0 = r7.generationTracker     // Catch: java.lang.Throwable -> L58
            int r4 = r0.incrementAndGetNextScheduled()     // Catch: java.lang.Throwable -> L58
            java.util.List<? extends com.airbnb.epoxy.EpoxyModel<?>> r6 = r7.list     // Catch: java.lang.Throwable -> L58
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L58
            if (r8 != r6) goto L14
            com.airbnb.epoxy.DiffResult r0 = com.airbnb.epoxy.DiffResult.noOp(r6)
            r7.onRunCompleted(r4, r8, r0)
            return
        L14:
            if (r8 == 0) goto L44
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L1d
            goto L44
        L1d:
            if (r6 == 0) goto L3a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L26
            goto L3a
        L26:
            com.airbnb.epoxy.AsyncEpoxyDiffer$DiffCallback r3 = new com.airbnb.epoxy.AsyncEpoxyDiffer$DiffCallback
            androidx.recyclerview.widget.DiffUtil$ItemCallback<com.airbnb.epoxy.EpoxyModel<?>> r0 = r7.diffCallback
            r3.<init>(r6, r8, r0)
            java.util.concurrent.Executor r0 = r7.executor
            com.airbnb.epoxy.AsyncEpoxyDiffer$1 r1 = new com.airbnb.epoxy.AsyncEpoxyDiffer$1
            r2 = r7
            r5 = r8
            r1.<init>()
            r0.execute(r1)
            return
        L3a:
            r2 = r7
            r5 = r8
            com.airbnb.epoxy.DiffResult r7 = com.airbnb.epoxy.DiffResult.inserted(r5)
            r2.onRunCompleted(r4, r5, r7)
            return
        L44:
            r2 = r7
            r7 = 0
            if (r6 == 0) goto L53
            boolean r8 = r6.isEmpty()
            if (r8 != 0) goto L53
            com.airbnb.epoxy.DiffResult r8 = com.airbnb.epoxy.DiffResult.clear(r6)
            goto L54
        L53:
            r8 = r7
        L54:
            r2.onRunCompleted(r4, r7, r8)
            return
        L58:
            r0 = move-exception
            r2 = r7
        L5a:
            r7 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5d
            throw r7
        L5d:
            r0 = move-exception
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.epoxy.AsyncEpoxyDiffer.submitList(java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRunCompleted(final int i, final List<? extends EpoxyModel<?>> list, final DiffResult diffResult) {
        MainThreadExecutor.ASYNC_INSTANCE.execute(new Runnable() { // from class: com.airbnb.epoxy.AsyncEpoxyDiffer.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zTryLatchList = AsyncEpoxyDiffer.this.tryLatchList(list, i);
                if (diffResult == null || !zTryLatchList) {
                    return;
                }
                AsyncEpoxyDiffer.this.resultCallback.onResult(diffResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean tryLatchList(List<? extends EpoxyModel<?>> list, int i) {
        if (!this.generationTracker.finishGeneration(i)) {
            return false;
        }
        this.list = list;
        if (list == null) {
            this.readOnlyList = Collections.EMPTY_LIST;
        } else {
            this.readOnlyList = Collections.unmodifiableList(list);
        }
        return true;
    }

    private static class GenerationTracker {
        private volatile int maxFinishedGeneration;
        private volatile int maxScheduledGeneration;

        private GenerationTracker() {
        }

        synchronized int incrementAndGetNextScheduled() {
            int i;
            i = this.maxScheduledGeneration + 1;
            this.maxScheduledGeneration = i;
            return i;
        }

        synchronized boolean finishMaxGeneration() {
            boolean zHasUnfinishedGeneration;
            zHasUnfinishedGeneration = hasUnfinishedGeneration();
            this.maxFinishedGeneration = this.maxScheduledGeneration;
            return zHasUnfinishedGeneration;
        }

        synchronized boolean hasUnfinishedGeneration() {
            return this.maxScheduledGeneration > this.maxFinishedGeneration;
        }

        synchronized boolean finishGeneration(int i) {
            boolean z;
            z = this.maxScheduledGeneration == i && i > this.maxFinishedGeneration;
            if (z) {
                this.maxFinishedGeneration = i;
            }
            return z;
        }
    }

    private static class DiffCallback extends DiffUtil.Callback {
        private final DiffUtil.ItemCallback<EpoxyModel<?>> diffCallback;
        final List<? extends EpoxyModel<?>> newList;
        final List<? extends EpoxyModel<?>> oldList;

        DiffCallback(List<? extends EpoxyModel<?>> list, List<? extends EpoxyModel<?>> list2, DiffUtil.ItemCallback<EpoxyModel<?>> itemCallback) {
            this.oldList = list;
            this.newList = list2;
            this.diffCallback = itemCallback;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return this.oldList.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.newList.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i, int i2) {
            return this.diffCallback.areItemsTheSame(this.oldList.get(i), this.newList.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int i, int i2) {
            return this.diffCallback.areContentsTheSame(this.oldList.get(i), this.newList.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public Object getChangePayload(int i, int i2) {
            return this.diffCallback.getChangePayload(this.oldList.get(i), this.newList.get(i2));
        }
    }
}
