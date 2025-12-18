package e.e.b.c.w;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.e;
import e.e.b.c.b;
import e.e.b.c.k;

/* compiled from: MaterialRadioButton.java */
/* loaded from: classes2.dex */
public class a extends AppCompatRadioButton {

    /* renamed from: i, reason: collision with root package name */
    private static final int f21080i = k.u;

    /* renamed from: j, reason: collision with root package name */
    private static final int[][] f21081j = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f21082k;
    private boolean l;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.y);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f21082k == null) {
            int c2 = e.e.b.c.q.a.c(this, b.f20971j);
            int c3 = e.e.b.c.q.a.c(this, b.l);
            int c4 = e.e.b.c.q.a.c(this, b.o);
            int[][] iArr = f21081j;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = e.e.b.c.q.a.f(c4, c2, 1.0f);
            iArr2[1] = e.e.b.c.q.a.f(c4, c3, 0.54f);
            iArr2[2] = e.e.b.c.q.a.f(c4, c3, 0.38f);
            iArr2[3] = e.e.b.c.q.a.f(c4, c3, 0.38f);
            this.f21082k = new ColorStateList(iArr, iArr2);
        }
        return this.f21082k;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l && e.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.l = z;
        if (z) {
            e.c(this, getMaterialThemeColorsTintList());
        } else {
            e.c(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = e.e.b.c.w.a.f21080i
            android.content.Context r8 = com.google.android.material.theme.a.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            int[] r2 = e.e.b.c.l.t3
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            int r10 = e.e.b.c.l.u3
            boolean r0 = r9.hasValue(r10)
            if (r0 == 0) goto L28
            android.content.res.ColorStateList r8 = e.e.b.c.x.c.a(r8, r9, r10)
            androidx.core.widget.e.c(r7, r8)
        L28:
            int r8 = e.e.b.c.l.v3
            boolean r8 = r9.getBoolean(r8, r6)
            r7.l = r8
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.e.b.c.w.a.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
