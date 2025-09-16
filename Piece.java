abstract public class Piece {
    private int value;

    public Piece(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

class Pawn extends Piece {
    public Pawn() {
        super(1);
    }
}

class Knight extends Piece {
    public Knight() {
        super(3);
    }
}

class Bishop extends Piece {
    public Bishop() {
        super(3);
    }
}

class Rook extends Piece {
    public Rook() {
        super(5);
    }
}

class Queen extends Piece {
    public Queen() {
        super(9);
    }
}

class King extends Piece {
    public King() {
        super(0);
    }
}