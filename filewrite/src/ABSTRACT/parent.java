package ABSTRACT;
abstract class parent {
	abstract void career();
	void family() {
		System.out.println("The family ");
	}
}
class son extends parent{
	void career() {
		System.out.println("My son");
	}
}
class Daughter extends parent{
	void career() {
		System.out.println("My Daughter is enterpreneur");
	}
}
class Main{
	public static void main(String []args) {
		son son=new son();
		Daughter daughter =new Daughter();
		System.out.println("Son's career");
		son.career();
		son.family();
		System.out.println();
		System.out.println("Daughter's career");
		daughter.career();
		daughter.family();
		
		
	}
}
