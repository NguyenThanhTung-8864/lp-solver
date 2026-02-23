import model.Constraint;
import model.Point;


public class Main {
    public static void main(String[] args) {
        System.out.println("Linear Programming Solver v1");

        Constraint C1 = new Constraint(2, 5, 4);
        Constraint C2 = new Constraint(3, 5, 3);

        Point p = Constraint.intersection(C1, C2);
        System.out.println(p.x + " "+ p.y);


    }
}
