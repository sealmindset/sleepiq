package j;

import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;

/* compiled from: Options.kt */
/* loaded from: classes3.dex */
public final class t extends AbstractList<i> implements RandomAccess {

    /* renamed from: g, reason: collision with root package name */
    public static final a f22860g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private final i[] f22861h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f22862i;

    /* compiled from: Options.kt */
    public static final class a {
        private a() {
        }

        private final void a(long j2, f fVar, int i2, List<? extends i> list, int i3, int i4, List<Integer> list2) {
            int i5;
            int i6;
            int i7;
            int i8;
            f fVar2;
            int i9 = i2;
            if (!(i3 < i4)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i10 = i3; i10 < i4; i10++) {
                if (!(list.get(i10).P() >= i9)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            i iVar = list.get(i3);
            i iVar2 = list.get(i4 - 1);
            if (i9 == iVar.P()) {
                int intValue = list2.get(i3).intValue();
                int i11 = i3 + 1;
                i iVar3 = list.get(i11);
                i5 = i11;
                i6 = intValue;
                iVar = iVar3;
            } else {
                i5 = i3;
                i6 = -1;
            }
            if (iVar.x(i9) == iVar2.x(i9)) {
                int min = Math.min(iVar.P(), iVar2.P());
                int i12 = 0;
                for (int i13 = i9; i13 < min && iVar.x(i13) == iVar2.x(i13); i13++) {
                    i12++;
                }
                long c2 = j2 + c(fVar) + 2 + i12 + 1;
                fVar.writeInt(-i12);
                fVar.writeInt(i6);
                int i14 = i9 + i12;
                while (i9 < i14) {
                    fVar.writeInt(iVar.x(i9) & 255);
                    i9++;
                }
                if (i5 + 1 == i4) {
                    if (!(i14 == list.get(i5).P())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    fVar.writeInt(list2.get(i5).intValue());
                    return;
                } else {
                    f fVar3 = new f();
                    fVar.writeInt(((int) (c(fVar3) + c2)) * (-1));
                    a(c2, fVar3, i14, list, i5, i4, list2);
                    fVar.B0(fVar3);
                    return;
                }
            }
            int i15 = 1;
            for (int i16 = i5 + 1; i16 < i4; i16++) {
                if (list.get(i16 - 1).x(i9) != list.get(i16).x(i9)) {
                    i15++;
                }
            }
            long c3 = j2 + c(fVar) + 2 + (i15 * 2);
            fVar.writeInt(i15);
            fVar.writeInt(i6);
            for (int i17 = i5; i17 < i4; i17++) {
                byte x = list.get(i17).x(i9);
                if (i17 == i5 || x != list.get(i17 - 1).x(i9)) {
                    fVar.writeInt(x & 255);
                }
            }
            f fVar4 = new f();
            while (i5 < i4) {
                byte x2 = list.get(i5).x(i9);
                int i18 = i5 + 1;
                int i19 = i18;
                while (true) {
                    if (i19 >= i4) {
                        i7 = i4;
                        break;
                    } else {
                        if (x2 != list.get(i19).x(i9)) {
                            i7 = i19;
                            break;
                        }
                        i19++;
                    }
                }
                if (i18 == i7 && i9 + 1 == list.get(i5).P()) {
                    fVar.writeInt(list2.get(i5).intValue());
                    i8 = i7;
                    fVar2 = fVar4;
                } else {
                    fVar.writeInt(((int) (c3 + c(fVar4))) * (-1));
                    i8 = i7;
                    fVar2 = fVar4;
                    a(c3, fVar4, i9 + 1, list, i5, i7, list2);
                }
                fVar4 = fVar2;
                i5 = i8;
            }
            fVar.B0(fVar4);
        }

        static /* synthetic */ void b(a aVar, long j2, f fVar, int i2, List list, int i3, int i4, List list2, int i5, Object obj) {
            aVar.a((i5 & 1) != 0 ? 0L : j2, fVar, (i5 & 4) != 0 ? 0 : i2, list, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? list.size() : i4, list2);
        }

        private final long c(f fVar) {
            return fVar.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ee, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final j.t d(j.i... r17) {
            /*
                Method dump skipped, instructions count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: j.t.a.d(j.i[]):j.t");
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public /* synthetic */ t(i[] iVarArr, int[] iArr, kotlin.jvm.internal.g gVar) {
        this(iVarArr, iArr);
    }

    public static final t r(i... iVarArr) {
        return f22860g.d(iVarArr);
    }

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: c */
    public int getF25541i() {
        return this.f22861h.length;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof i) {
            return f((i) obj);
        }
        return false;
    }

    public /* bridge */ boolean f(i iVar) {
        return super.contains(iVar);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public i get(int i2) {
        return this.f22861h[i2];
    }

    public final i[] i() {
        return this.f22861h;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof i) {
            return o((i) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof i) {
            return q((i) obj);
        }
        return -1;
    }

    public final int[] n() {
        return this.f22862i;
    }

    public /* bridge */ int o(i iVar) {
        return super.indexOf(iVar);
    }

    public /* bridge */ int q(i iVar) {
        return super.lastIndexOf(iVar);
    }

    private t(i[] iVarArr, int[] iArr) {
        this.f22861h = iVarArr;
        this.f22862i = iArr;
    }
}
