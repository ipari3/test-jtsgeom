package com.example.jtsgeom;

import com.example.jtsgeom.dto.Bbox;
import com.example.jtsgeom.dto.Point;
import com.example.jtsgeom.dto.Roi;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

@SpringBootApplication
public class JtsgeomApplication implements ApplicationRunner {

	public static void main(String[] args) {
		SpringApplication.run(JtsgeomApplication.class, args);
	}

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // Dummy ROI
        Roi roi = new Roi(List.of(
                new Point(278.63, 413.81),
                new Point(919.60, 196.59),
                new Point(476.36, 156.04)
        ));

        // Dummy Bbox
        Bbox bbox = new Bbox(400, 200, 100, 50);

        boolean contains = GeometryUtils.contains(roi, bbox);
        boolean intersects = GeometryUtils.intersects(roi, bbox);

        System.out.println("=== ROI vs Bbox Check ===");
        System.out.println("Contains?   " + contains);
        System.out.println("Intersects? " + intersects);

        // Visualization: draw ROI and Bbox into an image
        BufferedImage image = new BufferedImage(1200, 800, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, image.getWidth(), image.getHeight());

        // Draw ROI polygon
        g.setColor(new Color(0, 128, 255, 128));
        int[] xs = roi.getCoordinates().stream().mapToInt(p -> (int) p.getX()).toArray();
        int[] ys = roi.getCoordinates().stream().mapToInt(p -> (int) p.getY()).toArray();
        g.fillPolygon(xs, ys, roi.getCoordinates().size());

        // Draw Bbox rectangle
        g.setColor(new Color(255, 0, 0, 128));
        g.fillRect((int) bbox.getLeft(), (int) bbox.getTop(),
                (int) bbox.getWidth(), (int) bbox.getHeight());

        g.dispose();
        File out = new File("roi_bbox.png");
        ImageIO.write(image, "png", out);

        System.out.println("Visualization saved as: " + out.getAbsolutePath());
    }
}
