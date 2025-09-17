import java.util.ArrayList;

public class Board {
    private ArrayList<Piece> whitePieces;
    private ArrayList<Piece> blackPieces;

    public Board() {
        this.whitePieces = new ArrayList<>();
        this.blackPieces = new ArrayList<>();
    }

    public void setupBoard() {
        // rank 1
        whitePieces.add(new Rook(0,0));
        whitePieces.add(new Knight(1, 0));
        whitePieces.add(new Bishop(2, 0));
        whitePieces.add(new Queen(3, 0));
        whitePieces.add(new King(4, 0));
        whitePieces.add(new Bishop(5, 0));
        whitePieces.add(new Knight(6, 0));
        whitePieces.add(new Rook(7, 0));

        // rank 2
        for (int i = 0; i < 8; i++) {
            whitePieces.add(new Pawn(i,1));
        }

        // rank 7
        for (int i = 0; i < 8; i++) {
            blackPieces.add(new Pawn(i,6));
        }

        // rank 8
        blackPieces.add(new Rook(0,7));
        blackPieces.add(new Knight(1, 7));
        blackPieces.add(new Bishop(2, 7));
        blackPieces.add(new Queen(3, 7));
        blackPieces.add(new King(4, 7));
        blackPieces.add(new Bishop(5, 7));
        blackPieces.add(new Knight(6, 7));
        blackPieces.add(new Rook(7, 7));
    }

    public void printBoard() {
        char[][] board = new char[8][8];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = '.';
            }
        }

        for (Piece p : whitePieces) {
            board[p.getX()][p.getY()] = p.getSymbol();
        }

        for (Piece p : blackPieces) {
            board[p.getX()][p.getY()] = p.getSymbol();
        }

        System.out.println("Board:");

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(board[j][i]);
            }

            System.out.println("");
        }
    }

    public void printMaterial() {
        int totalWhite = 0;
        int totalBlack = 0;

        for (Piece p : whitePieces) {
            totalWhite += p.getValue();
        }

        for (Piece p : blackPieces) {
            totalBlack += p.getValue();
        }

        if (whitePieces.size() == 0) {
            System.out.println("Board not set up yet!");
        } else {
            System.out.println("White has " + totalWhite + " points of material");
            System.out.println("Black has " + totalBlack + " points of material");
        }
    }
}
