package h2;

public class H2_main {
	public static void main(String[] args) {
		int n = 3;
		int digits = 3;
		int [] a;
		a = new int[9];
		
		digits = 0;
		
		if (n==0) {
			digits = 1;
		}else {
			int HV = n;
            while (HV > 0) {
                digits = digits + 1;
                HV = HV / 10; 
            }
			}
		int index = 8;     

        int HV2 = n;
        while (HV2 > 0) {
            a[index] = HV2 % 10;   
            HV2 = HV2 / 10;      
            index = index - 1; 
        }
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]);
		}
		System.out.println();
		System.out.print("digits: " + digits);
	}

}
