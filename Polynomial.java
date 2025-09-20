public class Polynomial{
    private double[] coefficients;


    public Polynomial(){
        this.coefficients = new double[]{0};
    }

    public Polynomial(double[] coefficients){
 
        if(coefficients == null || coefficients.length == 0){
            this.coefficients = new double[]{0};
            return;
        }

        this.coefficients = new double[coefficients.length];
        
        for(int i = 0; i < coefficients.length; i++){
            this.coefficients[i] = coefficients[i];
        }
    }

    public Polynomial add(Polynomial newPolynomial){
        if(newPolynomial == null || newPolynomial.coefficients.length == 0){
            return new Polynomial(this.coefficients);
        }

        int maxLength = Math.max(this.coefficients.length, newPolynomial.coefficients.length);
        double[] resultPolynomial = new double[maxLength];

        for(int i = 0; i < maxLength; i++){
            if(i < this.coefficients.length && i < newPolynomial.coefficients.length){
                resultPolynomial[i] = this.coefficients[i] + newPolynomial.coefficients[i];
            }else if(i >= this.coefficients.length){
                resultPolynomial[i] = newPolynomial.coefficients[i];
            }else{
                resultPolynomial[i] = this.coefficients[i];
            }
        }

        return new Polynomial(resultPolynomial);
    
    }

    public double evaluate(double value){
        double result = 0;

        for(int i = 0; i < this.coefficients.length; i++){
            result += this.coefficients[i] * Math.pow(value, i);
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

}