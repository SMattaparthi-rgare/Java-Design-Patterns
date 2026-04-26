package com.designpatterns.iterator18;

import java.util.Iterator;

interface Subjects1
{
	//Iterator CreateIterator();
	ArtsIterator1 createIterator(); 
}
class Arts1 implements Subjects1
{
	private String[] papers;

	public Arts1()
	{           
		papers = new String[] { "English","History", "Geography","Psychology" };
	}

	//public Iterator CreateIterator()
	public ArtsIterator1 createIterator()
	{
		return new ArtsIterator1(papers);
	}
}
/*Since you are seeing the use of Iterator interface, 
 * there is no need to define your own interface.
 */
/*interface Iterator
{
	void first();//Reset to first element
	String next();//get next element
	boolean isDone();//End of collection check
	String currentItem();//Retrieve Current Item
	
	boolean hasNext() ;
}*/
class ArtsIterator1 implements Iterator<String>
{
	private String[] papers;
	private int position;
	public ArtsIterator1(String[] papers)
	{
		this.papers = papers;
		position = 0;
	}
	public void first()
	{
		position = 0;
	}
	public String currentItem()
	{
		return papers[position];
	}
	@Override
	public boolean hasNext() 
	{
		if(position >= papers.length)
			return false;
		return true;
	}
	@Override
	public String next() 
	{
		return papers[position++];
	}
}

public class ModifiedIteratorPattern2 {

	public static void main(String[] args) {
		System.out.println("***Modified Iterator Pattern Demo.***");         
		Subjects1 artsSubjects = new Arts1();

		//Iterator IteratorForArts = artsSubjects.createIterator();
		ArtsIterator1 iteratorForArts = artsSubjects.createIterator();
		System.out.println("\nArts subjects are as follows:");		
		while (iteratorForArts.hasNext())
		{
			System.out.println(iteratorForArts.next());
		}		
		//Moving back to first element
		iteratorForArts.first();
		System.out.println("Currently pointing to: "+ iteratorForArts.currentItem());		
	}	
}

