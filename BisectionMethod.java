public class BisectionMethod {
    public static double equate(double x) {
        return x*x*x - x - 11;
    }

    public static void main(String[] args) {
        double a = 0, b = 0;
        
        while (equate(b) < 0) { 
            a = b; 
            b++; 
        }

        double mid = 0;
        for (int i = 0; i < 20; i++) {
            mid = (a + b) / 2;

            double temp = equate(mid);
            if (temp < 0) a = mid;
            else if (temp > 0) b = mid;
            else break;
        }

        System.out.println(mid);
    }
}
