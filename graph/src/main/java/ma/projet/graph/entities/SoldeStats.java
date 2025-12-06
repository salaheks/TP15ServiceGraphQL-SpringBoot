package ma.projet.graph.entities;

import lombok.Data;

@Data
public class SoldeStats {
    private long count;
    private double sum;
    private double average;

    public SoldeStats() {
    }

    public SoldeStats(long count, double sum, double average) {
        this.count = count;
        this.sum = sum;
        this.average = average;
    }
}
