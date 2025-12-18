package com.airbnb.lottie.u;

import android.util.JsonReader;
import com.airbnb.lottie.s.j.q;
import java.io.IOException;

/* compiled from: ShapeTrimPathParser.java */
/* loaded from: classes.dex */
class i0 {
    static com.airbnb.lottie.s.j.q a(JsonReader jsonReader, com.airbnb.lottie.d dVar) throws IOException {
        String str = null;
        q.a aVar = null;
        com.airbnb.lottie.s.i.b bVar = null;
        com.airbnb.lottie.s.i.b bVar2 = null;
        com.airbnb.lottie.s.i.b bVar3 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "e":
                    bVar2 = d.f(jsonReader, dVar, false);
                    break;
                case "m":
                    aVar = q.a.g(jsonReader.nextInt());
                    break;
                case "o":
                    bVar3 = d.f(jsonReader, dVar, false);
                    break;
                case "s":
                    bVar = d.f(jsonReader, dVar, false);
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.s.j.q(str, aVar, bVar, bVar2, bVar3);
    }
}
