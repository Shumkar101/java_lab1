public class Complex {
    private final double re;
    private final double im;
    private static final double EPS = 1e-9;

    public Complex(double re, double im){
        this.re = re;
        this.im = im;

    }

    public Complex(double re){
        this(re, 0.0);

    }

    public Complex(){
        this(0.0, 0.0);
    }

    public double getRe(){
        return re;
    }

    public double getIm(){
        return im;

    }

    public boolean isZero() {
        return Math.abs(re) < EPS && Math.abs(im) < EPS;
    }

    public Complex add(Complex other){
        return new Complex(this.re+other.re, this.im+other.im);

    }

    public Complex subtract(Complex other){
        return new Complex(this.re-other.re, this.im-other.im);

    }

    public Complex multiply(Complex other){
        double newRe = this.re*other.re-this.im*other.im; 
        double newIm = this.re*other.im+this.im*other.re; 

        return new Complex(newRe, newIm);

    }    

    public Complex divide(Complex other){
        if(other.isZero()){

            throw new ArithmeticException("Деление на ноль!");

            
        }
        double newRe = (this.re*other.re+this.im*other.im)/(other.re*other.re+other.im*other.im); 
        double newIm = (this.im*other.re-this.re*other.im)/(other.re*other.re+other.im*other.im);
        return new Complex(newRe, newIm);
        }

    @Override
    public String toString() {
        if (isZero()) {
            return "0";
        }
        if (Math.abs(im) < EPS) {
            return String.format("%.2f", re);
        }
        if (Math.abs(re) < EPS) {
            return String.format("%.2fi", im);
        }
        if (im < 0) {
            return String.format("%.2f - %.2fi", re, Math.abs(im));
        }
        return String.format("%.2f + %.2fi", re, im);
    }
}

