public class Main {
    public static void main(String args[]) {
        Piece[] white = new Piece[16];
        Piece[] black = new Piece[16];

        // set up pieces
        for (int i = 0; i < 16; i++) {
            if (i < 8) {
                white[i] = new Pawn();
                black[i] = new Pawn();
            }

            if (i >= 8 && i < 10) {
                white[i] = new Knight();
                black[i] = new Knight();
            }

            if (i >= 10 && i < 12) {
                white[i] = new Bishop();
                black[i] = new Bishop();
            }

            if (i >= 12 && i < 14) {
                white[i] = new Rook();
                black[i] = new Rook();
            }

            if (i == 14) {
                white[i] = new Queen();
                black[i] = new Queen();
            }

            if (i == 15) {
                white[i] = new King();
                black[i] = new King();
            }
        }

        // count material
        int white_points = 0;
        int black_points = 0;

        for (int i = 0; i < 16; i++) {
            white_points += white[i].getValue();
            black_points += black[i].getValue();
        }

        System.out.println("White has " + white_points + " points of material");
        System.out.println("Black has " + black_points + " points of material");
    }
}