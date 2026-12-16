package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] polynomial_vars;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		polynomial_vars = new double[]{0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		polynomial_vars = new double[coefficients.length];
		for(int i = 0; i < coefficients.length; i++)
		{
			polynomial_vars[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int i = polynomial_vars.length - 1;
		while(i > 0 && polynomial_vars[i] == 0)
		{
			i--;
		}
		return i;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		int deg = getDegree();
		if(n > deg)
		{
			return 0.0;
		}
		else
		{
			return polynomial_vars[n];
		}
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(polynomial_vars.length > n)
		{
			polynomial_vars[n] = c;
		}
		else
		{
			double[] p2 = new double[n+1];
			for(int i = 0; i < polynomial_vars.length; i++)
			{
				p2[i] = polynomial_vars[i];
			}
			p2[n] = c;
			polynomial_vars = p2;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {

		int max_length = 0;
		
		if(polynomial_vars.length < (polynomial.getDegree() + 1))
		{
			max_length = polynomial.getDegree() + 1;
		}
		else
		{
			max_length = polynomial_vars.length;
		}

		double[] coef = new double[max_length];
		for(int i = 0; i < max_length; i++)
		{
			if(i <= polynomial.getDegree())
			{
				coef[i] += polynomial.getCoefficient(i);
			}
			if(i < polynomial_vars.length)
			{
				coef[i] += polynomial_vars[i];
			}
		}

		Polynomial output = new Polynomial(coef);
		return output;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		
		double[] coef = new double[polynomial_vars.length];
		for(int i = 0; i < coef.length; i++)
		{
			coef[i] = polynomial_vars[i] * a;
		}

		Polynomial output = new Polynomial(coef);

		return output;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {

		double output = 0.0;
		for(int i = 0; i < polynomial_vars.length; i++)
		{
			output += (polynomial_vars[i] * (Math.pow(x,i)));
		}

		return output;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {

		if(polynomial_vars.length == 1)
		{
			return new Polynomial();
		}

		double[] der = new double[polynomial_vars.length - 1];

		for(int i = 1; i < polynomial_vars.length; i++)
		{
			der[i-1] = i * polynomial_vars[i];
		}

		Polynomial output = new Polynomial(der);


		return output;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {

		Polynomial first_der = getFirstDerivation();
		Polynomial second_der = first_der.getFirstDerivation();

		double first_x = first_der.computePolynomial(x);
		double second_x = second_der.computePolynomial(x);

		if(first_x == 0 && second_x != 0)
		{
			return true;
		}

		return false;
	}
}
