package com.example.demo.Algorithms.MapMatchingInterface.RTree;
import static com.example.demo.math.VectorUtils.*;

import com.example.demo.Objects.temp.Point;

public class Projection {
    static final double R = 6378137.0; // نصف قطر الأرض بالمتر

    // تمثيل النقطة
    private Projection(){

    }
    public static double latToMercator(double lat) {
        return R * Math.log(Math.tan(Math.PI / 4 + Math.toRadians(lat) / 2));
    }
    public static double lonToMercator(double lon) {
        return R * Math.toRadians(lon);
    }
    public static double mercatorToLat( double x) {

        return Math.toDegrees(2 * Math.atan(Math.exp(x / R)) - Math.PI / 2);
    }
    public static double mercatorToLon(double y) {
        return Math.toDegrees(y / R);
    }


    // دالة لإيجاد أقرب نقطة على الخط المستقيم AB من نقطة خارجية P
    public static Point closestPointOnLine(Point A, Point B, Point P) {
        Point a = A.create(latToMercator(A.GetLat()), lonToMercator(A.GetLng()));
        Point b = B.create(latToMercator(B.GetLat()), lonToMercator(B.GetLng()));
        Point p = P.create(latToMercator(P.GetLat()), lonToMercator(P.GetLng()));


        Point AB = subtract(b,a) ;//b.subtract(a);
        Point AP = subtract(p,a);// p.subtract(a);


        double t = dot(AB,AP) / dot(AB,AB);


        // يمكن هنا تقييد t بين 0 و 1 إذا أردت النقطة أن تكون فقط على قطعة مستقيمة وليس خط لا نهائي
        t = Math.max(0, Math.min(1, t));


         RPoint a2 = (RPoint) add(a,scale(AB,(t)));
         a2.SetLat(mercatorToLat(a2.GetLat()) );
         a2.SetLng(mercatorToLon(a2.GetLng()) );
         return a2;

    }
}