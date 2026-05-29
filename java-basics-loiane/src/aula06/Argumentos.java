package aula06;

class Argumentos {
	public static void main (String[] args) {
//		 System.out.println(args[0]);
//		 System.out.println(args[1]);
		for (int i = 0; i < args.length; i++) {
			System.out.println("Argumento " + i + " " + args[i]);
		}
	}
}
