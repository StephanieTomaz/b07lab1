import java.io.*;
import java.util.*;


public class Polynomial{
    private double[] coefficients;
    private int[] exponents;


    public Polynomial(){
        this.coefficients = new double[]{0};
        this.exponents = new int[]{0};
    }

    public Polynomial(double[] coefficients, int[]exponents){
 
        if(coefficients == null || coefficients.length == 0 || exponents == null || exponents.length == 0){
            this.coefficients = new double[]{0};
            this.exponents = new int[]{0};
            return;
        }

        this.coefficients = new double[coefficients.length];
        this.exponents = new int[exponents.length];
        
        for(int i = 0; i < coefficients.length; i++){
            this.coefficients[i] = coefficients[i];
            this.exponents[i] = exponents[i];
        }
    }

    public Polynomial(File file) throws IOException {
        if (file == null || !file.exists()) {
            this.coefficients = new double[]{0};
            this.exponents = new int[]{0};
            return;
        }
        
        Scanner scanner = new Scanner(file);
        String line = scanner.nextLine().trim();
        scanner.close();
        
        // Parse the polynomial string
        List<Double> coeffList = new ArrayList<>();
        List<Integer> expList = new ArrayList<>();
        
        parsePolynomialString(line, coeffList, expList);
        
        // Convert lists to arrays
        this.coefficients = new double[coeffList.size()];
        this.exponents = new int[expList.size()];
        
        for (int i = 0; i < coeffList.size(); i++) {
            this.coefficients[i] = coeffList.get(i);
            this.exponents[i] = expList.get(i);
        }
    }
    
    private void parsePolynomialString(String polyStr, List<Double> coeffList, List<Integer> expList) {
        String[] terms = polyStr.split("(?=[+-])");
        
        for (String term : terms) {
            if (term.isEmpty()) continue;
            
            double coefficient;
            int exponent = 0;
            
            if (term.contains("x")) {
                // Handle terms with x
                String[] parts = term.split("x", 2);
                
                // Parse coefficient
                if (parts[0].equals("+") || parts[0].isEmpty()) {
                    coefficient = 1.0;
                } else if (parts[0].equals("-")) {
                    coefficient = -1.0;
                } else {
                    coefficient = Double.parseDouble(parts[0]);
                }
                
                // Parse exponent
                if (parts.length > 1 && parts[1].startsWith("^")) {
                    exponent = Integer.parseInt(parts[1].substring(1));
                } else {
                    exponent = 1;
                }
            } else {
                // Constant term
                coefficient = Double.parseDouble(term);
                exponent = 0;
            }
            
            coeffList.add(coefficient);
            expList.add(exponent);
        }
    }
    
    public Polynomial multiply(Polynomial newPolynomial) {
        if (newPolynomial == null) {
            return new Polynomial(this.coefficients, this.exponents);
        }
        
        Map<Integer, Double> resultMap = new TreeMap<>();
        
        for (int i = 0; i < this.coefficients.length; i++) {
            for (int j = 0; j < newPolynomial.coefficients.length; j++) {
                double coeffProduct = this.coefficients[i] * newPolynomial.coefficients[j];
                int expSum = this.exponents[i] + newPolynomial.exponents[j];
                
                resultMap.put(expSum, resultMap.getOrDefault(expSum, 0.0) + coeffProduct);
            }
        }
        
        List<Double> finalCoeffs = new ArrayList<>();
        List<Integer> finalExps = new ArrayList<>();
        
        for (Map.Entry<Integer, Double> entry : resultMap.entrySet()) {
            if (Math.abs(entry.getValue()) > 1e-10) {
                finalCoeffs.add(entry.getValue());
                finalExps.add(entry.getKey());
            }
        }
        

        if (finalCoeffs.isEmpty()) {
            return new Polynomial();
        }
        

        double[] coeffArray = new double[finalCoeffs.size()];
        int[] expArray = new int[finalExps.size()];
        
        for (int i = 0; i < finalCoeffs.size(); i++) {
            coeffArray[i] = finalCoeffs.get(i);
            expArray[i] = finalExps.get(i);
        }
        
        return new Polynomial(coeffArray, expArray);
    }
    
    public void saveToFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.println(toString());
        }
    }

    public Polynomial add(Polynomial newPolynomial) {
        if (newPolynomial == null) {
            return new Polynomial(this.coefficients, this.exponents);
        }


        double[] resultCoeffs = new double[this.coefficients.length + newPolynomial.coefficients.length];
        int[] resultExps = new int[this.exponents.length + newPolynomial.exponents.length];
        int resultSize = 0;

        int i = 0, j = 0;
        
        while (i < this.coefficients.length && j < newPolynomial.coefficients.length) {
            if (this.exponents[i] < newPolynomial.exponents[j]) {
                resultCoeffs[resultSize] = this.coefficients[i];
                resultExps[resultSize] = this.exponents[i];
                i++;
                resultSize++;
            } else if (this.exponents[i] > newPolynomial.exponents[j]) {
                resultCoeffs[resultSize] = newPolynomial.coefficients[j];
                resultExps[resultSize] = newPolynomial.exponents[j];
                j++;
                resultSize++;
            } else {
                double sum = this.coefficients[i] + newPolynomial.coefficients[j];
                if (Math.abs(sum) > 1e-10) {
                    resultCoeffs[resultSize] = sum;
                    resultExps[resultSize] = this.exponents[i];
                    resultSize++;
                }
                i++;
                j++;
            }
        }

        while (i < this.coefficients.length) {
            resultCoeffs[resultSize] = this.coefficients[i];
            resultExps[resultSize] = this.exponents[i];
            i++;
            resultSize++;
        }

        while (j < newPolynomial.coefficients.length) {
            resultCoeffs[resultSize] = newPolynomial.coefficients[j];
            resultExps[resultSize] = newPolynomial.exponents[j];
            j++;
            resultSize++;
        }

        double[] finalCoeffs = new double[resultSize];
        int[] finalExps = new int[resultSize];
        for (int k = 0; k < resultSize; k++) {
            finalCoeffs[k] = resultCoeffs[k];
            finalExps[k] = resultExps[k];
        }

        return new Polynomial(finalCoeffs, finalExps);
}

    public double evaluate(double value){
        double result = 0;

        for(int i = 0; i < this.coefficients.length; i++){
            result += this.coefficients[i] * Math.pow(value, this.exponents[i]);
        }
        return result;
    }

    public boolean hasRoot(double value){
        double result = evaluate(value);
        if(result == 0.0){
            return true;
        }else{
            return false;
        }
    }

    public String toString() {
        if (coefficients.length == 0 || (coefficients.length == 1 && coefficients[0] == 0)) {
            return "0";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < coefficients.length; i++) {
            if (coefficients[i] != 0) {
                if (sb.length() > 0 && coefficients[i] > 0) {
                    sb.append("+");
                }
                
                if (exponents[i] == 0 || Math.abs(coefficients[i]) != 1) {
                    if (coefficients[i] == (int) coefficients[i]) {
                        sb.append((int) coefficients[i]);
                    } else {
                        sb.append(coefficients[i]);
                    }
                } else if (coefficients[i] == -1) {
                    sb.append("-");
                }
                
                if (exponents[i] > 0) {
                    sb.append("x");
                    if (exponents[i] > 1) {
                        sb.append("^").append(exponents[i]);
                    }
                }
            }
        }
        return sb.toString();
    }

}