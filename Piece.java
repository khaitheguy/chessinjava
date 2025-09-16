abstract public class Piece {
    private int value;
    private String name;

    public Piece(int value, String name) {
        this.value = value;
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
    }
}

class Pawn extends Piece {
    public Pawn() {
        super(1, "pawn");
    }
}

class Knight extends Piece {
    public Knight() {
        super(3, "knight");
    }
}

class Bishop extends Piece {
    public Bishop() {
        super(3, "bishop");
    }
}

class Rook extends Piece {
    public Rook() {
        super(5, "rook");
    }
}

class Queen extends Piece {
    public Queen() {
        super(9, "queen");
    }
}

class King extends Piece {
    public King() {
        super(0, "king");
    }
}