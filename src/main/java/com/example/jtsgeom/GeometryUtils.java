package com.example.jtsgeom;

import com.example.jtsgeom.dto.Bbox;
import com.example.jtsgeom.dto.Point;
import com.example.jtsgeom.dto.Roi;
import lombok.experimental.UtilityClass;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;

import java.util.Arrays;
import java.util.List;

@UtilityClass
public class GeometryUtils {
    private static final GeometryFactory gf = new GeometryFactory();

    public static Polygon toPolygon(List<Point> points) {
        Coordinate[] coords = points.stream()
                .map(p -> new Coordinate(p.getX(), p.getY()))
                .toArray(Coordinate[]::new);

        // Close polygon if needed
        if (!coords[0].equals2D(coords[coords.length - 1])) {
            coords = Arrays.copyOf(coords, coords.length + 1);
            coords[coords.length - 1] = coords[0];
        }
        return gf.createPolygon(coords);
    }

    public static Polygon bboxToPolygon(Bbox bbox) {
        List<Point> points = List.of(
                new Point(bbox.getLeft(), bbox.getTop()),
                new Point(bbox.getLeft() + bbox.getWidth(), bbox.getTop()),
                new Point(bbox.getLeft() + bbox.getWidth(), bbox.getTop() + bbox.getHeight()),
                new Point(bbox.getLeft(), bbox.getTop() + bbox.getHeight())
        );
        return toPolygon(points);
    }

    public static boolean contains(Roi roi, Bbox bbox) {
        return toPolygon(roi.getCoordinates()).contains(bboxToPolygon(bbox));
    }

    public static boolean intersects(Roi roi, Bbox bbox) {
        return toPolygon(roi.getCoordinates()).intersects(bboxToPolygon(bbox));
    }

}
