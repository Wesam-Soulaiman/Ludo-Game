import java.util.*;

class LudoBoard {
    String[][] square = new String[15][15];
    String[][] border = new String[16][15];

    Stone[][][] stoneRecord = new Stone[15][15][4];

    int[][] greenHomePositions = { { 2, 2 }, { 2, 3 }, { 3, 2 }, { 3, 3 } };
    int[][] yellowHomePositions = { { 2, 11 }, { 2, 12 }, { 3, 11 }, { 3, 12 } };
    int[][] redHomePositions = { { 11, 2 }, { 11, 3 }, { 12, 2 }, { 12, 3 } };
    int[][] blueHomePositions = { { 11, 11 }, { 11, 12 }, { 12, 11 }, { 12, 12 } };

    Map<String, int[][]> positionMap;

    int[][] saveZone = {{6,1}, {2,6}, {1,8},{6,12}, {13,6},{8,2},{8,13},{12,8}};

    int[][] greenPath = { { 6, 1 }, { 6, 2 }, { 6, 3 }, { 6, 4 }, { 6, 5 },
            { 5, 6 }, { 4, 6 }, { 3, 6 }, { 2, 6 }, { 1, 6 }, { 0, 6 },
            { 0, 7 }, { 0, 8 },{1, 8}, { 2, 8 }, { 3, 8 }, { 4, 8 }, { 5, 8 },
            { 6, 9 }, { 6, 10 }, { 6, 11 }, { 6, 12 }, { 6, 13 }, { 6, 14 },
            { 7, 14 }, { 8, 14 },{8, 13}, { 8, 12 }, { 8, 11 }, { 8, 10 }, { 8, 9 },
            { 9, 8 }, { 10, 8 }, { 11, 8 }, { 12, 8 }, { 13, 8 }, { 14, 8 },
            { 14, 7}, { 14, 6 },{13, 6}, { 12, 6 }, { 11, 6 }, { 10, 6 }, { 9, 6 },
            { 8, 5 }, { 8, 4 }, { 8, 3 }, { 8, 2 }, { 8, 1 }, { 8, 0 },
            { 7, 0 }, { 7, 1 }, { 7, 2 }, { 7, 3 }, { 7, 4 }, { 7, 5 }, { 7, 6 } };

    int[][] yellowPath = { { 1, 8 }, { 2, 8 }, { 3, 8 }, { 4, 8 }, { 5, 8 },
            { 6, 9 }, { 6, 10 }, { 6, 11 }, { 6, 12 }, { 6, 13 }, { 6, 14 },
            { 7, 14 }, { 8, 14 },{8, 13}, { 8, 12 }, { 8, 11 }, { 8, 10 }, { 8, 9 },
            { 9, 8 }, { 10, 8 }, { 11, 8 }, { 12, 8 }, { 13, 8 }, { 14, 8 },
            { 14, 7}, { 14, 6 },{13, 6}, { 12, 6 }, { 11, 6 }, { 10, 6 }, { 9, 6 },
            { 8, 5 }, { 8, 4 }, { 8, 3 }, { 8, 2 }, { 8, 1 }, { 8, 0 },
            { 7, 0 }, { 6, 0 },{6, 1}, { 6, 2 }, { 6, 3 }, { 6, 4 }, { 6, 5 },
            { 5, 6 }, { 4, 6 }, { 3, 6 }, { 2, 6 }, { 1, 6 }, { 0, 6 },
            { 0, 7 }, { 1, 7 }, { 2, 7 }, { 3, 7 }, { 4, 7 }, { 5, 7 }, { 6, 7 } };

    int[][] redPath = { { 13, 6 }, { 12, 6 }, { 11, 6 }, { 10, 6 }, { 9, 6 },
            { 8, 5 }, { 8, 4 }, { 8, 3 }, { 8, 2 }, { 8, 1 }, { 8, 0 },
            { 7, 0 }, { 6, 0 },{6, 1}, { 6, 2 }, { 6, 3 }, { 6, 4 }, { 6, 5 },
            { 5, 6 }, { 4, 6 }, { 3, 6 }, { 2, 6 }, { 1, 6 }, { 0, 6 },
            { 0, 7 }, { 0, 8 },{1, 8}, { 2, 8 }, { 3, 8 }, { 4, 8 }, { 5, 8 },
            { 6, 9 }, { 6, 10 }, { 6, 11 }, { 6, 12 }, { 6, 13 }, { 6, 14 },
            { 7, 14 }, { 8, 14 },{8, 13}, { 8, 12 }, { 8, 11 }, { 8, 10 }, { 8, 9 },
            { 9, 8 }, { 10, 8 }, { 11, 8 }, { 12, 8 }, { 13, 8 }, { 14, 8 },
            { 14, 7}, { 13, 7}, { 12, 7}, { 11, 7}, { 10, 7}, { 9, 7}, { 8, 7} };

    int[][] bluePath = { { 8, 13 }, { 8, 12 }, { 8, 11 }, { 8, 10 }, { 8, 9 },
            { 9, 8 }, { 10, 8 }, { 11, 8 }, { 12, 8 }, { 13, 8 }, { 14, 8 },
            { 14, 7}, { 14, 6 },{13, 6}, { 12, 6 }, { 11, 6 }, { 10, 6 }, { 9, 6 },
            { 8, 5 }, { 8, 4 }, { 8, 3 }, { 8, 2 }, { 8, 1 }, { 8, 0 },
            { 7, 0 }, { 6, 0 },{6, 1}, { 6, 2 }, { 6, 3 }, { 6, 4 }, { 6, 5 },
            { 5, 6 }, { 4, 6 }, { 3, 6 }, { 2, 6 }, { 1, 6 }, { 0, 6 },
            { 0, 7 }, { 0, 8 },{1, 8}, { 2, 8 }, { 3, 8 }, { 4, 8 }, { 5, 8 },
            { 6, 9 }, { 6, 10 }, { 6, 11 }, { 6, 12 }, { 6, 13 }, { 6, 14 },
            { 7, 14 }, { 7, 13 }, { 7, 12 }, { 7, 11 }, { 7, 10 }, { 7, 9 }, { 7, 8 } };

    Map<String, int[][]> pathMap;

    LudoBoard() {
        positionMap = new HashMap<String, int[][]>();
        positionMap.put("Green", greenHomePositions);
        positionMap.put("Yellow", yellowHomePositions);
        positionMap.put("Red", redHomePositions);
        positionMap.put("Blue", blueHomePositions);



        pathMap = new HashMap<String, int[][]>();
        pathMap.put("Green", greenPath);
        pathMap.put("Yellow", yellowPath);
        pathMap.put("Red", redPath);
        pathMap.put("Blue", bluePath);


        for(int i=0; i<stoneRecord.length; i++) {
            stoneRecord[i] = new Stone[15][4];
            for(int j=0; j<stoneRecord[i].length; j++) {
                stoneRecord[i][j] = new Stone[4];
                Arrays.fill(stoneRecord[i][j], null);
            }
        }


        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String RED = "\u001B[31m";
        final String GREEN = "\u001B[32m";
        final String YELLOW = "\u001B[33m";

        square[0][0] = "|"+ GREEN +"Green" + RESET;
        square[0][1] = "      ";
        square[0][2] = "      ";
        square[0][3] = "      ";
        square[0][4] = "      ";
        square[0][5] = "     |";
        square[0][6] = "|    |";
        square[0][7] = "|    |";
        square[0][8] = "|    |";
        square[0][9] = "|     ";
        square[0][10] = "      ";
        square[0][11] = "      ";
        square[0][12] = "      ";
        square[0][13] = "     " + YELLOW +"Y";
        square[0][14] = "ellow"+ RESET + "|";
        square[1][0] = "|    |";
        square[1][1] = "|     ";
        square[1][2] = "      ";
        square[1][3] = "      ";
        square[1][4] = "     |";
        square[1][5] = "|    |";
        square[1][6] = "|    |";
        square[1][7] = "|    |";
        square[1][8] = "|    |";
        square[1][9] = "|    |";
        square[1][10] = "|     ";
        square[1][11] = "      ";
        square[1][12] = "      ";
        square[1][13] = "     |";
        square[1][14] = "|    |";
        square[2][0] = "|    |";
        square[2][1] = "|    "+GREEN+"|"+RESET;
        square[2][2] = "|    |";
        square[2][3] = "|    |";
        square[2][4] = GREEN+"|"+RESET+"    |";
        square[2][5] = "|    |";
        square[2][6] = "|    |";
        square[2][7] = "|    |";
        square[2][8] = "|    |";
        square[2][9] = "|    |";
        square[2][10] = "|    |";
        square[2][11] = "|    |";
        square[2][12] = "|    |";
        square[2][13] = "|    |";
        square[2][14] = "|    |";
        square[3][0] = "|    |";
        square[3][1] = "|    |";
        square[3][2] = "|    |";
        square[3][3] = "|    |";
        square[3][4] = "|    |";
        square[3][5] = "|    |";
        square[3][6] = "|    |";
        square[3][7] = "|    |";
        square[3][8] = "|    |";
        square[3][9] = "|    |";
        square[3][10] = "|    |";
        square[3][11] = "|    |";
        square[3][12] = "|    |";
        square[3][13] = "|    |";
        square[3][14] = "|    |";
        square[4][0] = "|    |";
        square[4][1] = "|     ";
        square[4][2] = "      ";
        square[4][3] = "      ";
        square[4][4] = "     |";
        square[4][5] = "|    |";
        square[4][6] = "|    |";
        square[4][7] = "|    |";
        square[4][8] = "|    |";
        square[4][9] = "|    |";
        square[4][10] = "|     ";
        square[4][11] = "      ";
        square[4][12] = "      ";
        square[4][13] = "     |";
        square[4][14] = "|    |";
        square[5][0] = "|     ";
        square[5][1] = "      ";
        square[5][2] = "      ";
        square[5][3] = "      ";
        square[5][4] = "      ";
        square[5][5] = "     |";
        square[5][6] = "|    |";
        square[5][7] = "|    |";
        square[5][8] = "|    |";
        square[5][9] = "|     ";
        square[5][10] = "      ";
        square[5][11] = "      ";
        square[5][12] = "      ";
        square[5][13] = "      ";
        square[5][14] = "     |";
        square[6][0] = "|    |";
        square[6][1] = "|    |";
        square[6][2] = "|    |";
        square[6][3] = "|    |";
        square[6][4] = "|    |";
        square[6][5] = "|    |";
        square[6][6] = "|     ";
        square[6][7] = "      ";
        square[6][8] = "     |";
        square[6][9] = "|    |";
        square[6][10] = "|    |";
        square[6][11] = "|    |";
        square[6][12] = "|    |";
        square[6][13] = "|    |";
        square[6][14] = "|    |";
        square[7][0] = "|    |";
        square[7][1] = "|    |";
        square[7][2] = "|    |";
        square[7][3] = "|    |";
        square[7][4] = "|    |";
        square[7][5] = "|    |";
        square[7][6] = "|     ";
        square[7][7] = "      ";
        square[7][8] = "     |";
        square[7][9] = "|    |";
        square[7][10] = "|    |";
        square[7][11] = "|    |";
        square[7][12] = "|    |";
        square[7][13] = "|    |";
        square[7][14] = "|    |";
        square[8][0] = "|    |";
        square[8][1] = "|    |";
        square[8][2] = "|    |";
        square[8][3] = "|    |";
        square[8][4] = "|    |";
        square[8][5] = "|    |";
        square[8][6] = "|     ";
        square[8][7] = "      ";
        square[8][8] = "     |";
        square[8][9] = "|    |";
        square[8][10] = "|    |";
        square[8][11] = "|    |";
        square[8][12] = "|    |";
        square[8][13] = "|    |";
        square[8][14] = "|    |";
        square[9][0] = "|     ";
        square[9][1] = "      ";
        square[9][2] = "      ";
        square[9][3] = "      ";
        square[9][4] = "      ";
        square[9][5] = "     |";
        square[9][6] = "|    |";
        square[9][7] = "|    |";
        square[9][8] = "|    |";
        square[9][9] = "|     ";
        square[9][10] = "      ";
        square[9][11] = "      ";
        square[9][12] = "      ";
        square[9][13] = "      ";
        square[9][14] = "     |";
        square[10][0] = "|    |";
        square[10][1] = "|     ";
        square[10][2] = "      ";
        square[10][3] = "      ";
        square[10][4] = "     |";
        square[10][5] = "|    |";
        square[10][6] = "|    |";
        square[10][7] = "|    |";
        square[10][8] = "|    |";
        square[10][9] = "|    |";
        square[10][10] = "|     ";
        square[10][11] = "      ";
        square[10][12] = "      ";
        square[10][13] = "     |";
        square[10][14] = "|    |";
        square[11][0] = "|    |";
        square[11][1] = "|    |";
        square[11][2] = "|    |";
        square[11][3] = "|    |";
        square[11][4] = "|    |";
        square[11][5] = "|    |";
        square[11][6] = "|    |";
        square[11][7] = "|    |";
        square[11][8] = "|    |";
        square[11][9] = "|    |";
        square[11][10] = "|    |";
        square[11][11] = "|    |";
        square[11][12] = "|    |";
        square[11][13] = "|    |";
        square[11][14] = "|    |";
        square[12][0] = "|    |";
        square[12][1] = "|    |";
        square[12][2] = "|    |";
        square[12][3] = "|    |";
        square[12][4] = "|    |";
        square[12][5] = "|    |";
        square[12][6] = "|    |";
        square[12][7] = "|    |";
        square[12][8] = "|    |";
        square[12][9] = "|    |";
        square[12][10] = "|    |";
        square[12][11] = "|    |";
        square[12][12] = "|    |";
        square[12][13] = "|    |";
        square[12][14] = "|    |";
        square[13][0] = "|    |";
        square[13][1] = "|     ";
        square[13][2] = "      ";
        square[13][3] = "      ";
        square[13][4] = "     |";
        square[13][5] = "|    |";
        square[13][6] = "|    |";
        square[13][7] = "|    |";
        square[13][8] = "|    |";
        square[13][9] = "|    |";
        square[13][10] = "|     ";
        square[13][11] = "      ";
        square[13][12] = "      ";
        square[13][13] = "     |";
        square[13][14] = "|    |";
        square[14][0] = "|"+ RED + "Red  "+ RESET;
        square[14][1] = "      ";
        square[14][2] = "      ";
        square[14][3] = "      ";
        square[14][4] = "      ";
        square[14][5] = "     |";
        square[14][6] = "|    |";
        square[14][7] = "|    |";
        square[14][8] = "|    |";
        square[14][9] = "|     ";
        square[14][10] = "      ";
        square[14][11] = "      ";
        square[14][12] = "      ";
        square[14][13] = "      ";
        square[14][14] = BLUE+ " Blue"+RESET+"|";

        border[0][0] = "------";
        border[0][1] = "------";
        border[0][2] = "------";
        border[0][3] = "------";
        border[0][4] = "------";
        border[0][5] = "------";
        border[0][6] = "------";
        border[0][7] = "------";
        border[0][8] = "------";
        border[0][9] = "------";
        border[0][10] = "------";
        border[0][11] = "------";
        border[0][12] = "------";
        border[0][13] = "------";
        border[0][14] = "------";
        border[1][0] = "      ";
        border[1][1] = "------";
        border[1][2] = "------";
        border[1][3] = "------";
        border[1][4] = "------";
        border[1][5] = "      ";
        border[1][6] = "------";
        border[1][7] = YELLOW+"------"+ RESET;
        border[1][8] = YELLOW+"--**--"+ RESET;
        border[1][9] = "      ";
        border[1][10] = "------";
        border[1][11] = "------";
        border[1][12] = "------";
        border[1][13] = "------";
        border[1][14] = "      ";
        border[2][0] = "      ";
        border[2][1] = "      ";
        border[2][2] = GREEN+"------"+ RESET;
        border[2][3] = GREEN+"------"+ RESET;
        border[2][4] = "      ";
        border[2][5] = "      ";
        border[2][6] = "--**--";
        border[2][7] = YELLOW+"------"+ RESET;
        border[2][8] = YELLOW+"--**--"+ RESET;
        border[2][9] = "      ";
        border[2][10] = "      ";
        border[2][11] = YELLOW+"------"+ RESET;
        border[2][12] = YELLOW+"------"+ RESET;
        border[2][13] = "      ";
        border[2][14] = "      ";
        border[3][0] = "      ";
        border[3][1] = "      ";
        border[3][2] = GREEN+"------"+ RESET;
        border[3][3] = GREEN+"------"+ RESET;
        border[3][4] = "      ";
        border[3][5] = "      ";
        border[3][6] = "--**--";
        border[3][7] = YELLOW+"------"+ RESET;
        border[3][8] = "------";
        border[3][9] = "      ";
        border[3][10] = "      ";
        border[3][11] = YELLOW+"------"+ RESET;
        border[3][12] = YELLOW+"------"+ RESET;
        border[3][13] = "      ";
        border[3][14] = "      ";
        border[4][0] = "      ";
        border[4][1] = "      ";
        border[4][2] = GREEN+"------"+ RESET;
        border[4][3] = GREEN+"------"+ RESET;
        border[4][4] = "      ";
        border[4][5] = "      ";
        border[4][6] = "------";
        border[4][7] = YELLOW+"------"+ RESET;
        border[4][8] = "------";
        border[4][9] = "      ";
        border[4][10] = "      ";
        border[4][11] = YELLOW+"------"+ RESET;
        border[4][12] = YELLOW+"------"+ RESET;
        border[4][13] = "      ";
        border[4][14] = "      ";
        border[5][0] = "      ";
        border[5][1] = "------";
        border[5][2] = "------";
        border[5][3] = "------";
        border[5][4] = "------";
        border[5][5] = "      ";
        border[5][6] = "------";
        border[5][7] = YELLOW+"------"+ RESET;
        border[5][8] = "------";
        border[5][9] = "      ";
        border[5][10] = "------";
        border[5][11] = "------";
        border[5][12] = "------";
        border[5][13] = "------";
        border[5][14] = "      ";
        border[6][0] = "------";
        border[6][1] = GREEN+"--**--"+ RESET;
        border[6][2] = "------";
        border[6][3] = "------";
        border[6][4] = "------";
        border[6][5] = "------";
        border[6][6] = "------";
        border[6][7] = YELLOW+"------"+ RESET;
        border[6][8] = "------";
        border[6][9] = "------";
        border[6][10] = "------";
        border[6][11] = "------";
        border[6][12] = "--**--";
        border[6][13] = "------";
        border[6][14] = "------";
        border[7][0] = "------";
        border[7][1] = GREEN+"--**--"+ RESET;
        border[7][2] = GREEN+"------"+ RESET;
        border[7][3] = GREEN+"------"+ RESET;
        border[7][4] = GREEN+"------"+ RESET;
        border[7][5] = GREEN+"------"+ RESET;
        border[7][6] = "      ";
        border[7][7] = "      ";
        border[7][8] = "      ";
        border[7][9] = BLUE+"------"+ RESET;
        border[7][10] = BLUE+"------"+ RESET;
        border[7][11] = BLUE+"------"+ RESET;
        border[7][12] = BLUE+"--**--"+ RESET;
        border[7][13] = BLUE+"------"+ RESET;
        border[7][14] = "------";
        border[8][0] = "------";
        border[8][1] = GREEN+"------"+ RESET;
        border[8][2] = GREEN+"--**--"+ RESET;
        border[8][3] = GREEN+"------"+ RESET;
        border[8][4] = GREEN+"------"+ RESET;
        border[8][5] = GREEN+"------"+ RESET;
        border[8][6] = "      ";
        border[8][7] = "      ";
        border[8][8] = "      ";
        border[8][9] = BLUE+"------"+ RESET;
        border[8][10] = BLUE+"------"+ RESET;
        border[8][11] = BLUE+"------"+ RESET;
        border[8][12] = BLUE+"------"+ RESET;
        border[8][13] = BLUE+"--**--"+ RESET;
        border[8][14] = "------";
        border[9][0] = "------";
        border[9][1] = "------";
        border[9][2] = "--**--";
        border[9][3] = "------";
        border[9][4] = "------";
        border[9][5] = "------";
        border[9][6] = "------";
        border[9][7] = RED+"------"+ RESET;
        border[9][8] = "------";
        border[9][9] = "------";
        border[9][10] = "------";
        border[9][11] = "------";
        border[9][12] = "------";
        border[9][13] = BLUE+"--**--"+ RESET;
        border[9][14] = "------";
        border[10][0] = "      ";
        border[10][1] = "------";
        border[10][2] = "------";
        border[10][3] = "------";
        border[10][4] = "------";
        border[10][5] = "      ";
        border[10][6] = "------";
        border[10][7] = RED+"------"+ RESET;
        border[10][8] = "------";
        border[10][9] = "      ";
        border[10][10] = "------";
        border[10][11] = "------";
        border[10][12] = "------";
        border[10][13] = "------";
        border[10][14] = "      ";
        border[11][0] = "      ";
        border[11][1] = "      ";
        border[11][2] = RED+"------"+ RESET;
        border[11][3] = RED+"------"+ RESET;
        border[11][4] = "      ";
        border[11][5] = "      ";
        border[11][6] = "------";
        border[11][7] = RED+"------"+ RESET;
        border[11][8] = "------";
        border[11][9] = "      ";
        border[11][10] = "      ";
        border[11][11] = BLUE+"------"+ RESET;
        border[11][12] = BLUE+"------"+ RESET;
        border[11][13] = "      ";
        border[11][14] = "      ";
        border[12][0] = "      ";
        border[12][1] = "      ";
        border[12][2] = RED+"------"+ RESET;
        border[12][3] = RED+"------"+ RESET;
        border[12][4] = "      ";
        border[12][5] = "      ";
        border[12][6] = "------";
        border[12][7] = RED+"------"+ RESET;
        border[12][8] = "--**--";
        border[12][9] = "      ";
        border[12][10] = "      ";
        border[12][11] = BLUE+"------"+ RESET;
        border[12][12] = BLUE+"------"+ RESET;
        border[12][13] = "      ";
        border[12][14] = "      ";
        border[13][0] = "      ";
        border[13][1] = "      ";
        border[13][2] = RED+"------"+ RESET;
        border[13][3] = RED+"------"+ RESET;
        border[13][4] = "      ";
        border[13][5] = "      ";
        border[13][6] = RED+"--**--"+ RESET;
        border[13][7] = RED+"------"+ RESET;
        border[13][8] = "--**--";
        border[13][9] = "      ";
        border[13][10] = "      ";
        border[13][11] = BLUE+"------"+ RESET;
        border[13][12] = BLUE+"------"+ RESET;
        border[13][13] = "      ";
        border[13][14] = "      ";
        border[14][0] = "      ";
        border[14][1] = "------";
        border[14][2] = "------";
        border[14][3] = "------";
        border[14][4] = "------";
        border[14][5] = "      ";
        border[14][6] = RED+"--**--"+ RESET;
        border[14][7] = RED+"------"+ RESET;
        border[14][8] = "------";
        border[14][9] = "      ";
        border[14][10] = "------";
        border[14][11] = "------";
        border[14][12] = "------";
        border[14][13] = "------";
        border[14][14] = "      ";
        border[15][0] = "------";
        border[15][1] = "------";
        border[15][2] = "------";
        border[15][3] = "------";
        border[15][4] = "------";
        border[15][5] = "------";
        border[15][6] = "------";
        border[15][7] = "------";
        border[15][8] = "------";
        border[15][9] = "------";
        border[15][10] = "------";
        border[15][11] = "------";
        border[15][12] = "------";
        border[15][13] = "------";
        border[15][14] = "------";
    }

    void printBoard() {
        for(int i=0; i<16; i++) {
            for(int j=0; j<15; j++)
                System.out.print(border[i][j]);
            System.out.println();
            if(i==15)
                break;
            for(int j=0; j<15; j++)
                System.out.print(renderBlock(i, j));
            System.out.println();
        }
    }


    private String renderBlock(int jIndex, int iIndex) {
        String block = square[jIndex][iIndex];
        Stone[] stoneArray = stoneRecord[jIndex][iIndex];
        StringBuilder contents = new StringBuilder();

        for (Stone stone : stoneArray) {
            if (stone == null)
                break;
            if (contents.isEmpty()) {
                String color = stone.getColor();
                contents.append(color.charAt(0)).append(stone.getStoneNumber());
            }
            else contents.append(stone.getStoneNumber());

        }
        return block.substring(0, 1) + contents + block.substring(contents.length()+1);
    }


    void initializeStones(Player player) {
        String color = player.getColor();
        int[][] Indexes = positionMap.get(color);

        for(int i=0; i<4; i++) {
            int jIndex = Indexes[i][0];
            int iIndex = Indexes[i][1];
            setStonePos(player.getStone(i), jIndex, iIndex);
        }
    }


    boolean takenStoneOut(Stone stone) {
        if (stone.isTakenOut()) {
            return false;
        }
        String color = stone.getColor();
        int[][] path = pathMap.get(color);

        setStonePos(stone, path[0][0], path[0][1]);
        stone.setTakenOut(true);
        return true;
    }


    boolean moveStone(Player player, Stone stone, int numberOfSquares) {
        if(!stone.isTakenOut())
            return false;
        String color = stone.getColor();
        int[][] path = pathMap.get(color);
        int currentJ = stone.getJ();
        int currentI = stone.getI();
        int currentBlock = 0;

        for(int i = 0; i < path.length; i++) {
            if(path[i][0] == currentJ && path[i][1] == currentI) {
                currentBlock = i;
                break;
            }
        }

        int endPosition = currentBlock + numberOfSquares;
        if(endPosition >= path.length)
            return false;

        for(int i = currentBlock + 1; i <= endPosition; i++)
            if(isBlocked(stone, path[i][0], path[i][1]))
                return false;

        if (containsOneEnemyStone(stone, path[endPosition][0], path[endPosition][1])
                && !isInSaveZone(path[endPosition][0], path[endPosition][1], saveZone)) {
            killEnemy(path[endPosition][0], path[endPosition][1]);
            player.didKill = true;
        }

        if(!stone.isTakenOut()) {
            setStonePos(stone, path[endPosition - 1][0], path[endPosition - 1][1]);
            stone.setTakenOut(true);
        } else
            setStonePos(stone, path[endPosition][0], path[endPosition][1]);

        if(endPosition + 1 == path.length) {
            stone.setCompleted(true);
            player.isStoneComplete = true;
        }
        return true;
    }

    private boolean isInSaveZone(int i, int j, int[][] saveZone) {
        for (int[] zone : saveZone) {
            if (zone[0] == i && zone[1] == j) {
                return true;
            }
        }
        return false;
    }

    boolean areTherePossibleMoves(Player player, int numberRolled) {
        if(numberRolled == 6) {
            for(int i=0; i < 4; i++) {
                Stone stone = player.getStone(i);
                if(canTakeStoneOut(stone))
                    return true;
            }
        }
        for(int i=0; i<4; i++) {
            Stone stone = player.getStone(i);
            if(canMoveStone(stone, numberRolled))
                return true;
        }
        return false;
    }

    private boolean canTakeStoneOut(Stone stone) {
        if(stone.isTakenOut())
            return false;
        return canMoveStone(stone, 6);
    }

    boolean canMoveStone(Stone stone, int numberOfSquares) {
        if(!stone.isTakenOut() && numberOfSquares != 6)
            return false;

        String color = stone.getColor();
        int[][] path = pathMap.get(color);
        int currentJ = stone.getJ();
        int currentI = stone.getI();
        int currentBlock = 0;

        for(int i=0; i < path.length; i++) {
            if(path[i][0] == currentJ && path[i][1] == currentI) {
                currentBlock = i;
                break;
            }
        }

        int endPosition = currentBlock + numberOfSquares;
        if(endPosition >= path.length)
            return false;

        for(int i = currentBlock + 1; i <= endPosition; i++)
            if(isBlocked(stone, path[i][0], path[i][1]))
                return false;
        return true;
    }

    private void killEnemy(int jIndex, int iIndex) {
        Stone stone = stoneRecord[jIndex][iIndex][0];
        String color = stone.getColor();
        int[][] homeIndex = positionMap.get(color);

        for(int i = 0; i < 4; i++) {
            int homeJ = homeIndex[i][0];
            int homeI = homeIndex[i][1];

            if(stoneRecord[homeJ][homeI][0] == null) {
                stone.setTakenOut(false);
                setStonePos(stone, homeJ, homeI);
                break;
            }
        }
    }

    boolean containsOneEnemyStone(Stone stone, int jIndex, int iIndex) {
        List<Stone> stoneList = new ArrayList<Stone>();
        for(int i=0; i<4; i++) {
            Stone currentStone = stoneRecord[jIndex][iIndex][i];
            if(currentStone!=null && currentStone.getColor().equals(stone.getColor()))
                return false;
            else if(currentStone!=null)
                stoneList.add(currentStone);
            else break;

        }
        return stoneList.size() == 1;
    }

    boolean isBlocked(Stone stone, int jIndex, int iIndex) {
        List<Stone>stoneList = new ArrayList<Stone>();
        for(int i=0; i<4; i++) {
            Stone currentStone = stoneRecord[jIndex][iIndex][i];

            if(currentStone!=null && currentStone.getColor().equals(stone.getColor()))
                return false;
            else if(currentStone!=null)
                stoneList.add(currentStone);
            else break;
        }
        return stoneList.size() > 1;

    }


    void setStonePos(Stone stone, int jIndex, int iIndex) {
        boolean notInitialized = stone.getI()==0 && stone.getJ()==0;
        if(notInitialized) {
            stoneRecord[jIndex][iIndex][0] = stone;
            stone.setJ(jIndex);
            stone.setI(iIndex);

        } else {
            int currentJ = stone.getJ();
            int currentI = stone.getI();

            for(int i = 0; i<stoneRecord[currentJ][currentI].length; i++) {
                if(stoneRecord[currentJ][currentI][i]==stone) {
                    stoneRecord[currentJ][currentI][i] = null;
                    sortBlock(currentJ, currentI);
                    break;
                }
            }
            stoneRecord[jIndex][iIndex][3] = stone;
            stone.setJ(jIndex);
            stone.setI(iIndex);
            sortBlock(jIndex, iIndex);
        }
    }

    private void sortBlock(int jIndex, int iIndex) {
        List<Stone> stoneList = new ArrayList<Stone>();
        for(int i=0; i<4; i++) {
            Stone stone = stoneRecord[jIndex][iIndex][i];
            if(stone !=null) {
                stoneList.add(stone);
                stoneRecord[jIndex][iIndex][i] = null;
            }
        }
        if(!stoneList.isEmpty()) {
            int numberOfStones = stoneList.size();
            for(int i=0; i<numberOfStones; i++) {
                final var lowestStoneIndex = getLowestStoneIndex(i, numberOfStones, stoneList);
                stoneRecord[jIndex][iIndex][i] = stoneList.get(lowestStoneIndex);
            }
        }
    }

    private static int getLowestStoneIndex(int i, int numberOfStones, List<Stone> stoneList) {
        int lowestStoneNumber = 5;
        int lowestStoneIndex = 5;
        for(int j = i; j< numberOfStones; j++) {
            int nextStoneNumber = stoneList.get(j).getStoneNumber();
            boolean isLower = nextStoneNumber < lowestStoneNumber;
            if(isLower) {
                lowestStoneNumber = nextStoneNumber;
                lowestStoneIndex = j;
            }
        }
        return lowestStoneIndex;
    }

    int calculateDistanceToEnd(Stone stone) {
        String color = stone.getColor();
        int[][] path = pathMap.get(color);
        int currentBlock = getPathIndex(path, stone.getJ(), stone.getI());
        if (currentBlock == -1) {
            return path.length;
        }

        return path.length - currentBlock - 1;
    }


    void updateStonePosition(Stone stone, int numberOfSquares) {
        String color = stone.getColor();
        int[][] path = pathMap.get(color);
        int currentJ = stone.getJ();
        int currentI = stone.getI();
        int currentBlock = 0;

        for (int i = 0; i < path.length; i++) {
            if (path[i][0] == currentJ && path[i][1] == currentI) {
                currentBlock = i;
                break;
            }
        }

        int endPosition = currentBlock + numberOfSquares;
        if (endPosition >= path.length) {
            stone.setCompleted(true);
            return;
        }

        for (int i = currentBlock + 1; i <= endPosition; i++) {
            if (isBlocked(stone, path[i][0], path[i][1])) {
                endPosition = i - 1;
                break;
            }
        }

        setStonePos(stone, path[endPosition][0], path[endPosition][1]);

        if (endPosition + 1 == path.length) {
            stone.setCompleted(true);
        }
    }


    private int getPathIndex(int[][] path, int j, int i) {
        for (int index = 0; index < path.length; index++) {
            if (path[index][0] == j && path[index][1] == i) {
                return index;
            }
        }
        return -1;
    }
}