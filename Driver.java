import java.io.*;

public class Driver {
    public static void main(String[] args) {
        try {
            double[] coeffs1 = {2, 3}; // 2 + 3x
            int[] exps1 = {0, 1};
            Polynomial poly1 = new Polynomial(coeffs1, exps1);
            
            double[] coeffs2 = {1, -1}; // 1 - x
            int[] exps2 = {0, 1};
            Polynomial poly2 = new Polynomial(coeffs2, exps2);
            
            Polynomial product = poly1.multiply(poly2);
            System.out.println("(" + poly1 + ") * (" + poly2 + ") = " + product);
            
            Polynomial filePoly = new Polynomial(new File("polynomial.txt"));
            System.out.println("Polynomial from file: " + filePoly);
            
            product.saveToFile("result.txt");
            System.out.println("Result saved to result.txt");
            
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}