import model.Constraint;
import model.Point;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Linear Programming Solver v1");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of Constraints :");
        int numConstraints = scanner.nextInt();
        scanner.nextLine() ;
        ArrayList<Constraint> constraints = new ArrayList<>();
        for (int i = 1; i <= numConstraints; i++) {
            System.out.print("Enter a for constraint number "+ i + " : ");
            double a = scanner.nextDouble();
            System.out.print("Enter b for constraint number "+ i + " : ");
            double b = scanner.nextDouble();
            System.out.print("Enter a for constraint number "+ i + " : ");
            double c = scanner.nextDouble();
            System.out.println();
            Constraint constraint = new Constraint(a,b,c);
            constraints.add(constraint);
        }

        for (int i = 0; i < numConstraints; i++){
            for(int j = i + 1; j < numConstraints; j ++){
                Point point = Constraint.intersection(constraints.get(i), constraints.get(j));
                if (point != null) {
                    point.showPoint();
                }

            }
        }
    }
}
