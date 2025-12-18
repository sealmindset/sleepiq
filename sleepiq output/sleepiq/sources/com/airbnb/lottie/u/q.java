package com.airbnb.lottie.u;

import android.graphics.PointF;
import android.util.JsonReader;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* compiled from: KeyframeParser.java */
/* loaded from: classes.dex */
class q {
    private static final Interpolator a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    private static c.e.h<WeakReference<Interpolator>> f8849b;

    q() {
    }

    private static WeakReference<Interpolator> a(int i2) {
        WeakReference<Interpolator> g2;
        synchronized (q.class) {
            g2 = e().g(i2);
        }
        return g2;
    }

    static <T> com.airbnb.lottie.w.a<T> b(JsonReader jsonReader, com.airbnb.lottie.d dVar, float f2, j0<T> j0Var, boolean z) throws IOException {
        return z ? c(dVar, jsonReader, f2, j0Var) : d(jsonReader, f2, j0Var);
    }

    private static <T> com.airbnb.lottie.w.a<T> c(com.airbnb.lottie.d dVar, JsonReader jsonReader, float f2, j0<T> j0Var) throws IOException {
        Interpolator interpolator;
        jsonReader.beginObject();
        PointF pointF = null;
        PointF pointF2 = null;
        T t = null;
        T t2 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z = false;
        float f3 = 0.0f;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "e":
                    t2 = j0Var.a(jsonReader, f2);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case "i":
                    pointF2 = p.e(jsonReader, f2);
                    break;
                case "o":
                    pointF = p.e(jsonReader, f2);
                    break;
                case "s":
                    t = j0Var.a(jsonReader, f2);
                    break;
                case "t":
                    f3 = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointF4 = p.e(jsonReader, f2);
                    break;
                case "to":
                    pointF3 = p.e(jsonReader, f2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            interpolator = a;
            t2 = t;
        } else if (pointF == null || pointF2 == null) {
            interpolator = a;
        } else {
            float f4 = -f2;
            pointF.x = com.airbnb.lottie.v.e.b(pointF.x, f4, f2);
            pointF.y = com.airbnb.lottie.v.e.b(pointF.y, -100.0f, 100.0f);
            pointF2.x = com.airbnb.lottie.v.e.b(pointF2.x, f4, f2);
            float b2 = com.airbnb.lottie.v.e.b(pointF2.y, -100.0f, 100.0f);
            pointF2.y = b2;
            int g2 = com.airbnb.lottie.v.f.g(pointF.x, pointF.y, pointF2.x, b2);
            WeakReference<Interpolator> a2 = a(g2);
            Interpolator interpolator2 = a2 != null ? a2.get() : null;
            if (a2 == null || interpolator2 == null) {
                interpolator2 = androidx.core.view.e0.b.a(pointF.x / f2, pointF.y / f2, pointF2.x / f2, pointF2.y / f2);
                try {
                    f(g2, new WeakReference(interpolator2));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
            interpolator = interpolator2;
        }
        com.airbnb.lottie.w.a<T> aVar = new com.airbnb.lottie.w.a<>(dVar, t, t2, interpolator, f3, null);
        aVar.f8869i = pointF3;
        aVar.f8870j = pointF4;
        return aVar;
    }

    private static <T> com.airbnb.lottie.w.a<T> d(JsonReader jsonReader, float f2, j0<T> j0Var) throws IOException {
        return new com.airbnb.lottie.w.a<>(j0Var.a(jsonReader, f2));
    }

    private static c.e.h<WeakReference<Interpolator>> e() {
        if (f8849b == null) {
            f8849b = new c.e.h<>();
        }
        return f8849b;
    }

    private static void f(int i2, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f8849b.k(i2, weakReference);
        }
    }
}
