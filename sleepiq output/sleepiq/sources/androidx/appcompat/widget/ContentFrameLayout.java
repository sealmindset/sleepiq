package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: f, reason: collision with root package name */
    private TypedValue f417f;

    /* renamed from: g, reason: collision with root package name */
    private TypedValue f418g;

    /* renamed from: h, reason: collision with root package name */
    private TypedValue f419h;

    /* renamed from: i, reason: collision with root package name */
    private TypedValue f420i;

    /* renamed from: j, reason: collision with root package name */
    private TypedValue f421j;

    /* renamed from: k, reason: collision with root package name */
    private TypedValue f422k;
    private final Rect l;
    private a m;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void b(int i2, int i3, int i4, int i5) {
        this.l.set(i2, i3, i4, i5);
        if (androidx.core.view.u.O(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f421j == null) {
            this.f421j = new TypedValue();
        }
        return this.f421j;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f422k == null) {
            this.f422k = new TypedValue();
        }
        return this.f422k;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f419h == null) {
            this.f419h = new TypedValue();
        }
        return this.f419h;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f420i == null) {
            this.f420i = new TypedValue();
        }
        return this.f420i;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f417f == null) {
            this.f417f = new TypedValue();
        }
        return this.f417f;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f418g == null) {
            this.f418g = new TypedValue();
        }
        return this.f418g;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.m;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.m;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.m = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.l = new Rect();
    }
}
