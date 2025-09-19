import myfirstpackage.MySecondClass;

class MyFirstClass{
	public static void main(String[] s){
		for (int i = 0; i < s.length; i++){
			System.out.println(s[i]);
		}

		MySecondClass o = new MySecondClass(2, 6);
        	System.out.println(o.Sum());

        	for (int i = 1; i <= 8; i++) {
            		for (int j = 1; j <= 8; j++){
                	o.setA(i);
                	o.setB(j);
                	System.out.print(o.Sum());
                	System.out.print(" ");
            		}
            	System.out.println();
       		}
    	}
}
