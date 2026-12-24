import java.util.*;
public class mad_4
{
	public static void main(String[] args)
	{
		List l=new ArrayList();
		l.add("Rajkot");
		l.add("Morbi");
		l.add("Gondal");
		l.add("Surat");
		l.add("Baroda");
		String s=(String)l.set(2,"ahemdabad");
		System.out.println("Your list is:"+l);
	}
}
