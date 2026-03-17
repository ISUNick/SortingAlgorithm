package edu.iastate.cs2280.hw2;

/**
 *  
 * @author Nick Bafia
 *
 */

/**
 * 
 * This class executes four sorting algorithms: selection sort, insertion sort, mergesort, and
 * quicksort, over randomly generated integers as well integers from a file input. It compares the 
 * execution times of these algorithms on the same input. 
 *
 */

import java.io.FileNotFoundException;
import java.util.Scanner; 
import java.util.Random; 


public class CompareSorters 
{
	/**
	 * Repeatedly take integer sequences either randomly generated or read from files. 
	 * Use them as coordinates to construct points.  Scan these points with respect to their 
	 * median coordinate point four times, each time using a different sorting algorithm.  
	 * 
	 * @param args
	 **/
	public static void main(String[] args) throws FileNotFoundException
	{		
		Scanner input = new Scanner(System.in);
		Random rand = new Random();

		System.out.println("Performances of Four Sorting Algorithms in Point Scanning");

		int trial = 1;

		while(true)
		{
			System.out.println("keys: 1 (random integers) 2 (file input) 3 (exit)");
			System.out.print("Trial " + trial + ": ");

			int choice = input.nextInt();

			if(choice == 3)
			{
				break;
			}

			Point[] pts = null;

			if(choice == 1)
			{
				System.out.print("Enter number of random points: ");
				int numPts = input.nextInt();

				pts = generateRandomPoints(numPts, rand);
			}

			else if(choice == 2)
			{
				System.out.println("Points from a file");
				System.out.print("File name: ");
				String fileName = input.next();

				PointScanner temp = new PointScanner(fileName, Algorithm.SelectionSort);

				pts = new Point[temp.points.length];

				for(int i = 0; i < temp.points.length; i++)
				{
					pts[i] = new Point(temp.points[i]);
				}
			}

			else
			{
				System.out.println("Invalid option.");
				continue;
			}

			PointScanner[] scanners = new PointScanner[4];

			scanners[0] = new PointScanner(pts, Algorithm.SelectionSort);
			scanners[1] = new PointScanner(pts, Algorithm.InsertionSort);
			scanners[2] = new PointScanner(pts, Algorithm.MergeSort);
			scanners[3] = new PointScanner(pts, Algorithm.QuickSort);

			System.out.println();
			System.out.println("algorithm size time (ns)");
			System.out.println("----------------------------------");

			for(int i = 0; i < scanners.length; i++)
			{
				scanners[i].scan();
				System.out.printf("%-13s %-6d %-10d\n",
						scanners[i].sortingAlgorithm,
						scanners[i].points.length,
						scanners[i].scanTime);
			}

			System.out.println("----------------------------------");

			trial++;
		}

		input.close();
	}
	
	
	/**
	 * This method generates a given number of random points.
	 * The coordinates of these points are pseudo-random numbers within the range 
	 * [-50,50] � [-50,50]. Please refer to Section 3 on how such points can be generated.
	 * 
	 * Ought to be private. Made public for testing. 
	 * 
	 * @param numPts  	number of points
	 * @param rand      Random object to allow seeding of the random number generator
	 * @throws IllegalArgumentException if numPts < 1
	 */
	public static Point[] generateRandomPoints(int numPts, Random rand) throws IllegalArgumentException
	{ 
		if(numPts < 1)
			throw new IllegalArgumentException();

		Point[] pts = new Point[numPts];

		for(int i = 0; i < numPts; i++)
		{
			int x = rand.nextInt(101) - 50;
			int y = rand.nextInt(101) - 50;

			pts[i] = new Point(x, y);
		}

		return pts; 
	}
	
}
