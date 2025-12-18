package com.airbnb.lottie.u;

import android.util.JsonReader;
import java.io.IOException;

/* compiled from: RepeaterParser.java */
/* loaded from: classes.dex */
class b0 {
    static com.airbnb.lottie.s.j.k a(JsonReader jsonReader, com.airbnb.lottie.d dVar) throws IOException {
        String str = null;
        com.airbnb.lottie.s.i.b bVar = null;
        com.airbnb.lottie.s.i.b bVar2 = null;
        com.airbnb.lottie.s.i.l lVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "c":
                    bVar = d.f(jsonReader, dVar, false);
                    break;
                case "o":
                    bVar2 = d.f(jsonReader, dVar, false);
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                case "tr":
                    lVar = c.a(jsonReader, dVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.s.j.k(str, bVar, bVar2, lVar);
    }
}
