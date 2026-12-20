package top.luotiany1.ether.tools;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public final class GenerateCognitionAssets {
    private static void sprite(String[] pattern, int[] palette, File file) throws Exception {
        BufferedImage image = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < pattern.length; y++) for (int x = 0; x < pattern[y].length(); x++) {
            char value = pattern[y].charAt(x);
            if (value != '.') image.setRGB(x, y, palette[value - '0']);
        }
        file.getParentFile().mkdirs();
        ImageIO.write(image, "png", file);
    }
    public static void main(String[] args) throws Exception {
        File directory = new File(args[0]);
        int[] palette = {0xFF254C58, 0xFF3C8B8C, 0xFF65C7BC, 0xFFB7F5DE, 0xFFFFFFFF, 0xFFDCBE6E, 0xB89ADBDD};
        sprite(new String[]{
            "................", ".......0........", "......030.......", ".....03210......",
            ".....034210.....", "....03432210....", "...013432210....", "...123432210....",
            "..0123432210....", "..0123432110....", "...01232210.....", "....012110......",
            ".....010........", "................", "................", "................"
        }, palette, new File(directory, "primordial_material.png"));
        sprite(new String[]{
            "......5555......", "......5005......", "......6446......", "......6446......",
            ".....644446.....", "....64444446....", "...6444444446...", "...6422222246...",
            "...6423332246...", "...6423442246...", "...6412332146...", "...6412222146...",
            "...6401111046...", "....64444446....", ".....666666.....", "................"
        }, palette, new File(directory, "primordial_essence.png"));
        System.out.println("COGNITION_TEXTURES_OK");
    }
}
