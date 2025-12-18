package c.g.b.k.m;

import c.g.b.k.d;
import c.g.b.k.e;
import c.g.b.k.m.f;
import c.g.b.k.m.p;

/* compiled from: HorizontalWidgetRun.java */
/* loaded from: classes.dex */
public class l extends p {

    /* renamed from: k, reason: collision with root package name */
    private static int[] f3120k = new int[2];

    /* compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p.b.values().length];
            a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(c.g.b.k.e eVar) {
        super(eVar);
        this.f3148h.f3107e = f.a.LEFT;
        this.f3149i.f3107e = f.a.RIGHT;
        this.f3146f = 0;
    }

    private void q(int[] iArr, int i2, int i3, int i4, int i5, float f2, int i6) {
        int i7 = i3 - i2;
        int i8 = i5 - i4;
        if (i6 != -1) {
            if (i6 == 0) {
                iArr[0] = (int) ((i8 * f2) + 0.5f);
                iArr[1] = i8;
                return;
            } else {
                if (i6 != 1) {
                    return;
                }
                iArr[0] = i7;
                iArr[1] = (int) ((i7 * f2) + 0.5f);
                return;
            }
        }
        int i9 = (int) ((i8 * f2) + 0.5f);
        int i10 = (int) ((i7 / f2) + 0.5f);
        if (i9 <= i7 && i8 <= i8) {
            iArr[0] = i9;
            iArr[1] = i8;
        } else {
            if (i7 > i7 || i10 > i8) {
                return;
            }
            iArr[0] = i7;
            iArr[1] = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x02bc, code lost:
    
        if (r14 != 1) goto L135;
     */
    @Override // c.g.b.k.m.p, c.g.b.k.m.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(c.g.b.k.m.d r17) {
        /*
            Method dump skipped, instructions count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.g.b.k.m.l.a(c.g.b.k.m.d):void");
    }

    @Override // c.g.b.k.m.p
    void d() {
        c.g.b.k.e I;
        c.g.b.k.e I2;
        c.g.b.k.e eVar = this.f3142b;
        if (eVar.f3067b) {
            this.f3145e.d(eVar.R());
        }
        if (this.f3145e.f3112j) {
            e.b bVar = this.f3144d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((I = this.f3142b.I()) != null && I.y() == e.b.FIXED) || I.y() == bVar2)) {
                b(this.f3148h, I.f3071f.f3148h, this.f3142b.I.e());
                b(this.f3149i, I.f3071f.f3149i, -this.f3142b.K.e());
                return;
            }
        } else {
            e.b y = this.f3142b.y();
            this.f3144d = y;
            if (y != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (y == bVar3 && (((I2 = this.f3142b.I()) != null && I2.y() == e.b.FIXED) || I2.y() == bVar3)) {
                    int R = (I2.R() - this.f3142b.I.e()) - this.f3142b.K.e();
                    b(this.f3148h, I2.f3071f.f3148h, this.f3142b.I.e());
                    b(this.f3149i, I2.f3071f.f3149i, -this.f3142b.K.e());
                    this.f3145e.d(R);
                    return;
                }
                if (this.f3144d == e.b.FIXED) {
                    this.f3145e.d(this.f3142b.R());
                }
            }
        }
        g gVar = this.f3145e;
        if (gVar.f3112j) {
            c.g.b.k.e eVar2 = this.f3142b;
            if (eVar2.f3067b) {
                c.g.b.k.d[] dVarArr = eVar2.Q;
                if (dVarArr[0].f3057f != null && dVarArr[1].f3057f != null) {
                    if (eVar2.Z()) {
                        this.f3148h.f3108f = this.f3142b.Q[0].e();
                        this.f3149i.f3108f = -this.f3142b.Q[1].e();
                        return;
                    }
                    f h2 = h(this.f3142b.Q[0]);
                    if (h2 != null) {
                        b(this.f3148h, h2, this.f3142b.Q[0].e());
                    }
                    f h3 = h(this.f3142b.Q[1]);
                    if (h3 != null) {
                        b(this.f3149i, h3, -this.f3142b.Q[1].e());
                    }
                    this.f3148h.f3104b = true;
                    this.f3149i.f3104b = true;
                    return;
                }
                if (dVarArr[0].f3057f != null) {
                    f h4 = h(dVarArr[0]);
                    if (h4 != null) {
                        b(this.f3148h, h4, this.f3142b.Q[0].e());
                        b(this.f3149i, this.f3148h, this.f3145e.f3109g);
                        return;
                    }
                    return;
                }
                if (dVarArr[1].f3057f != null) {
                    f h5 = h(dVarArr[1]);
                    if (h5 != null) {
                        b(this.f3149i, h5, -this.f3142b.Q[1].e());
                        b(this.f3148h, this.f3149i, -this.f3145e.f3109g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof c.g.b.k.h) || eVar2.I() == null || this.f3142b.m(d.b.CENTER).f3057f != null) {
                    return;
                }
                b(this.f3148h, this.f3142b.I().f3071f.f3148h, this.f3142b.S());
                b(this.f3149i, this.f3148h, this.f3145e.f3109g);
                return;
            }
        }
        if (this.f3144d == e.b.MATCH_CONSTRAINT) {
            c.g.b.k.e eVar3 = this.f3142b;
            int i2 = eVar3.q;
            if (i2 == 2) {
                c.g.b.k.e I3 = eVar3.I();
                if (I3 != null) {
                    g gVar2 = I3.f3072g.f3145e;
                    this.f3145e.l.add(gVar2);
                    gVar2.f3113k.add(this.f3145e);
                    g gVar3 = this.f3145e;
                    gVar3.f3104b = true;
                    gVar3.f3113k.add(this.f3148h);
                    this.f3145e.f3113k.add(this.f3149i);
                }
            } else if (i2 == 3) {
                if (eVar3.r == 3) {
                    this.f3148h.a = this;
                    this.f3149i.a = this;
                    n nVar = eVar3.f3072g;
                    nVar.f3148h.a = this;
                    nVar.f3149i.a = this;
                    gVar.a = this;
                    if (eVar3.b0()) {
                        this.f3145e.l.add(this.f3142b.f3072g.f3145e);
                        this.f3142b.f3072g.f3145e.f3113k.add(this.f3145e);
                        n nVar2 = this.f3142b.f3072g;
                        nVar2.f3145e.a = this;
                        this.f3145e.l.add(nVar2.f3148h);
                        this.f3145e.l.add(this.f3142b.f3072g.f3149i);
                        this.f3142b.f3072g.f3148h.f3113k.add(this.f3145e);
                        this.f3142b.f3072g.f3149i.f3113k.add(this.f3145e);
                    } else if (this.f3142b.Z()) {
                        this.f3142b.f3072g.f3145e.l.add(this.f3145e);
                        this.f3145e.f3113k.add(this.f3142b.f3072g.f3145e);
                    } else {
                        this.f3142b.f3072g.f3145e.l.add(this.f3145e);
                    }
                } else {
                    g gVar4 = eVar3.f3072g.f3145e;
                    gVar.l.add(gVar4);
                    gVar4.f3113k.add(this.f3145e);
                    this.f3142b.f3072g.f3148h.f3113k.add(this.f3145e);
                    this.f3142b.f3072g.f3149i.f3113k.add(this.f3145e);
                    g gVar5 = this.f3145e;
                    gVar5.f3104b = true;
                    gVar5.f3113k.add(this.f3148h);
                    this.f3145e.f3113k.add(this.f3149i);
                    this.f3148h.l.add(this.f3145e);
                    this.f3149i.l.add(this.f3145e);
                }
            }
        }
        c.g.b.k.e eVar4 = this.f3142b;
        c.g.b.k.d[] dVarArr2 = eVar4.Q;
        if (dVarArr2[0].f3057f != null && dVarArr2[1].f3057f != null) {
            if (eVar4.Z()) {
                this.f3148h.f3108f = this.f3142b.Q[0].e();
                this.f3149i.f3108f = -this.f3142b.Q[1].e();
                return;
            }
            f h6 = h(this.f3142b.Q[0]);
            f h7 = h(this.f3142b.Q[1]);
            h6.b(this);
            h7.b(this);
            this.f3150j = p.b.CENTER;
            return;
        }
        if (dVarArr2[0].f3057f != null) {
            f h8 = h(dVarArr2[0]);
            if (h8 != null) {
                b(this.f3148h, h8, this.f3142b.Q[0].e());
                c(this.f3149i, this.f3148h, 1, this.f3145e);
                return;
            }
            return;
        }
        if (dVarArr2[1].f3057f != null) {
            f h9 = h(dVarArr2[1]);
            if (h9 != null) {
                b(this.f3149i, h9, -this.f3142b.Q[1].e());
                c(this.f3148h, this.f3149i, -1, this.f3145e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof c.g.b.k.h) || eVar4.I() == null) {
            return;
        }
        b(this.f3148h, this.f3142b.I().f3071f.f3148h, this.f3142b.S());
        c(this.f3149i, this.f3148h, 1, this.f3145e);
    }

    @Override // c.g.b.k.m.p
    public void e() {
        f fVar = this.f3148h;
        if (fVar.f3112j) {
            this.f3142b.V0(fVar.f3109g);
        }
    }

    @Override // c.g.b.k.m.p
    void f() {
        this.f3143c = null;
        this.f3148h.c();
        this.f3149i.c();
        this.f3145e.c();
        this.f3147g = false;
    }

    @Override // c.g.b.k.m.p
    boolean m() {
        return this.f3144d != e.b.MATCH_CONSTRAINT || this.f3142b.q == 0;
    }

    void r() {
        this.f3147g = false;
        this.f3148h.c();
        this.f3148h.f3112j = false;
        this.f3149i.c();
        this.f3149i.f3112j = false;
        this.f3145e.f3112j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f3142b.r();
    }
}
