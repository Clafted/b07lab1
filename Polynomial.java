import java.io.FileWriter;
import java.io.File;

class Polynomial 
{
	double[] a;
	int[] exp;
	
	public Polynomial() {
		a = new double[0];
		exp = new int[0];
	}
	
	public Polynomial(double[] constants, int[] exponents){
		a = constants;
		exp = exponents;
	}

	public Polynomial add(Polynomial other)
	{
		int tLength = a.length + other.a.length;
		int numNew = 0;
		int[] newExp = new int[tLength];
		double[] newa = new double[tLength];
		boolean hasMatch = false;
		for (int i = 0; i < a.length; i++) {
			newExp[i] = exp[i];
			newa[i] = a[i];
		}
		for (int i = 0; i < other.exp.length; i++) { // Check other Polynomial
			hasMatch = false;
			for (int j = 0; j < exp.length; j++) { // Find match from this Polynomial
				if (exp[j] != other.exp[i]) continue;
				// Found match at index j
				hasMatch = true;
				newa[j] += other.a[i];
				break;
			}
			if (hasMatch) continue;
			newExp[exp.length + numNew] = other.exp[i];
			newa[exp.length + numNew] = other.a[i];
			numNew++;
		}

		double[] finala = new double[a.length + numNew];	
		int[] finalExp = new int[a.length + numNew];
		for (int i = 0; i < a.length + numNew; i++) {
			finala[i] = newa[i];
			finalExp[i] = newExp[i];
		}

		return new Polynomial(finala, finalExp);
	}

	public Polynomial multiply(Polynomial other) {
		double[] tempa = new double[other.a.length];
		int[] tempExp = new int[other.a.length];
		Polynomial[] tempPoly = new Polynomial[a.length];
		Polynomial total = new Polynomial();
		
		for (int i = 0; i < a.length; i++) 
		{
			tempa = new double[other.a.length];
			tempExp = new int[other.a.length];
			for (int j = 0; j < other.a.length; j++) {
				tempa[j] = other.a[j] * a[i];
				tempExp[j] = other.exp[j] + exp[i];
			}
			tempPoly[i] = new Polynomial(tempa, tempExp);
		}

		for (int i = 0; i < a.length; i++) {
			total = total.add(tempPoly[i]);
		}

		return total;
	}

	public double evaluate(double x) {
		double sum = 0.0;
		double pwr;
		for (int i = 0; i < a.length; i++) 
		{
			pwr = 1;
			for (int k = 0; k < exp[i]; k++) pwr *= x;
			sum += a[i]*pwr;
		}
		return sum;
	}

	public boolean hasRoot(double x) {
		return evaluate(x) == 0.0;
	}

	public String toString() {
		String val = "";
		double t;
		for (int i = 0; i < a.length; i++) {
			if (a[i] < 0) val += "-";
			else if (i != 0) val += "+";
			if (a[i] != 1) {
				t = a[i];
				if (t < 0) t *= -1;
				if (t == (int)t) val += (int)t;
				else val +=t;
			}
			if (exp[i] > 0) val += "x";
			if (exp[i] > 1) val += exp[i];
		}
		return val;
	}

	public void saveToFile(String fileName) {
		try {
			File tempFile = new File(fileName);
			tempFile.createNewFile();
			FileWriter file = new FileWriter(fileName, false);
			file.write(this.toString());
			file.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}