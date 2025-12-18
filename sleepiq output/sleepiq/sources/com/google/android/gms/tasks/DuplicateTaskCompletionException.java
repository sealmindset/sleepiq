package com.google.android.gms.tasks;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.2 */
/* loaded from: classes2.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(Task<?> task) {
        if (!task.m()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception i2 = task.i();
        return new DuplicateTaskCompletionException("Complete with: ".concat(i2 != null ? "failure" : task.n() ? "result ".concat(String.valueOf(task.j())) : task.l() ? "cancellation" : "unknown issue"), i2);
    }
}
