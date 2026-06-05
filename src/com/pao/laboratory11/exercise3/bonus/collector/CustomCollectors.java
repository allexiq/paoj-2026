package com.pao.laboratory11.exercise3.bonus.collector;


import com.pao.laboratory11.exercise3.bonus.model.Snapshot;
import com.pao.laboratory11.exercise3.bonus.model.Transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public final class CustomCollectors {

    private CustomCollectors() {}

    public static Collector<Transaction, ?, Snapshot> toSnapshot(int topN) {
        class Agg {
            final Map<String, Long> byCountry = new HashMap<>();
            final Map<String, Long> byChannel = new HashMap<>();
            BigDecimal total = BigDecimal.ZERO;
            final List<Transaction> transactions = new ArrayList<>();

            void accumulate(Transaction tx) {
                byCountry.put(tx.getCountry(), byCountry.getOrDefault(tx.getCountry(), 0L) + 1);
                byChannel.put(tx.getChannel(), byChannel.getOrDefault(tx.getChannel(), 0L) + 1);
                total = total.add(tx.getAmount());
                transactions.add(tx);
            }

            Agg combine(Agg other) {
                other.byCountry.forEach((k, v) -> this.byCountry.put(k, this.byCountry.getOrDefault(k, 0L) + v));
                other.byChannel.forEach((k, v) -> this.byChannel.put(k, this.byChannel.getOrDefault(k, 0L) + v));
                this.total = this.total.add(other.total);
                this.transactions.addAll(other.transactions);
                return this;
            }

            Snapshot finish() {
                List<Transaction> top = transactions.stream()
                        .sorted((t1, t2) -> t2.getAmount().compareTo(t1.getAmount()))
                        .limit(topN)
                        .collect(Collectors.toList());

                return new Snapshot(byCountry, byChannel, total, top);
            }
        }

        return Collector.of(
                Agg::new,
                Agg::accumulate,
                Agg::combine,
                Agg::finish
        );
    }
}
