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
        // khởi tạo danh sách các ràng buộc và danh sách các giao điểm
        ArrayList<Constraint> constraints = new ArrayList<>();
        ArrayList<Point> points = new ArrayList<>();
        //Khởi tạo ràng buộc và cho vào danh sách các ràng buộc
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
        // tìm tất cả các giao điểm dựa trên các ràng buộc đã cho và cho vào danh sách giao điểm
        for (int i = 0; i < numConstraints; i++){
            for(int j = i + 1; j < numConstraints; j ++){
                Point point = Constraint.intersection(constraints.get(i), constraints.get(j));
                if (point != null && !points.contains(point)) {
                    points.add(point);
                }
            }
        }
        // khởi tạo danh sách các điểm thỏa mãn
        ArrayList<Point> feasiblePoint = new ArrayList<>();
        // tìm các giao điểm thỏa mãn trong vùng các ràng buộc đã cho
        for(Point point : points){
            boolean isFeastible = true;
            for (Constraint constraint : constraints){
                if (!constraint.isSatified(point)){
                    isFeastible = false;
                    break;
                }
            }
            if(isFeastible){
                feasiblePoint.add(point);
            }
        }
    }
}
