package com.airbnb.lottie.u;

import android.util.JsonReader;
import java.io.IOException;

/* compiled from: AnimatableTextPropertiesParser.java */
/* loaded from: classes.dex */
public class b {
    public static com.airbnb.lottie.s.i.k a(JsonReader jsonReader, com.airbnb.lottie.d dVar) throws IOException {
        jsonReader.beginObject();
        com.airbnb.lottie.s.i.k kVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("a")) {
                kVar = b(jsonReader, dVar);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return kVar == null ? new com.airbnb.lottie.s.i.k(null, null, null, null) : kVar;
    }

    private static com.airbnb.lottie.s.i.k b(JsonReader jsonReader, com.airbnb.lottie.d dVar) throws IOException {
        jsonReader.beginObject();
        com.airbnb.lottie.s.i.a aVar = null;
        com.airbnb.lottie.s.i.a aVar2 = null;
        com.airbnb.lottie.s.i.b bVar = null;
        com.airbnb.lottie.s.i.b bVar2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "t":
                    bVar2 = d.e(jsonReader, dVar);
                    break;
                case "fc":
                    aVar = d.c(jsonReader, dVar);
                    break;
                case "sc":
                    aVar2 = d.c(jsonReader, dVar);
                    break;
                case "sw":
                    bVar = d.e(jsonReader, dVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.airbnb.lottie.s.i.k(aVar, aVar2, bVar, bVar2);
    }
}
