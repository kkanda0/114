/*
Karan Kanda
CS114-004
Student ID: 31685367
*/ 

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input;
        try {
            input = new Scanner(new File("maze.dat"));
        }
        catch (FileNotFoundException e){
            System.out.println("The maze.dat file was not found.");
            
            return;
        }

        int numRows = input.nextInt();
        int numCols = input.nextInt();
        input.nextLine();

        String[][] newMaze = new String[numRows][numCols];
        int startRow = 0, startCol = 0;

        for (int x = 0; x < numRows; x++){
            String line = input.nextLine();
            for (int y = 0; y < numCols; y++){
                newMaze[x][y] = line.substring(y, y + 1);
                if (newMaze[x][y].equals("+")){
                    startRow = x;
                    startCol = y;
                    // mark for new starting (current) position to differentiate
                    newMaze[startRow][startCol] = "C";
                }
            }
        }

        if (mazeSolve(startRow, startCol, newMaze)){
            System.out.println("Success, the maze was cleared.");
            for (int i = 0; i < newMaze.length; i++){
                for (int j = 0; j < newMaze[i].length; j++){
                    System.out.print(newMaze[i][j]);
                }
                System.out.println();
            }
        }
        else {
            System.out.println("Failure, the maze is unsolvable.");
        }
    }

    static boolean mazeSolve(int row, int col, String[][] maze){
        if (row < 0 || col < 0 || row >= maze.length || col >= maze[0].length){
            return false;
        }

        if (maze[row][col].equals("-")) {
            return true;
        }

        if (maze[row][col].equals(".") || maze[row][col].equals("+") || maze[row][col].equals("X")) {
            return false;
        }

        maze[row][col] = "+";

        // to check around the current position in all four directions
        if (mazeSolve(row + 1, col, maze) || mazeSolve(row, col + 1, maze) || mazeSolve(row - 1, col, maze) || mazeSolve(row, col - 1, maze)){
            return true;
        }
        // to declare as dead end and go back
        maze[row][col] = ".";
        return false;
    }
}