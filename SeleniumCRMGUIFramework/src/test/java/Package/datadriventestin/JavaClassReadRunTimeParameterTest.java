package Package.datadriventestin;

public class JavaClassReadRunTimeParameterTest {

	public static void main(String[] args) {
		
		//to know the length of the args length
		System.out.println(args.length);
		//it will show 0 because this java program is reciving no parameter from cmd line right now.
		//to pass the parameter from cmd i need to create one note program same

		
		//display all option wil go for the FOR loop
		for(String var: args) {
			System.out.println(var);
		}}}
 