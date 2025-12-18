package com.airbnb.lottie.u;

import android.graphics.PointF;
import android.util.JsonReader;
import com.airbnb.lottie.s.j.i;
import java.io.IOException;

/* compiled from: PolystarShapeParser.java */
/* loaded from: classes.dex */
class z {
    static com.airbnb.lottie.s.j.i a(JsonReader jsonReader, com.airbnb.lottie.d dVar) throws IOException {
        String str = null;
        i.a aVar = null;
        com.airbnb.lottie.s.i.b bVar = null;
        com.airbnb.lottie.s.i.m<PointF, PointF> mVar = null;
        com.airbnb.lottie.s.i.b bVar2 = null;
        com.airbnb.lottie.s.i.b bVar3 = null;
        com.airbnb.lottie.s.i.b bVar4 = null;
        com.airbnb.lottie.s.i.b bVar5 = null;
        com.airbnb.lottie.s.i.b bVar6 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "p":
                    mVar = a.b(jsonReader, dVar);
                    break;
                case "r":
                    bVar2 = d.f(jsonReader, dVar, false);
                    break;
                case "ir":
                    bVar3 = d.e(jsonReader, dVar);
                    break;
                case "is":
                    bVar5 = d.f(jsonReader, dVar, false);
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                case "or":
                    bVar4 = d.e(jsonReader, dVar);
                    break;
                case "os":
                    bVar6 = d.f(jsonReader, dVar, false);
                    break;
                case "pt":
                    bVar = d.f(jsonReader, dVar, false);
                    break;
                case "sy":
                    aVar = i.a.g(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.s.j.i(str, aVar, bVar, mVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }
}
