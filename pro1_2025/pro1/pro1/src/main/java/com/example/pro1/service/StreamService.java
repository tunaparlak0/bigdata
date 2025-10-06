package com.example.pro1.service;

import com.example.pro1.model.DataPoint;
import com.example.pro1.repo.DataPointRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StreamService {

    private final DataPointRepo repo;
    private int index = 0;

    public StreamService(DataPointRepo repo) {
        this.repo = repo;
    }

    // RPlotService'e direkt dizi vereceğiz
    public record PlotData(double[] x, double[] y) {}

    public PlotData next() {
        List<DataPoint> data = repo.findAll();

        // (İstersen) döngü niyetine
        index = (index + 1) % 100;

        double[] xs = data.stream()
                .mapToDouble(dp -> dp.getX() == null ? 0 : dp.getX())
                .toArray();
        double[] ys = data.stream()
                .mapToDouble(dp -> dp.getY() == null ? 0.0 : dp.getY())
                .toArray();

        return new PlotData(xs, ys);
    }
}