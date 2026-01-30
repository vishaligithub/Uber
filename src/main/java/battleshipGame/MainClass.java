package battleshipGame;

import java.util.List;

public class MainClass {

    public static void main(String[] args) {

        System.out.println("adding ships");

        Board board1 = new Board(10);
        Ship ship1 = new Ship("ship1", new Line(new Coordinates(0,7), new Coordinates(4,7)));
        Ship ship2 = new Ship("ship2", new Line(new Coordinates(5,3), new Coordinates(5,7)));
        Ship ship3 = new Ship("ship3", new Line(new Coordinates(0,2), new Coordinates(1,2)));
        Ship ship4 = new Ship("ship4", new Line(new Coordinates(1,4), new Coordinates(3,4)));
        List<Ship> ships = List.of(ship1,ship2,ship3,ship4);

        for (Ship ship : ships){
            board1.placeShip(ship);
        }

        System.out.println("placed 1 board");
        board1.printBoard(true);
        PlayerB playerB1 = new PlayerB(1, "vishali", board1);

        System.out.println("placing 2nd board");

        Board board2 = new Board(10);
        Ship ship21 = new Ship("ship1", new Line(new Coordinates(1,7), new Coordinates(4,7)));
        Ship ship22 = new Ship("ship2", new Line(new Coordinates(5,3), new Coordinates(5,7)));
        Ship ship23 = new Ship("ship3", new Line(new Coordinates(1,2), new Coordinates(0,2)));
        Ship ship24 = new Ship("ship4", new Line(new Coordinates(0,4), new Coordinates(4,4)));
        List<Ship> ships2 = List.of(ship21,ship22,ship23,ship24);

        for (Ship ship : ships2){
            board2.placeShip(ship);
        }

        PlayerB playerB2 = new PlayerB(2, "vineetha", board2);
        board2.printBoard(true);

        Game game = new Game(new ConsoleInputProvider());
        game.addPlayers(playerB1);
        game.addPlayers(playerB2);
        game.startGame();
    }
}
