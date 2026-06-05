package com.pao.laboratory14.exercise1.collector;

import com.pao.laboratory14.exercise1.model.Bilet;
import com.pao.laboratory14.exercise1.model.RaportVanzari;
import com.pao.laboratory14.exercise1.model.TipBilet;

import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collector;

public final class BiletCollector {

    private BiletCollector() {}

    public static Collector<Bilet, ?, RaportVanzari> toRaport() {
        class Container {
            final Map<TipBilet, Long> numarPerTip = new EnumMap<>(TipBilet.class);
            final Map<TipBilet, Double> incasariPerTip = new EnumMap<>(TipBilet.class);
            double totalGlobal = 0.0;
            long totalBilete = 0;

            void accumulate(Bilet bilet) {
                numarPerTip.put(bilet.getTip(), numarPerTip.getOrDefault(bilet.getTip(), 0L) + 1);
                incasariPerTip.put(bilet.getTip(), incasariPerTip.getOrDefault(bilet.getTip(), 0.0) + bilet.getPret());
                totalGlobal += bilet.getPret();
                totalBilete++;
            }

            Container combine(Container other) {
                other.numarPerTip.forEach((k, v) -> this.numarPerTip.put(k, this.numarPerTip.getOrDefault(k, 0L) + v));
                other.incasariPerTip.forEach((k, v) -> this.incasariPerTip.put(k, this.incasariPerTip.getOrDefault(k, 0.0) + v));
                this.totalGlobal += other.totalGlobal;
                this.totalBilete += other.totalBilete;
                return this;
            }

            RaportVanzari finish() {
                double medieGlobala = totalBilete == 0 ? 0.0 : totalGlobal / totalBilete;

                TipBilet popular = null;
                long maxCount = -1;

                // Iterarea in ordinea declaratiei (alfabetica) rezolva automat tie-breaker-ul (ramane primul gasit)
                for (TipBilet t : TipBilet.values()) {
                    long count = numarPerTip.getOrDefault(t, 0L);
                    if (count > maxCount && count > 0) {
                        maxCount = count;
                        popular = t;
                    }
                }

                return new RaportVanzari(numarPerTip, incasariPerTip, totalGlobal, medieGlobala, popular);
            }
        }

        return Collector.of(
                Container::new,
                Container::accumulate,
                Container::combine,
                Container::finish
        );
    }
}