package rx.s;

import rx.e;
import rx.f;

/* compiled from: Subject.java */
/* loaded from: classes.dex */
public abstract class d<T, R> extends rx.e<R> implements f<T> {
    protected d(e.a<R> aVar) {
        super(aVar);
    }

    public final c<T, R> f1() {
        return getClass() == c.class ? (c) this : new c<>(this);
    }
}
