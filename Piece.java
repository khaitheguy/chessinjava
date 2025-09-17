abstract public class Piece {
    private int value;
    private String name;
    private char symbol;
    private int x;
    private int y;

    public Piece(int value, String name, char symbol, int x, int y) {
        this.value = value;
        this.name = name;
        this.symbol = symbol;
        this.x = x;
        this.y = y;
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

class Pawn extends Piece {
    public Pawn(int x, int y) {
        super(1, "pawn", 'p', x, y);
    }
}

class Knight extends Piece {
    public Knight(int x, int y) {
        super(3, "knight", 'n', x, y);
    }
}

class Bishop extends Piece {
    public Bishop(int x, int y) {
        super(3, "bishop", 'b', x, y);
    }
}

class Rook extends Piece {
    public Rook(int x, int y) {
        super(5, "rook", 'r', x, y);
    }
}

class Queen extends Piece {
    public Queen(int x, int y) {
        super(9, "queen", 'q', x, y);
    }
}

class King extends Piece {
    public King(int x, int y) {
        super(0, "king", 'k', x, y);
    }
}