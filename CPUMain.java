import java.util.Scanner;
class CPU {
double price;

class Processor {
int no_of_cores;
String manufacturer;
}

static class RAM {
int memory;
String manufacturer;
}
}

public class CPUMain {
public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
CPU c = new CPU();
System.out.println("CPU Price");
double pr=sc.nextDouble();
sc.nextLine();

CPU.Processor p = cpuObj.new Processor();
System.out.println("Enter number of cores:");
int cr=sc.nextInt();
System.out.println("Enter manufacturer  :");
String man=sc.nextLine();

CPU.RAM r = new CPU.RAM();
System.out.println("Enter memory :");
int mem=sc.nextInt();
System.out.println("Enter manufacturer :");
String manu=sc.nextLine();

}
}
}
}
