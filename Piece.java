abstract public class Piece {
    private int value;
    private String name;
    private int x;
    private int y;

    public Piece(int value, String name, int x, int y) {
        this.value = value;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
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
        super(1, "pawn", x, y);
    }
}

class Knight extends Piece {
    public Knight(int x, int y) {
        super(3, "knight", x, y);
    }
}

class Bishop extends Piece {
    public Bishop(int x, int y) {
        super(3, "bishop", x, y);
    }
}

class Rook extends Piece {
    public Rook(int x, int y) {
        super(5, "rook", x, y);
    }
}

class Queen extends Piece {
    public Queen(int x, int y) {
        super(9, "queen", x, y);
    }
}

class King extends Piece {
    public King(int x, int y) {
        super(0, "king", x, y);
    }
}