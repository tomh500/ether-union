package top.luotiany1.ether.tools;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public final class GenerateMiasma {
    public static void main(String[] args) throws Exception {
        BufferedImage image = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
        double[][] lobes = {
            {-0.34, 0.1, 0.31}, {-0.12, -0.19, 0.38}, {0.14, -0.12, 0.35},
            {0.36, 0.12, 0.29}, {0.02, 0.23, 0.38}, {-0.13, 0.02, 0.47}
        };
        for (int y = 0; y < 128; y++) for (int x = 0; x < 128; x++) {
            double px = (x - 63.5) / 64, py = (y - 63.5) / 64;
            double value = 0;
            for (double[] lobe : lobes) {
                double dx = px - lobe[0], dy = py - lobe[1];
                value += Math.exp(-3.4 * (dx * dx + dy * dy) / (lobe[2] * lobe[2]));
            }
            double detail = 0.83 + 0.08 * Math.sin(px * 22 + Math.sin(py * 18)) +
                0.06 * Math.cos(py * 31 + Math.sin(px * 12));
            double edge = Math.max(0, 1 - Math.pow(px * px + py * py, 2));
            int alpha = (int)(255 * Math.min(1, value * 0.7) * detail * edge);
            image.setRGB(x, y, (alpha << 24) | 0xFFFFFF);
        }
        File file = new File(args[0]);
        file.getParentFile().mkdirs();
        ImageIO.write(image, "png", file);
        System.out.println("MIASMA_TEXTURE_OK " + file);
    }
}
