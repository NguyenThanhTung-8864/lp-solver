package model;

public class Point {

    public double x;
    public double y;

    Point (double x, double y){
        this.x = x;
        this.y = y;
    }
    public void showPoint(){
        System.out.println("( "+this.x + ", "+this.y+" )");
    }

}
