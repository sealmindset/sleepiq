package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSchema.java */
/* loaded from: classes.dex */
abstract class l1<T, B> {
    l1() {
    }

    abstract void a(B b2, int i2, int i3);

    abstract void b(B b2, int i2, long j2);

    abstract void c(B b2, int i2, T t);

    abstract void d(B b2, int i2, h hVar);

    abstract void e(B b2, int i2, long j2);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t);

    abstract int i(T t);

    abstract void j(Object obj);

    abstract T k(T t, T t2);

    final void l(B b2, e1 e1Var) throws IOException {
        while (e1Var.A() != Integer.MAX_VALUE && m(b2, e1Var)) {
        }
    }

    final boolean m(B b2, e1 e1Var) throws IOException {
        int tag = e1Var.getTag();
        int a = r1.a(tag);
        int b3 = r1.b(tag);
        if (b3 == 0) {
            e(b2, a, e1Var.L());
            return true;
        }
        if (b3 == 1) {
            b(b2, a, e1Var.f());
            return true;
        }
        if (b3 == 2) {
            d(b2, a, e1Var.C());
            return true;
        }
        if (b3 != 3) {
            if (b3 == 4) {
                return false;
            }
            if (b3 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            a(b2, a, e1Var.k());
            return true;
        }
        B n = n();
        int c2 = r1.c(a, 4);
        l(n, e1Var);
        if (c2 != e1Var.getTag()) {
            throw InvalidProtocolBufferException.a();
        }
        c(b2, a, r(n));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b2);

    abstract void p(Object obj, T t);

    abstract boolean q(e1 e1Var);

    abstract T r(B b2);

    abstract void s(T t, s1 s1Var) throws IOException;

    abstract void t(T t, s1 s1Var) throws IOException;
}
