class Polynomial 
{
	double[] a;
	
	public Polynomial() {
		a = new double[]{0.0};
	}
	
	public Polynomial(double [] constants){
		a = constants;
	}

	public Polynomial add(Polynomial other)
	{
		double[] vals;
		if (a.length > other.a.length) {
			vals = new double[a.length];
		} else {
			vals = new double[other.a.length];
		}
		
		for (int i = 0; i < vals.length; i++) {
			if (i < a.length) vals[i] += a[i];
			if (i < other.a.length) vals[i] += other.a[i];
		}
		return new Polynomial(vals);
	}

	public double evaluate(double x) {
		double sum = 0.0;
		double pwr;
		for (int i = 0; i < a.length; i++) 
		{
			pwr = 1;
			for (int k = 0; k < i; k++) pwr *= x;
			sum += a[i]*pwr;
		}
		return sum;
	}

	public boolean hasRoot(double x) {
		return evaluate(x) == 0.0;
	}
}