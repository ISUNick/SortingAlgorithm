package edu.iastate.cs2280.hw2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.PrintWriter;

public class PointScanner
{
	Point[] points;

	private Point medianCoordinatePoint;
	Algorithm sortingAlgorithm;

	protected long scanTime;


	public PointScanner(Point[] pts, Algorithm algo) throws IllegalArgumentException
	{
		if (pts == null || pts.length == 0)
			throw new IllegalArgumentException();

		points = new Point[pts.length];

		for (int i = 0; i < pts.length; i++)
			points[i] = new Point(pts[i]);

		sortingAlgorithm = algo;
	}


	protected PointScanner(String inputFileName, Algorithm algo)
			throws FileNotFoundException, InputMismatchException
	{
		Scanner scanner = new Scanner(new File(inputFileName));

		int count = 0;

		while (scanner.hasNextInt())
		{
			scanner.nextInt();
			count++;
		}

		if (count % 2 != 0)
		{
			scanner.close();
			throw new InputMismatchException();
		}

		scanner.close();

		points = new Point[count / 2];

		scanner = new Scanner(new File(inputFileName));

		for (int i = 0; i < points.length; i++)
		{
			int x = scanner.nextInt();
			int y = scanner.nextInt();

			points[i] = new Point(x, y);
		}

		scanner.close();

		sortingAlgorithm = algo;
	}


	public void scan()
	{
		AbstractSorter sorterX;
		AbstractSorter sorterY;

		if (sortingAlgorithm == Algorithm.SelectionSort)
		{
			sorterX = new SelectionSorter(points);
			sorterY = new SelectionSorter(points);
		}
		else if (sortingAlgorithm == Algorithm.InsertionSort)
		{
			sorterX = new InsertionSorter(points);
			sorterY = new InsertionSorter(points);
		}
		else if (sortingAlgorithm == Algorithm.MergeSort)
		{
			sorterX = new MergeSorter(points);
			sorterY = new MergeSorter(points);
		}
		else
		{
			sorterX = new QuickSorter(points);
			sorterY = new QuickSorter(points);
		}

		long start = System.nanoTime();

		sorterX.setComparator(0);
		sorterX.sort();
		Point medianX = sorterX.getMedian();

		sorterY.setComparator(1);
		sorterY.sort();
		Point medianY = sorterY.getMedian();

		long end = System.nanoTime();

		scanTime = end - start;

		medianCoordinatePoint = new Point(medianX.getX(), medianY.getY());
	}


	public String stats()
	{
		String algoName = "";

		if (sortingAlgorithm == Algorithm.SelectionSort)
			algoName = "SelectionSort";
		else if (sortingAlgorithm == Algorithm.InsertionSort)
			algoName = "InsertionSort";
		else if (sortingAlgorithm == Algorithm.MergeSort)
			algoName = "MergeSort";
		else
			algoName = "QuickSort";

		return algoName + " " + points.length + " " + scanTime;
	}


	@Override
	public String toString()
	{
		return "MCP: " + medianCoordinatePoint.toString();
	}


	public void writeMCPToFile() throws FileNotFoundException
	{
		PrintWriter writer = new PrintWriter("MCP.txt");
		writer.println(toString());
		writer.close();
	}
}