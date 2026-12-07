class Complex {

    int real, imag;
    Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    //    User Defined Datatypes
    public static Complex add(Complex a, Complex b) {
        Complex c = new Complex(0,0);
        c.real = a.real + b.real;
        c.imag = a.imag + b.imag;

        return c;
    }

    public static Complex sub(Complex a, Complex b) {
        Complex c = new Complex(0, 0);
        c.real = a.real - b.real;
        c.imag = a.imag - b.imag;

        return c;
    }

    public static Complex mul(Complex a, Complex b) {
        /*
         (x+yi) (p+qi)
         = xp + xqi + pyi + i^2qy
         = (xp-qy) + i(qx+py)
        */
        Complex c = new Complex(0, 0);

        int x = a.real; // x = 6
        int y = a.imag; // y = 2
        int p = b.real; // p = 8
        int q = b.imag; // q = 4

        int xpMinusqy = (x*p - q*y); //48 - 8 = 40
        int qxPluspy = (q*x + p*y); //24 + 16 = 40
        c.real = xpMinusqy;
        c.imag = qxPluspy;

        return c;
    }

    public void printComplex() {
        if (real == 0 && imag != 0) {
            System.out.println(imag);
        } else if (imag == 0 && real != 0) {
            System.out.println(real);
        } else {
            System.out.println("(" + real +" + "+ imag + "i)");
        }
    }
}

public class Solution {
//    Complex c = new Complex(0, 0);
//    Complex finalRes = Complex.mul(new Complex(1,2), new Complex(3,5));
    public static void main(String[] args) {

        Complex res1 = new Complex(7,8);
        Complex res2 = new Complex(2,5);
        Complex finalRes = Complex.mul(res1, res2);
        finalRes.printComplex();

//        Complex finalRes2 = sub(res1, res2);
//        System.out.println(finalRes2.real +" "+ finalRes2.imag);

//        Complex finalRes2 = mul(res1, res2);
//        System.out.println(finalRes2.real +" "+ finalRes2.imag);

//        a = res1.real + res2.real
//        b = res1.imag + res2.imag
    }
}