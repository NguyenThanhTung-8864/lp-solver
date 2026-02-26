package model;

public class Constraint {

    public double a;
    public double b;
    public double c;

    public Constraint(double a, double b, double c ){
        this.a = a;
        this.b = b;
        this.c = c;

    }
     public static Point intersection(Constraint p1, Constraint p2){

        double D = p1.a * p2.b  - p2.a*p1.b;
        if (D == 0){
        return null;

        }
        else{
         Point A = new Point((p1.c *p2.b - p2.c*p1.b)/D, (p1.a*p2.c - p2.a*p1.c)/D);
         return A;
        }
    }
    public boolean isSatified (Point p){
        if(p.x * this.a + p.y * this.b <= this.c) return true;
        else  return false;
    }
}
