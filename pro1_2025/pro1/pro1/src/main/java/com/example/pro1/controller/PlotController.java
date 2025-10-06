package com.example.pro1.controller;

import com.example.pro1.service.RPlotService;
import com.example.pro1.service.StreamService;
import com.example.pro1.service.StreamService.PlotData;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PlotController {

    private final StreamService stream;
    private final RPlotService rplot;

    public PlotController(StreamService stream, RPlotService rplot) {
        this.stream = stream;
        this.rplot = rplot;
    }

    @GetMapping("/")
    public ResponseEntity<String> index() {
        String html = """
          <!doctype html><html><head>
          <meta charset="utf-8">
          <meta http-equiv="refresh" content="1">
          <title>pro1_2025 - Live SVG Plot</title>
          <style>body{font-family:sans-serif;margin:20px}</style>
          </head><body>
          <h2>pro1_2025 – Live Plot (Java + R, SVG)</h2>
          <object type="image/svg+xml" data="/plot.svg?ts=%d" width="900"></object>
          <p>Sayfa her saniye yenilenir (0..99 döngüsü).</p>
          </body></html>
        """.formatted(System.currentTimeMillis());
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(html);
    }

    @GetMapping(value = "/plot.svg", produces = "image/svg+xml")
    public ResponseEntity<String> svg() {
        PlotData pd = stream.next();
        String svg = rplot.renderSvg(pd.x(), pd.y(), 12.0, 6.0); // 12x6 inç
        return ResponseEntity.ok(svg);
    }
}