package com.example.pro1.service;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;
import org.springframework.stereotype.Service;

@Service
public class RPlotService {

    // x ve y DİZİ (PointXY YOK!)
    public String renderSvg(double[] x, double[] y, double width, double height) {
        try (Context ctx = Context.newBuilder("R")
                .allowAllAccess(true)           // engine.WarnWrites YOK
                .build()) {

            // Lattice sessizce yükle
            ctx.eval("R", "suppressMessages(library(lattice))");

            // Verileri ve boyutu R tarafına aktar
            ctx.getBindings("R").putMember("x", x);
            ctx.getBindings("R").putMember("y", y);
            ctx.getBindings("R").putMember("W", width);
            ctx.getBindings("R").putMember("H", height);

            // SVG'yi bellek içi textConnection'a yazdır
            ctx.eval("R", "con <- textConnection('SVGSTR','w')");
            ctx.eval("R", "svg(con, width=W, height=H)");
            ctx.eval("R", "print(xyplot(y ~ x, type='l'))");
            ctx.eval("R", "dev.off()");
            Value svg = ctx.eval("R", "paste(SVGSTR, collapse='\\n')");
            ctx.eval("R", "close(con); rm(SVGSTR, con, x, y, W, H)");

            return svg.asString();
        }
    }
}