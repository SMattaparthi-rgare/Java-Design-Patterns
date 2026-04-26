package com.solid.designpatterns.singleresponsibility.bada1;
import java.util.ArrayList;

/*# Single Responsibility Principle

**Every class should have a single responsibility. There should never be more than one reason for a class to change.
This example is derived from my Tic Tac Toe game. The bad example provides a generic Board class that does board-related things--
it stores the values of spots on the board, returns the board's rows, and prints the board out to the screen. 
This approach reminds me of models in many Rails apps. On the surface, everything seems legitimately related to a real-world Board object, 
but the Single Responsibility Principle tells us that this class is actually handling far too many responsibilities.
Consider the Board class in the "good" example. The only thing it is responsible for is knowing the values of its spots. 
It is entirely unconcerned with how those spots are being manipulated per the rules of Tic Tac Toe (rows, columns, diagonals) 
or displayed to the user (in a console, on the web, etc.). The BoardShaper and BoardPresenter classes are similarly focused on specific tasks.
They are also only passed attributes they need; for example, BoardShaper objects are initialized with only a size (they don't need the whole board).
*/

public class Board {
    ArrayList<String> spots;

    public Board() {
        this.spots = new ArrayList<String>();
        for (int i = 0; i < 9; i++) {
            this.spots.add(String.valueOf(i));
        }
    }

    public ArrayList<String> firstRow() {
        ArrayList<String> firstRow = new ArrayList<String>();
        firstRow.add(this.spots.get(0));
        firstRow.add(this.spots.get(1));
        firstRow.add(this.spots.get(2));
        return firstRow;
    }

    public ArrayList<String> secondRow() {
        ArrayList<String> secondRow = new ArrayList<String>();
        secondRow.add(this.spots.get(3));
        secondRow.add(this.spots.get(4));
        secondRow.add(this.spots.get(5));
        return secondRow;
    }

    public ArrayList<String> thirdRow() {
        ArrayList<String> thirdRow = new ArrayList<String>();
        thirdRow.add(this.spots.get(6));
        thirdRow.add(this.spots.get(7));
        thirdRow.add(this.spots.get(8));
        return thirdRow;
    }

    public void display() {
        String formattedFirstRow = this.spots.get(0) + " | " + this.spots.get(1) + " | " + this.spots.get(2) + "\n" + this.spots.get(3) + " | " + this.spots.get(4) + " | " + this.spots.get(5) + "\n" + this.spots.get(6) + " | " + this.spots.get(7) + " | " + this.spots.get(8);
        System.out.print(formattedFirstRow);
    }
}
