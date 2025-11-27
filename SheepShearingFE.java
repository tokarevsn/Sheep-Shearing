//Written by Sean Tokarev
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
public class SheepShearingFE {
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		boolean playing = true;
		String filename;
		String input;
		while(playing)
		{
			System.out.println("Enter the filename");
			filename = scan.nextLine();
			process(filename);
			System.out.println("Would you like to try another file? Enter yes or no");
			input = scan.nextLine();
			if(input.equalsIgnoreCase("No"))
			{
				playing = false;
			}
		}
		System.out.println("Goodbye!");
	}
	public static void process(String filename)
	{
		ArrayList<Sheep> sheepList = new ArrayList<Sheep>();
		try
		{
			Scanner fileScanner = new Scanner(new File(filename));
			while(fileScanner.hasNextLine())
			{
				String line = fileScanner.nextLine();
				String[] parts = line.split("\t");	
				try
				{
					if(parts.length < 3)
					{
						continue;
					}
					String name = parts[0];
					int shearTime = Integer.parseInt(parts[1]);
					int arrivalTime = Integer.parseInt(parts[2]);
					Sheep aSheep = new Sheep(name, shearTime, arrivalTime);
					sheepList.add(aSheep);
				}
				catch(NumberFormatException e)
				{
					System.out.println("Error parsing number in line: " + line);
				}
			}
			fileScanner.close();
		}
		catch(IndexOutOfBoundsException e)
		{
			System.err.println(e);
		}
		catch(FileNotFoundException e)
		{
			System.err.println(e);
		}
		ArrayList<Sheep> sortedSheepList = mergeSort(sheepList);	//We're doing merge sort to sort by the arrival time first and foremost 
		ArrayList<Sheep> shearedSheep = shear(sortedSheepList);
		printList(shearedSheep);
	}
	
	public static ArrayList<Sheep> shear(ArrayList<Sheep> sortedSheepList)
	{
		MinHeap<Sheep> waitingSheep = new MinHeap<Sheep>();	//This heap is for the sheep that already arrived but have to wait to be sheared 
		int endOfShearTime = sortedSheepList.get(0).getShearingTime();
		ArrayList<Sheep> schedule = new ArrayList<Sheep>();
		Sheep shearedSheep = sortedSheepList.get(0);
		int index = 1;
		while(index < sortedSheepList.size())
		{
			Sheep currentSheep = sortedSheepList.get(index);
			int nextArrivalTime = currentSheep.getArrivalTime();
			if(currentSheep.getArrivalTime() <= endOfShearTime)	//We're checking to see if we're still shearing the other sheep. If we are, we add the sheep to the waiting list 
			{
				waitingSheep.add(currentSheep);	
				index++;
				continue;
			}
			if(shearedSheep != null)	//Done shearing the sheep
			{
				schedule.add(shearedSheep);
			}
			shearedSheep = waitingSheep.remove();	//We want to see if there's any sheep waiting to be sheared 
			if(shearedSheep == null)
			{
				index++;
				shearedSheep = currentSheep;	//No sheep are waiting, so we're going to shear the next arriving sheep 
				continue;
			}
			while(shearedSheep != null)	//This while loop processes the waiting sheep 
			{
				endOfShearTime += shearedSheep.getShearingTime();
				schedule.add(shearedSheep);
				if(endOfShearTime >= nextArrivalTime)	//If we went past the arrival time of the next sheep, there's a sheep waiting at the gate 
				{
					shearedSheep = null;	//We need to stop processing waiting sheep and go to arriving sheep 
					break;
				}
				else	//Otherwise, we still have time to shear more waiting sheep 
				{
					shearedSheep = waitingSheep.remove();
				}
			}
		}	
		//All sheep have arrived, and some are still waiting, so we need to shear those 
		shearedSheep = waitingSheep.remove();
		while(shearedSheep != null)
		{
			schedule.add(shearedSheep);
			shearedSheep = waitingSheep.remove();
		}
		return schedule;
	}
	
	public static ArrayList<Sheep> mergeSort(ArrayList<Sheep> list)
	{
		if(list.size() <= 1)
		{
			return list;
		}
		
		int middle = list.size()/2;
		
		ArrayList<Sheep> left = new ArrayList<>(list.subList(0, middle));
		ArrayList<Sheep> right = new ArrayList<>(list.subList(middle, list.size()));
		
		left = mergeSort(left);
		right = mergeSort(right);
		
		return merge(left, right);
	}
	
	private static ArrayList<Sheep> merge(ArrayList<Sheep> left, ArrayList<Sheep> right)	
	{
		ArrayList<Sheep> result = new ArrayList<>();
		int i = 0, j = 0;
		
		while(i < left.size() && j < right.size())	
		{
			if(left.get(i).getArrivalTime() <= right.get(j).getArrivalTime())
			{
				result.add(left.get(i));
				i++;
			}
			else
			{
				result.add(right.get(j));
				j++;
			}
		}
		
		while(i < left.size())
		{
			result.add(left.get(i));
			i++;
		}
		
		while(j < right.size())
		{
			result.add(right.get(j));
			j++;
		}
		
		return result;
	}
	
	public static void printList(ArrayList<Sheep> anArrayList)
	{
		for(int i = 0; i < anArrayList.size(); i++)
		{
			System.out.println(anArrayList.get(i));
		}
	}
}
